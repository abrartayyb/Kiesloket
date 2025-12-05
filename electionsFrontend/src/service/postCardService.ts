import { PostResponseDto } from "@/dto/response/postResponseDto";
import { API_CONFIG } from "@/config/api";
import { authenticatedFetch } from "@/service/sessionService";  // <-- BELANGRIJK!

// POST /createPost
export async function createPost(
  title: string,
  content: string,
  publishedBy: string
): Promise<PostResponseDto> {

  const payload = { title, content, publishedBy };

  const res = await authenticatedFetch(`${API_CONFIG.BACKEND_URL}/api/createPost`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(payload)
  });

  if (!res.ok) {
    const error = await res.json().catch(() => null);
    throw new Error(error?.message || "Post niet opgeslagen");
  }

  return await res.json();
}

// GET /posts
export async function getPostCards(): Promise<PostResponseDto[]> {
  const res = await fetch(`${API_CONFIG.BACKEND_URL}/api/posts`);

  if (!res.ok) throw new Error("Posts konden niet geladen worden");

  return await res.json();
}
