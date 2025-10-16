import type {SignUpRequestDto} from '@/dto/request/signUpRequestDto'
import type {SignUpResponseDto} from '@/dto/response/signUpResponseDto'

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

    const response = await fetch(this.API_URL, {
      method: 'POST',
      headers: {'Content-Type': 'application/json'},
      body: JSON.stringify(formattedRequest)
    })

    const status = response.status
    let data: SignUpResponseDto | string | null = null

    try {
      const contentType = response.headers.get('content-type')
      if (contentType && contentType.indexOf('application/json') !== -1) {
        data = await response.json()
      } else {
        // Handle plain text responses
        data = await response.text()
      }
    } catch (parseError) {
      console.warn('Failed to parse response:', parseError)
      data = null
    }

    return {data, status}
  }
}
