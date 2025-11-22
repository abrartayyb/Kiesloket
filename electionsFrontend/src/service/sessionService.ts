import router from '@/router'
import {API_CONFIG} from '@/config/api'


interface JWTPayload {
  sub: string       // username (subject)
  iss: string       // issuer
  exp: number       // expiration timestamp
  iat: number       // issued at timestamp
  role: string
}

/**
 * Session service to manage JWT tokens
 */
export class SessionService {
  private static readonly TOKEN_KEY = 'jwt_token'
  // Buffer time (5 minutes) before token expiration to consider it as expired
  private static readonly EXPIRATION_BUFFER = 5 * 60 * 1000 // milliseconds

  /**
   * Save JWT token from login/signup response
   * @param response Fetch response containing JWT in Authorization header
   * @returns true if token was found and saved, false otherwise
   */
  static saveToken(response: Response): boolean {
    const token = response.headers.get('Authorization')
    if (token && token.startsWith('Bearer ')) {
      const jwtToken = token.substring(7) // Remove 'Bearer '
      sessionStorage.setItem(this.TOKEN_KEY, jwtToken)
      return true
    }
    return false
  }

  /**
   * Get stored JWT token
   * @returns The stored token or null if not found
   */
  static getToken(): string | null {
    return sessionStorage.getItem(this.TOKEN_KEY)
  }

  /**
   * Clear stored token and session data
   */
  static clearToken(): void {
    sessionStorage.removeItem(this.TOKEN_KEY)
  }

  /**
   * Perform logout by clearing session and notifying backend
   */
  static async logout(): Promise<void> {
    const token = this.getToken()
    if (token) {
      try {
        // Notify backend about logout
        await fetch(`${API_CONFIG.BACKEND_URL}/authentication/logout`, {
          method: 'POST',
          headers: {
            'Content-Type': 'application/json'
          }
        })
      } catch (e) {
        console.error('Error during logout:', e)
      }
    }

    // Clear session data regardless of backend call success
    this.clearToken()

    // Redirect to login page
    await router.push('/login')
  }

  /**
   * Parse a JWT token and return its payload
   */
  private static parseToken(token: string): JWTPayload | null {
    try {
      // Remove 'Bearer ' prefix if present
      const tokenOnly = token.startsWith('Bearer ') ? token.slice(7) : token
      const base64Payload = tokenOnly.split('.')[1]
      const payload = atob(base64Payload)
      return JSON.parse(payload) as JWTPayload
    } catch (e) {
      console.error('Error parsing JWT token:', e)
      return null
    }
  }

  /**
   * Check if the token has expired (including buffer time)
   */
  private static isTokenExpired(token: string): boolean {
    const payload = this.parseToken(token)
    if (!payload) return true

    // Convert exp to milliseconds and subtract buffer time
    const expirationTime = payload.exp * 1000 - this.EXPIRATION_BUFFER
    return Date.now() >= expirationTime
  }

  /**
   * Check if there is an active and valid session
   */
  static isAuthenticated(): boolean {
    const token = this.getToken()
    if (!token) return false

    // Check if token is expired
    if (this.isTokenExpired(token)) {
      this.logout().then(r => router.push('/login')) // Clean up expired token
      return false
    }
    return true
  }

  /**
   * Fetch interceptor that adds JWT token to requests and handles auth errors
   * @param url The request URL
   * @param options Fetch options
   * @returns Fetch response
   */
  static async fetch(url: string, options: RequestInit = {}): Promise<Response> {
    // Add Authorization header if token exists
    const token = this.getToken()
    if (token) {
      options.headers = {
        ...options.headers,
        'Authorization': `Bearer ${token}`
      }
    }

    try {
      const response = await fetch(url, options)

      // Handle 401 Unauthorized
      if (response.status === 401) {
        this.clearToken() // Clear invalid token
        await router.push('/login') // Redirect to login page
        throw new Error('Session expired or invalid')
      }

      // Save new token if present in response
      const newToken = response.headers.get('Authorization')
      if (newToken && newToken.startsWith('Bearer ')) {
        this.saveToken(response)
      }

      return response
    } catch (error) {
      console.error('Request failed:', error)
      throw error
    }
  }

  static getUserRole(): string | null {
    const token = this.getToken()
    if (!token) return null

    const payload = this.parseToken(token)
    return payload?.role ?? null
  }
}

// Create a wrapped fetch function that uses the session interceptor
export const authenticatedFetch = SessionService.fetch.bind(SessionService)
