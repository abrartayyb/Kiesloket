import axios from "axios";

const API_BASE_URL = "http://localhost:8080/api/partijen";

export interface Party {
  partyId: number;
  name: string;
  logo: string;
  factionleader: string;
  factionleaderPicture: string;
  info: string;
  opinion: string[];
  seats: number;
  website: string;
  founded: number;
}

// Haal alle partijen op
export async function getAllParties(): Promise<Party[]> {
  const response = await axios.get(API_BASE_URL);
  return response.data;
}

// Haal één partij op ID op
export async function getPartyById(id: number): Promise<Party> {
  const response = await axios.get(`${API_BASE_URL}/${id}`);
  return response.data;
}

// Voeg een nieuwe partij toe
export async function createParty(party: Party): Promise<Party> {
  const response = await axios.post(API_BASE_URL, party);
  return response.data;
}

// Update een bestaande partij
export async function updateParty(id: number, party: Party): Promise<Party> {
  const response = await axios.put(`${API_BASE_URL}/${id}`, party);
  return response.data;
}

// Verwijder een partij
export async function deleteParty(id: number): Promise<void> {
  await axios.delete(`${API_BASE_URL}/${id}`);
}
