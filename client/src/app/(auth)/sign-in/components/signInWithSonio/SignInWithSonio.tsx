"use client";
import { Form } from "@/components/ui/form/customForm/customForm";
import {
  Input,
  InputLabel,
  InputWrapper,
} from "@/components/ui/form/customInput/customInput";
import { Button } from "@/components/ui/button/button";
import { useActionState } from "react";
import { signIn } from "@/app/actions/auth/signIn";
import type { AuthResponse } from "@/types/auth";
import styles from "./SignInWithSonio.module.css";

interface SignInState {
  error?: string;
  success?: boolean;
  user?: Pick<AuthResponse, "user">;
}

export const SignInWithSonio = () => {
  const [state, dispatch] = useActionState<SignInState | null, FormData>(
    signIn,
    null,
  );
  return (
    <Form action={dispatch}>
      <InputWrapper>
        <InputLabel htmlFor="email">Email</InputLabel>
        <Input
          width={"100%"}
          autoFocus={true}
          autoComplete={"email"}
          type="email"
          id="email"
          name={"email"}
          placeholder={"Enter your email"}
        />
      </InputWrapper>

      <InputWrapper>
        <InputLabel htmlFor="password">Password</InputLabel>
        <Input
          width={"100%"}
          autoFocus={true}
          autoComplete={"current-password"}
          type="password"
          id="password"
          name={"password"}
          placeholder={"Enter your password"}
        />
      </InputWrapper>

      {state?.error && <div className={styles.formError}>{state.error}</div>}

      <Button
        onColoredBg={true}
        width={"100%"}
        variant="primary"
        type={"submit"}
      >
        Sign in
      </Button>
    </Form>
  );
};
