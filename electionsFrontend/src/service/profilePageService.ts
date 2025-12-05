import type {profileResponseDto} from '@/dto/response/profileResponseDto.ts';
import {API_CONFIG} from '@/config/api'
import {authenticatedFetch} from '@/service/sessionService';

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
