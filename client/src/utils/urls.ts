import { APP_NAME } from "@/utils/config";

const isDevMode = process.env.NODE_ENV !== "production"; // Check if in development mode
const hostAPI = isDevMode ? "http://localhost:8080" : `https://${APP_NAME}.fm`;
const host = isDevMode ? "http://localhost:3000" : `https://${APP_NAME}.fm`;
const createUrl = (path: string) => {
  // if api => localhost:8080 else localhost:3000
  if (path.startsWith("/api")) {
    console.log("API URL", `${hostAPI}${path}`);
    return `${hostAPI}${path}`;
  }
  console.log("URL", `${host}${path}`);
  return `${host}${path}`;
};

export const API_URL_AUTH_SIGN_IN_WITH_GOOGLE = createUrl(
  "/api/auth/oauth/google",
);
// Verification || Email
export const API_URL_AUTH_VERIFY_EMAIL = createUrl("/api/verify/email");
export const API_URL_AUTH_VERIFY_EMAIL_RESEND = createUrl("/api/verify/resend");

// == Auth ==
export const API_URL_AUTH_SIGN_UP = createUrl("/api/auth/sign-up");
export const API_URL_AUTH_SIGN_IN = createUrl("/api/auth/sign-in");
export const API_URL_AUTH_REFRESH_TOKEN = createUrl("/api/auth/refresh");
export const API_URL_AUTH_CHECK_AVAILABILITY = createUrl("/api/auth/check");
export const API_URL_AUTH_VERIFY_RECAPTCHA = createUrl(
  "/api/auth/verify-recaptcha",
);

// == Password ==
export const API_URL_AUTH_FORGOT_PASSWORD = createUrl(
  "/api/password/request-reset",
);
export const API_URL_AUTH_RESET_PASSWORD = createUrl(
  "/api/password/perform-reset",
);

// public site
export const ROUTE_ROOT = createUrl("/");
export const ROUTE_PUBLIC = createUrl("/public");
export const ROUTE_SIGN_IN = createUrl("/sign-in");
export const ROUTE_SIGN_UP = createUrl("/sign-up");
export const ROUTE_FORGOT_PASSWORD = createUrl("/forgot-password");
export const ROUTE_RESET_PASSWORD = createUrl("/reset-password");
