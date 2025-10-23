"use server";

import { API_URL_AUTH_FORGOT_PASSWORD } from "@/utils/urls";
import { APPLICATION_JSON_V1 } from "@/utils/headers";

interface ForgotPasswordState {
  success: boolean;
  message: string;
  renderInForm: boolean;
}

export const forgotPassword = async (
  _state: unknown,
  formData: FormData,
): Promise<ForgotPasswordState> => {
  const email = formData.get("email") as string;
  console.log("email", email);

  if (!email) {
    return {
      success: false,
      message: "Email is required",
      renderInForm: false,
    };
  }

  try {
    const response = await fetch(API_URL_AUTH_FORGOT_PASSWORD, {
      method: "POST",
      body: JSON.stringify({ email }),
      headers: {
        ...APPLICATION_JSON_V1,
      },
    });

    if (response.status === 429) {
      console.error("Too many requests. Please try again later.");
      return {
        success: false,
        message: "Too many requests. Please try again later.",
        renderInForm: false,
      };
    }

    if (response.status === 400) {
      console.error("Email address not found.");

      return {
        success: false,
        message: "Email address not found.",
        renderInForm: true,
      };
    }

    if (!response.ok) {
      console.error("An error occurred. Please try again later.");
      return {
        success: false,
        message: "An error occurred. Please try again later.",
        renderInForm: false,
      };
    }

    return {
      success: true,
      message: "A password reset link has been sent to your email.",
      renderInForm: false,
    };
  } catch (error) {
    console.error("Forgot password error:", error);

    return {
      success: false,
      message: "An error occurred. Please try again later.",
      renderInForm: false,
    };
  }
};
