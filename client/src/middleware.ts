import { NextRequest, NextResponse } from "next/server";
import { getSession, refreshAccessToken } from "@/app/actions/auth/session";

export default async function middleware(req: NextRequest) {
  const path = req.nextUrl.pathname;

  // Define protected routes
  const protectedRoutes = ["/profile", "/settings"];

  if (protectedRoutes.includes(path)) {
    const { accessToken } = await getSession();

    if (!accessToken) {
      try {
        // Attempt to refresh the access token
        const newAccessToken = await refreshAccessToken();
        req.headers.set("Authorization", `Bearer ${newAccessToken}`);
      } catch (error) {
        console.error("Failed to refresh access token:", error);
        return NextResponse.redirect(new URL("/sign-in", req.url));
      }
    }
  }

  return NextResponse.next();
}
