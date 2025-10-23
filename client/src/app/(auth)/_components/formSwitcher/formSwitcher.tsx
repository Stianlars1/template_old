import Link from "next/link";
import styles from "./formSwitcher.module.css";
import {
  ROUTE_FORGOT_PASSWORD,
  ROUTE_SIGN_IN,
  ROUTE_SIGN_UP,
} from "@/utils/urls";

interface FormSwitcherProps {
  variant: "sign-in" | "sign-up";
}

export const FormSwitcher = ({ variant }: FormSwitcherProps) => {
  const isSignIn = variant === "sign-in";
  return (
    <>
      {isSignIn && (
        <div className={styles.wrapper}>
          <p className={styles.text}>
            <>
              Not a member yet?{" "}
              <Link className={styles.link} href={ROUTE_SIGN_UP}>
                Sign up here.
              </Link>
            </>
          </p>

          <p className={styles.text}>
            <Link href={ROUTE_FORGOT_PASSWORD} className={styles.link}>
              Forgot password?
            </Link>
          </p>
        </div>
      )}

      {!isSignIn && (
        <p className={styles.text}>
          Already have an account?{" "}
          <Link className={styles.link} href={ROUTE_SIGN_IN}>
            Log in here.
          </Link>
        </p>
      )}
    </>
  );
};
