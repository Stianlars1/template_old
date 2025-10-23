"use server";
import {
  API_URL_AUTH_CHECK_AVAILABILITY,
  API_URL_AUTH_SIGN_UP,
  API_URL_AUTH_VERIFY_RECAPTCHA,
} from "@/utils/urls";
import { createSession } from "@/app/actions/auth/session";
import { permanentRedirect } from "next/navigation";
import { registerFormSchema } from "@/lib/validation/auth";

export async function signUp(prevState: unknown, formData: FormData) {
  // 1. First verify reCAPTCHA
  const recaptchaToken = formData.get("recaptcha") as string;
  const tokenVerification = await verifyRecaptcha(recaptchaToken);

  if (!tokenVerification.success || tokenVerification.score < 0.5) {
    return { error: "Recaptcha verification failed" };
  }

  // 2. First handle the registration logic and get result
  const result = await handleRegistration(formData);

  // 3. If there was an error, return it
  if ("error" in result) {
    return result;
  }

  // 4. If successful, redirect
  permanentRedirect("/?register=success");
}

// Separate function to handle the registration logic
async function handleRegistration(formData: FormData) {
  try {
    const rawFormData = {
      email: formData.get("email")?.toString() || "",
      password: formData.get("password")?.toString() || "",
      username: formData.get("username")?.toString() || "",
      firstName: formData.get("firstName")?.toString() || "",
      lastName: formData.get("lastName")?.toString() || "",
      displayName: formData.get("displayName")?.toString() || "",
    };

    console.log("Form data being validated:", {
      ...rawFormData,
      password: rawFormData.password ? "[PRESENT]" : "[MISSING]",
    });

    const validationResult = registerFormSchema.safeParse(rawFormData);

    if (!validationResult.success) {
      console.error("Validation errors:", validationResult.error.errors);
      return { error: validationResult.error.errors[0].message };
    }

    // Make the API call
    const response = await fetch(API_URL_AUTH_SIGN_UP, {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
      },
      body: JSON.stringify(validationResult.data),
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
    console.error("Registration error:", error);
    return {
      error: "Registration failed. Please try again.",
    };
  }
}

const verifyRecaptcha = async (token: string) => {
  try {
    const response = await fetch(`${API_URL_AUTH_VERIFY_RECAPTCHA}`, {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
      },
      body: JSON.stringify({ token }),
      credentials: "include", // if you need cookies
    });

    return await response.json();
  } catch (error) {
    console.error("ReCAPTCHA verification error:", error);
    return { success: false };
  }
};

export interface AvailableType {
  available: boolean;
  message: string;
}

export const checkAvailability = async (
  field: "username" | "email",
  value: string,
): Promise<AvailableType> => {
  console.log("== checkAvailability ==");
  try {
    const url = `${API_URL_AUTH_CHECK_AVAILABILITY}?${field}=${value}`;
    console.log("\n\nChecking availability for", field, value);
    console.log("URL:", url);
    const response = await fetch(url, {
      method: "GET",
    });

    const isTaken = await response.json();
    const type = field === "username" ? "Username" : "Email";
    return {
      available: !isTaken,
      message: isTaken
        ? `${type} already ${field === "username" ? "taken" : "registered"}`
        : `${type} available`,
    };
  } catch (error) {
    console.error("Error checking availability:", error);

    return {
      available: false,
      message: "An error occurred. Please try again later.",
    };
  }
};
