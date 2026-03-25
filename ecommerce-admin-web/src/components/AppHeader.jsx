import React from 'react'
import {
  CContainer,
  CHeader,
  CHeaderBrand,
  CHeaderDivider,
  CHeaderNav,
  CHeaderToggler,
  CNavLink,
  CNavItem,
  CButton,
} from '@coreui/react'
import { cilMenu, cilBell, cilList, cilAccountLogout } from '@coreui/icons'
import authService from '../services/authService'
import { useNavigate } from 'react-router-dom'

const AppHeader = () => {
  const navigate = useNavigate()
  const currentUser = authService.getCurrentUser()

  const handleLogout = () => {
    authService.logout()
    navigate('/login')
  }
  return (
    <CHeader position="sticky" className="mb-4">
      <CContainer fluid>
        <CHeaderToggler className="ps-1">
          <CIcon icon={cilMenu} size="lg" />
        </CHeaderToggler>
        <CHeaderBrand className="mx-auto d-md-none" to="/">
          HP ADMIN
        </CHeaderBrand>
        <CHeaderNav className="d-none d-md-flex me-auto">
          <CNavItem>
            <CNavLink to="/dashboard">Dashboard</CNavLink>
          </CNavItem>
          <CNavItem>
            <CNavLink href="#">Users</CNavLink>
          </CNavItem>
          <CNavItem>
            <CNavLink href="#">Settings</CNavLink>
          </CNavItem>
        </CHeaderNav>
        <CHeaderNav>
          <CNavItem>
            <CNavLink href="#">
              <CIcon icon={cilBell} size="lg" />
            </CNavLink>
          </CNavItem>
          <CNavItem>
            <CNavLink href="#">
              <CIcon icon={cilList} size="lg" />
            </CNavLink>
          </CNavItem>
          <CNavItem className="d-flex align-items-center ms-3">
            <span className="fw-bold me-3 text-primary">
              Xin chào, {currentUser?.userName || 'Admin'}
            </span>
            <CButton color="outline-danger" size="sm" onClick={handleLogout}>
              <CIcon icon={cilAccountLogout} className="me-2"/>
              Đăng xuất
            </CButton>
          </CNavItem>
        </CHeaderNav>
      </CContainer>

      <div className="header-divider"></div>
      <CContainer fluid>
        <div className="fw-semibold py-2">Trang chủ / Dashboard</div>
      </CContainer>
    </CHeader>
  )
}

export default AppHeader
