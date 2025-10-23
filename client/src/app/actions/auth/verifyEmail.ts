"use server";
import { API_URL_AUTH_VERIFY_EMAIL } from "@/utils/urls";

export type EmailVerificationResponse = {
  success: boolean;
  message: string;
};

export async function verifyEmail(
  token: string,
): Promise<EmailVerificationResponse> {
  try {
    if (!token) {
      console.error("Verification token is required");
      return {
        success: false,
        message: "Verification token is required",
      };
    }

    const response = await fetch(`${API_URL_AUTH_VERIFY_EMAIL}/${token}`, {
      method: "GET",
      headers: {
        "Content-Type": "application/json",
      },
    });

    console.log("response", response);

    if (response.ok) {
      console.log("Email verified successfully!");
      return {
        success: true,
        message: "Email verified successfully!",
      };
    }

    console.error("Invalid or expired verification link.");
    return {
      success: false,
      message: "Invalid or expired verification link.",
    };
  } catch (error) {
    console.error("Email verification error:", error);
    return {
      success: false,
      message: "Failed to verify email. Please try again later.",
    };
  }
}
