import { API_URL_AUTH_VERIFY_EMAIL_RESEND } from "@/utils/urls";

export interface ResendState {
  success: boolean;
  error?: string;
}

export const resendEmailVerification = async (
  prevState: unknown,
  formData: FormData,
): Promise<ResendState> => {
  const email = formData.get("email") as string;

  try {
    const response = await fetch(API_URL_AUTH_VERIFY_EMAIL_RESEND, {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
      },
      body: JSON.stringify({ email }),
    });

    if (!response.ok) {
      return {
        success: false,
        error: await response.text(),
      };
    }

    return {
      success: true,
    };
  } catch (error) {
    return {
      success: false,
      error: (error as unknown as any).message,
    };
  }
};
