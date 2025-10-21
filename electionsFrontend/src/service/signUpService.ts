import type {SignUpRequestDto} from '@/dto/request/signUpRequestDto'
import type {SignUpResponseDto} from '@/dto/response/signUpResponseDto'
import {SessionService} from './sessionService'
import router from '@/router'

export class SignupService {
  private static readonly API_URL = 'http://localhost:8080/authentication/signUp'

  static async signUp(request: SignUpRequestDto): Promise<{
    data: SignUpResponseDto | string | null;
    status: number
  }> {
    const formattedRequest = {
      ...request,
      dateOfBirth: request.dateOfBirth.toISOString().split('T')[0]
    }

    try {
      const response = await fetch(this.API_URL, {
        method: 'POST',
        headers: {'Content-Type': 'application/json'},
        body: JSON.stringify(formattedRequest)
      })

      const status = response.status
      let data: SignUpResponseDto | string | null = null

      // Parse the response body
      const contentType = response.headers.get('content-type')
      if (contentType && contentType.indexOf('application/json') !== -1) {
        data = await response.json()
      } else {
        data = await response.text()
      }

      // Handle successful signup
      if (response.ok) {
        // Save the JWT token if present
        const hasToken = SessionService.saveToken(response)
        if (hasToken) {
          // Redirect to home page on successful signup and token saving
          router.push('/')
        }
      }

      return {data, status}
    } catch (error) {
      console.error('Signup failed:', error)
      return {
        data: error instanceof Error ? error.message : 'Signup failed',
        status: 500
      }
    }
  }
}
