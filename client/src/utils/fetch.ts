import { getSession, refreshAccessToken } from "@/app/actions/auth/session";

export async function fetchWithAuth(url: string, options: RequestInit = {}) {
  let { accessToken } = await getSession();

  if (!accessToken) {
    accessToken = await refreshAccessToken();
  }

  const headers = options.headers
    ? new Headers(options.headers)
    : new Headers();
  headers.set("Authorization", `Bearer ${accessToken}`);

  return fetch(url, {
    ...options,
    headers,
  });
}
