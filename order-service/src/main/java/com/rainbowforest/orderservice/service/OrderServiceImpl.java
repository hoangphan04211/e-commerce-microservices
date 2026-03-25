package com.rainbowforest.orderservice.service;

import com.rainbowforest.orderservice.domain.Order;
import com.rainbowforest.orderservice.domain.Item;
import com.rainbowforest.orderservice.domain.OrderStatus;
import com.rainbowforest.orderservice.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private com.rainbowforest.orderservice.feign.InventoryClient inventoryClient;

    @Autowired
    private com.rainbowforest.orderservice.feign.NotificationClient notificationClient;

    @Autowired
    private com.rainbowforest.orderservice.feign.PaymentClient paymentClient;

    @Override
    public Order saveOrder(Order order) {
        // 1. Check & Update Stock in Inventory Service
        for (Item item : order.getItems()) {
            Long productId = item.getProduct().getProductId();
            if (productId == null) productId = item.getProduct().getId();

            Object inventoryObj = inventoryClient.getInventoryByProductId(productId);
            if (inventoryObj instanceof java.util.Map) {
                java.util.Map<String, Object> inventory = (java.util.Map<String, Object>) inventoryObj;
                int currentQuantity = (int) inventory.get("quantity");
                
                if (currentQuantity < item.getQuantity()) {
                    throw new RuntimeException("Sản phẩm " + item.getProduct().getProductName() + " đã hết hàng (Chỉ còn: " + currentQuantity + ")");
                }
                
                // Trừ kho
                inventoryClient.updateQuantity(productId, currentQuantity - item.getQuantity());
            }
        }

        // 2. Set metadata
        order.setStatus(com.rainbowforest.orderservice.domain.OrderStatus.PENDING.name());
        if(order.getOrderedDate() == null) {
            order.setOrderedDate(java.time.LocalDate.now());
        }

        // 3. Save Order
        Order savedOrder = orderRepository.save(order);

        // 4. Process Payment
        try {
            java.util.Map<String, Object> paymentReq = new java.util.HashMap<>();
            paymentReq.put("orderId", savedOrder.getId());
            paymentReq.put("amount", savedOrder.getTotal());
            paymentClient.processPayment(paymentReq);
            // In a real app, we'd update status to PAID here
            savedOrder.setStatus(com.rainbowforest.orderservice.domain.OrderStatus.PAID.name());
            orderRepository.save(savedOrder);
        } catch (Exception e) {
            System.err.println("Payment failed for order: " + savedOrder.getId());
            // Optionally rollback or mark as PAYMENT_FAILED
        }

        // 5. Trigger Notification (Async simulate)
        try {
            java.util.Map<String, Object> notification = new java.util.HashMap<>();
            notification.put("userId", order.getUser().getId());
            notification.put("message", "Đơn hàng #" + savedOrder.getId() + " đã đặt thành công!");
            notification.put("type", "ORDER_PLACED");
            notificationClient.addNotification(notification);
        } catch (Exception e) {
            // Log warning but don't roll back the order
            System.err.println("Warning: Could not send notification: " + e.getMessage());
        }

        return savedOrder;
    }
}
