import React from 'react'
import {
  CCard,
  CCardBody,
  CCardHeader,
  CCol,
  CRow,
  CWidgetStatsA,
} from '@coreui/react'
import CIcon from '@coreui/icons-react'
import { cilArrowTop, cilOptions, cilUser, cilCart, cilMoney } from '@coreui/icons'

const Dashboard = () => {
  return (
    <>
      <CRow className="mb-4">
        <CCol sm={6} lg={3}>
          <CWidgetStatsA
            className="mb-4"
            color="primary"
            value="26K"
            title="Users"
            chart={
              <div className="mt-3 mx-3" style={{ height: '70px' }}>
                {/* Chart placeholder */}
              </div>
            }
          />
        </CCol>
        <CCol sm={6} lg={3}>
          <CWidgetStatsA
            className="mb-4"
            color="info"
            value="$6.200"
            title="Income"
          />
        </CCol>
        <CCol sm={6} lg={3}>
          <CWidgetStatsA
            className="mb-4"
            color="warning"
            value="2.49%"
            title="Conversion Rate"
          />
        </CCol>
        <CCol sm={6} lg={3}>
          <CWidgetStatsA
            className="mb-4"
            color="danger"
            value="44K"
            title="Sessions"
          />
        </CCol>
      </CRow>

      <CCard className="mb-4">
        <CCardHeader>Hệ thống Microservices</CCardHeader>
        <CCardBody>
          <div className="p-3 border bg-light rounded">
            <h5>Chào mừng bạn đến với trang quản trị HP ECOMMERCE</h5>
            <p className="text-muted">
              Hệ thống hiện đang kết nối với 12 Microservices. Hãy bắt đầu quản lý nghiệp vụ của bạn từ thanh Sidebar.
            </p>
          </div>
        </CCardBody>
      </CCard>
    </>
  )
}

export default Dashboard
