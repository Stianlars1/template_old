"use server";

import { API_URL_AUTH_RESET_PASSWORD } from "@/utils/urls";
import { APPLICATION_JSON_V1 } from "@/utils/headers";

export interface ResetPasswordState {
  success: boolean;
  message: string;
  renderInForm: boolean;
  tryAgain: boolean;
  goToForgotPassword: boolean;
  goToLogin: boolean;
}

const defaultState = {
  renderInForm: false,
  tryAgain: false,
  goToForgotPassword: false,
  goToLogin: false,
};

export const resetPassword = async (
  _state: unknown,
  formData: FormData,
): Promise<ResetPasswordState> => {
  const password = formData.get("password") as string;
  const token = formData.get("token") as string;
  console.log("password", password);

  if (!password) {
    return {
      success: false,
      message: "Password is required",
      ...defaultState,
    };
  }

  if (!token) {
    return {
      success: false,
      message: "No token received",
      ...defaultState,
      goToForgotPassword: true,
    };
  }

  try {
    const response = await fetch(API_URL_AUTH_RESET_PASSWORD, {
      method: "POST",
      body: JSON.stringify({ token, newPassword: password }),
      headers: {
        ...APPLICATION_JSON_V1,
      },
    });
    const message = await response.text();
    console.log("message", message);

    if (response.status === 400) {
      console.error("Status 400");

      const invalidToken = message.includes("Invalid");
      const hasExpired = message.includes("expired");
      const wasSamePassword = message.includes("same password");
      if (invalidToken || hasExpired) {
        return {
          success: false,
          message: "Invalid or expired token.",
          ...defaultState,
          goToForgotPassword: true,
        };
      }

      if (wasSamePassword) {
        return {
          success: false,
          message: "You cannot use the same password.",
          ...defaultState,
          renderInForm: true,
        };
      }
    }

    if (!response.ok) {
      console.error("An error occurred. Please try again later.", message);
      return {
        success: false,
        message: "An error occurred. Please try again later.",
        ...defaultState,
        renderInForm: true,
      };
    }

    return {
      success: true,
      message: "Your password has been successfully reset.",
      ...defaultState,
      goToLogin: true,
    };
  } catch (error) {
    console.error("Reset password error:", error);

    return {
      success: false,
      message: "An error occurred. Please try again later.",
      ...defaultState,
      renderInForm: false,
      tryAgain: true,
    };
  }
};
