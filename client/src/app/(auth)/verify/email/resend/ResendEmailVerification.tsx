"use client";

import { Form } from "@/components/ui/form/customForm/customForm";
import {
  Input,
  InputLabel,
  InputWrapper,
} from "@/components/ui/form/customInput/customInput";
import { Button } from "@/components/ui/button/button";
import {
  resendEmailVerification,
  ResendState,
} from "@/app/actions/auth/resendEmailVerification";
import { useActionState, useState } from "react";
import styles from "./ResendEmailVerification.module.css";
import { useSearchParams } from "next/navigation";
import { GlassyWrapper } from "@/components/ui/glassyWrapper/glassyWrapper";
import { APP_NAME } from "@/utils/config";

export const ResendEmailVerification = () => {
  const hasEmail = useSearchParams().get("email");
  const [email, setEmail] = useState<string>(hasEmail || "");
  const [state, dispatch] = useActionState<ResendState | null, FormData>(
    resendEmailVerification,
    null,
  );

  if (state?.success) {
    return (
      <>
        <div className={styles.form}>
          <h1>Verification link has been sent to your email</h1>
        </div>
      </>
    );
  }

  if (!state?.success && state?.error) {
    return (
      <>
        <h1>{state.error}</h1>
      </>
    );
  }

  return (
    <>
      <GlassyWrapper>
        <Form action={dispatch}>
          <h1>Verify your {APP_NAME} Account</h1>
          <InputWrapper className={styles.inputWrapper}>
            <InputLabel htmlFor="email">Email</InputLabel>
            <Input
              type="email"
              id="email"
              name="email"
              placeholder="Enter your email"
              width={"100%"}
              value={email}
              onChange={(e) => setEmail(e.target.value)}
              required
            />
          </InputWrapper>

          <Button type={"submit"} variant={"primary"}>
            Resend
          </Button>
        </Form>
      </GlassyWrapper>
    </>
  );
};
