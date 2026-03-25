import axios from 'axios'

const API_URL = '/api'

const login = async (username, password) => {
  try {
    const response = await axios.get(`${API_URL}/user-service/users?name=${username}`)
    const user = response.data

    if (user && user.userPassword === password) {
      if (user.userName === 'admin' || user.userName === 'hoangphan') {
        const authData = {
          id: user.id,
          userName: user.userName,
          role: 'ADMIN',
          token: 'mock-jwt-token-for-admin', // Simulating a JWT Token
        }
        localStorage.setItem('adminUser', JSON.stringify(authData))
        return authData
      } else {
        throw new Error('Bạn không có quyền truy cập Admin')
      }
    } else {
      throw new Error('Sai tài khoản hoặc mật khẩu')
    }
  } catch (error) {
    if (error.response && error.response.status === 404) {
      throw new Error('Sai tài khoản hoặc mật khẩu')
    }
    throw error
  }
}

const logout = () => {
  localStorage.removeItem('adminUser')
}

const getCurrentUser = () => {
  return JSON.parse(localStorage.getItem('adminUser'))
}

export default {
  login,
  logout,
  getCurrentUser,
}
