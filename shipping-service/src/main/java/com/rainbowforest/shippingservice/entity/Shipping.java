package com.rainbowforest.shippingservice.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import javax.persistence.*;
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Entity
@Table (name = "shipping")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Shipping {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (name = "order_id", nullable = false)
    @NotNull
    private Long orderId;

    @Column (name = "tracking_number", unique = true)
    private String trackingNumber;

    @Column (name = "status")
    private String status; // PROCESSING, SHIPPED, DELIVERED, CANCELLED

    @Column (name = "carrier")
    private String carrier;

    @Column (name = "updated_at")
    private LocalDateTime updatedAt;

	public Shipping() {
        this.updatedAt = LocalDateTime.now();
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getOrderId() {
		return orderId;
	}

	public void setOrderId(Long orderId) {
		this.orderId = orderId;
	}

	public String getTrackingNumber() {
		return trackingNumber;
	}

	public void setTrackingNumber(String trackingNumber) {
		this.trackingNumber = trackingNumber;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getCarrier() {
		return carrier;
	}

	public void setCarrier(String carrier) {
		this.carrier = carrier;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}
}
