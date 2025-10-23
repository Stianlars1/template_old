import type { Metadata } from "next";
import { SignInWithGoogle } from "@/app/(auth)/sign-in/components/signInWithGogle/SignInWithGogle";
import { SignInWithSonio } from "@/app/(auth)/sign-in/components/signInWithSonio/SignInWithSonio";
import styles from "./page.module.css";
import { OrSignInWith } from "@/app/(auth)/sign-in/components/orSignInWith/orSignInWith";
import Spline from "@splinetool/react-spline/next";
import { FormSwitcher } from "@/app/(auth)/_components/formSwitcher/formSwitcher";
import { APP_NAME } from "@/utils/config";

export const metadata: Metadata = {
  title: `${APP_NAME} | sign-in`,
  description: `Log in with your ${APP_NAME} account, Google, or Apple.`,
};

export default async function SignIn() {
  return (
    <div className={styles.login}>
      <div className={styles.left}>
        <div className={styles.signInCard}>
          <h1 className={styles.title}>Sign in to {APP_NAME}</h1>

          <SignInWithSonio />

          <OrSignInWith />

          <SignInWithGoogle />

          <FormSwitcher variant={"sign-in"} />
        </div>
      </div>

      <div className={styles.right}>
        <Spline
          className={styles.piano}
          scene={"/spline/sign-in/piano.splinecode"}
        />
      </div>
    </div>
  );
}
