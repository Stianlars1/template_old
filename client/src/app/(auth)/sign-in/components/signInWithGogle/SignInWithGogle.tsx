"use client";
import React, { useEffect, useRef, useState } from "react";
import styles from "./signInWithGoogle.module.css";
import { loginWithGoogle } from "@/app/actions/auth/signIn";

export const SignInWithGoogle = () => {
  const buttonRef = useRef<HTMLDivElement>(null);
  const [hasMounted, setHasMounted] = useState(false);
  const isInitialized = useRef(false);

  const handleCredentialResponse = async (response: { credential: string }) => {
    console.log("== handleCredentialResponse ==");
    console.log("Encoded JWT ID token: ", response.credential);

    await loginWithGoogle(response.credential);
    // Send this token to your backend for validation
  };

  useEffect(() => {
    if (!hasMounted) {
      setHasMounted(true);
    }
    // Prevent double initialization during development
    if (!isInitialized.current && window?.google?.accounts) {
      console.log("Initializing Google Sign-In");
      console.log("Current Origin:", window.location.origin);

      isInitialized.current = true;

      window.google.accounts.id.initialize({
        client_id: process.env.NEXT_PUBLIC_GOOGLE_CLIENT_ID as string,
        callback: handleCredentialResponse,
        auto_select: false,
        cancel_on_tap_outside: false,
        ux_mode: "popup",
      });

      window.google.accounts.id.renderButton(buttonRef.current, {
        type: "standard",
        theme: "outline",
        size: "medium",
        text: "signin_with",
        shape: "rectangular",
        longtitle: true,
      });
    }
  }, [hasMounted, buttonRef.current]);

  return (
    <div className={styles.container}>
      <div ref={buttonRef} className={styles.buttonContainer} />
    </div>
  );
};
