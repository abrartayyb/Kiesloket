// src/services/postService.ts


import { API_CONFIG } from '@/config/api.ts'

export interface Post {
  postId: number
  title: string
  content: string
  publishedBy: string
  publishingDate: string
}


export async function getAllPosts(): Promise<Post[] | null> {
  try {
    const res = await fetch (`${API_CONFIG.BACKEND_URL}/api/GetAllPost`)

    if (!res.ok) {
      console.error('Fetch failed with status:', res.status)
      return null
    }

    const data = await res.json()
    console.log('Fetched posts from service:', data)
    return data
  } catch (error) {
    console.error('Fetch error:', error)
    return null
  }
}

  export async function getPostDetail(postId: string): Promise<Post | null> {
    try {
      const res = await fetch(`${API_CONFIG.BACKEND_URL}/api/showPostPage/${postId}`)

      if (!res.ok) {
        console.error('Fetch failed with status:', res.status)
        return null
      }
      const data = await res.json()
      console.log('Fetched post details from service', data)
      return data
    } catch (error) {
      console.error('Fetch error:', error)
      return null
    }
  }

