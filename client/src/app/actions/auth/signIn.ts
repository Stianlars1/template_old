"use server";
import {
  API_URL_AUTH_SIGN_IN,
  API_URL_AUTH_SIGN_IN_WITH_GOOGLE,
} from "@/utils/urls";
import { createSession } from "@/app/actions/auth/session";
import { permanentRedirect } from "next/navigation";

export async function loginWithGoogle(token: string) {
  const result = handleGoogleSignIn(token);
  if ("error" in result) {
    return result;
  }

  permanentRedirect("/?sign-in=success");
}

const handleGoogleSignIn = async (token: string) => {
  try {
    console.log("url", API_URL_AUTH_SIGN_IN_WITH_GOOGLE);
    const res = await fetch(API_URL_AUTH_SIGN_IN_WITH_GOOGLE!, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ idToken: token }),
    });

    if (!res.ok) {
      return { error: "Failed to authenticate with Google" };
    }

    const { accessToken, refreshToken, user } = await res.json();

    // Store tokens in cookies
    await createSession(accessToken, refreshToken);

    // Optionally return the user data
    return { accessToken, refreshToken, user };
  } catch (error) {
    console.error("Error during sign-in:", error);
    throw error;
  }
};

export async function signIn(prevState: unknown, formData: FormData) {
  // 1. First handle the login logic and get result
  const result = await handleSignIn(formData);

  // 3. If there was an error, return it
  if ("error" in result) {
    return result;
  }

  // 4. If successful, redirect
  permanentRedirect("/?sign-in=success");
}

// Separate function to handle the sign in logic
async function handleSignIn(formData: FormData) {
  try {
    const credentials = {
      email: formData.get("email")?.toString() || "",
      password: formData.get("password")?.toString() || "",
    };

    // Make the sign in API call
    const response = await fetch(API_URL_AUTH_SIGN_IN, {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
      },
      body: JSON.stringify(credentials),
      credentials: "include",
    });

    const data = await response.json();

    console.log("Registration response:", data);

    if (!response.ok) {
      return { error: data.message || "Registration failed" };
    }

    // Create session
    await createSession(data.accessToken, data.refreshToken);

    return { success: true, user: data.user };
  } catch (error) {
    console.error("Sign in error:", error);
    return {
      error: "Sign in failed. Please try again.",
    };
  }
}
