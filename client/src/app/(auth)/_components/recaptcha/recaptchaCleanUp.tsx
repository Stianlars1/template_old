"use client";
import { ReactNode, useEffect } from "react";

export const RecaptchaCleanUp = ({ children }: { children: ReactNode }) => {
  useEffect(() => {
    return () => {
      // Cleanup any lingering reCAPTCHA elements
      const recaptchaFrames = document.querySelectorAll(
        "iframe[src*='recaptcha']",
      );
      recaptchaFrames.forEach((frame) => frame.parentNode?.removeChild(frame));

      const badge = document.querySelector(".grecaptcha-badge");
      if (badge) badge.parentNode?.removeChild(badge);

      // Also clean up the script
      const recaptchaScript = document.querySelector(
        "script[src*='recaptcha']",
      );
      if (recaptchaScript)
        recaptchaScript.parentNode?.removeChild(recaptchaScript);
    };
  }, []);

  return <>{children}</>;
};
