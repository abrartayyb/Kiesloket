import type {LogInRequestDto} from '@/dto/request/logInRequestDto'
import type {LogInResponseDto} from '@/dto/response/logInResponseDto'
import {SessionService} from './sessionService'

export class LogInService {
  private static readonly API_URL = 'http://localhost:8080/authentication/logIn'

  static async logIn(request: LogInRequestDto): Promise<{
    data: LogInResponseDto | null
    status: number
    sessionCreated: boolean
  }> {
    const response = await fetch(this.API_URL, {
      method: 'POST',
      headers: {'Content-Type': 'application/json'},
      body: JSON.stringify(request)
    })

    const status = response.status
    let data: LogInResponseDto | null = null

    try {
      const contentType = response.headers.get('content-type')
      if (contentType && contentType.indexOf('application/json') !== -1) {
        data = await response.json() as LogInResponseDto
      } else {
        console.warn('Expected JSON response but got:', contentType)
        data = null
      }
    } catch (parseError) {
      console.warn('Failed to parse response:', parseError)
      data = null
    }

    // Save the session token if login was successful
    const sessionCreated = response.status === 200 && SessionService.saveToken(response)

    return {data, status, sessionCreated}
  }
}
