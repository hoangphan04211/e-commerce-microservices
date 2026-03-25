import React, { Suspense } from 'react'
import { HashRouter, Route, Routes, Navigate } from 'react-router-dom'
import { CSpinner } from '@coreui/react'
import './assets/scss/style.scss'
import authService from './services/authService'

// Containers
const DefaultLayout = React.lazy(() => import('./layout/DefaultLayout'))

// Pages
const Login = React.lazy(() => import('./views/pages/login/Login'))

// Route Guard Component
const ProtectedRoute = ({ children }) => {
  const currentUser = authService.getCurrentUser()
  if (!currentUser) {
    return <Navigate to="/login" replace />
  }
  return children
}

const App = () => {
  return (
    <HashRouter>
      <Suspense
        fallback={
          <div className="pt-3 text-center">
            <CSpinner color="primary" />
          </div>
        }
      >
        <Routes>
          <Route exact path="/login" name="Login Page" element={<Login />} />
          <Route 
            path="*" 
            name="Home" 
            element={
              <ProtectedRoute>
                <DefaultLayout />
              </ProtectedRoute>
            } 
          />
        </Routes>
      </Suspense>
    </HashRouter>
  )
}

export default App
