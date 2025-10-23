import type { Metadata } from "next";
import { RecaptchaProvider } from "@/app/(auth)/_components/recaptcha/recaptchaProvider";
import { SignUpPage } from "@/app/(auth)/sign-up/components/signUpPage";
import styles from "./page.module.css";
import { APP_NAME } from "@/utils/config";

export const metadata: Metadata = {
  title: `${APP_NAME} | sign-up`,
  description: "Log in with your Ampli account, Google, or Apple.",
};

export default async function SignUp() {
  return (
    <div className={styles.card}>
      <h1 className={styles.title}>Sign up for {APP_NAME}</h1>
      <RecaptchaProvider>
        <SignUpPage />
      </RecaptchaProvider>
    </div>
  );
}
