import type {profileResponseDto} from '@/dto/response/profileResponseDto.ts';
import {API_CONFIG} from '@/config/api'
import {authenticatedFetch} from '@/service/sessionService';

/**
 * authenticatedFetch:
 * reads the jwt token from sessionStorage
 * automatically adds the token to the authorization header: authorization: bearer <jwt-token>
 * then it sends the request back to the backend
 * if 401: then token is missing || user logged out
 * it is a secure wrapper around fetch, that manages the jwt session for us. So works like normal fetch but with built-in session handling. if logging in is required:)
 */
export async function getProfilePage(): Promise<profileResponseDto[]>{
  try{
    const res= await authenticatedFetch(`${API_CONFIG.BACKEND_URL}/api/profile`);
    if (!res.ok){
      throw new Error('Could not fetch user information');
    }
    return res.ok ? ((await res.json()) as profileResponseDto[]) : [];
  } catch (error) {
    console.error('fetch error');
    return [];
  }
}

export async function updateProfilePage(dto: profileResponseDto): Promise<profileRequestDto | null>{
  try{
    const res = await authenticatedFetch(`${API_CONFIG.BACKEND_URL}/api/profile/update`, {
      method: 'PUT',
      headers: {
        'Content-Type': 'application/json',
      },
      body: JSON.stringify(dto),
    });
    if (!res.ok){
      throw new Error('Could not update profile');
    }
    return (await res.json()) as profileResponseDto;
  } catch (error) {
    console.error('fetch error');
    return [];
  }
}
