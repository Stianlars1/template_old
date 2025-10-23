"use client";
import { GlassyWrapper } from "@/components/ui/glassyWrapper/glassyWrapper";
import { Form } from "@/components/ui/form/customForm/customForm";
import {
  Input,
  InputLabel,
  InputWrapper,
} from "@/components/ui/form/customInput/customInput";
import { Button } from "@/components/ui/button/button";
import { SimpleError } from "@/components/ui/error/simpleError/simpleError";
import { useSearchParams } from "next/navigation";
import { useActionState, useState } from "react";
import {
  resetPassword,
  ResetPasswordState,
} from "@/app/actions/auth/resetPassword";
import { PasswordValidationList } from "@/components/ui/form/validation/passwordValidationList/PasswordValidationList";
import Link from "next/link";
import { ROUTE_FORGOT_PASSWORD, ROUTE_SIGN_IN } from "@/utils/urls";
import Image from "next/image";

export const ResetPassword = () => {
  const token = useSearchParams().get("token") || "";
  const [state, dispatch] = useActionState<ResetPasswordState | null, FormData>(
    resetPassword,
    null,
  );


  const [formData, setFormData] = useState({
    password: "",
    confirmPassword: "",
  });
  const [isPasswordFocused, setIsPasswordFocused] = useState(false);

  const renderErrorInForm =
    state && !state.success && !!state.message.length && state.renderInForm;

  const showErrorScreen =
    state && !state.success && !state.renderInForm && state.message;

  const isSuccess = state && state.success;
  const handleInputChange = (e: React.ChangeEvent<HTMLInputElement>) => {
    const { name, value } = e.target;
    setFormData((prev) => ({ ...prev, [name]: value }));
  };

  if (state && showErrorScreen) {
    return (
      <GlassyWrapper>
        <h1>{state && state.message}</h1>
        {state.tryAgain && (
          <Button
            onClick={() => {
              window.location.reload();
            }}
          >
            Try again
          </Button>
        )}

        {state.goToForgotPassword && (
          <Link
            style={{ color: "inherit", textDecoration: "none" }}
            href={ROUTE_FORGOT_PASSWORD}
          >
            <Button variant={"primary"}>Get a new password reset link</Button>
          </Link>
        )}
        <Button></Button>
      </GlassyWrapper>
    );
  }

  if (state && isSuccess) {
    return (
      <GlassyWrapper>
        <Image
          src={"/static/images/checkmark_transparent.svg"}
          width={150}
          height={150}
          alt={"Checkmark"}
          aria-hidden
        />
        <h1 style={{ fontSize: "1.5rem", maxWidth: "650px" }}>
          {state.message}
        </h1>

        <Link href={ROUTE_SIGN_IN}>
          <Button variant={"primary"}>Go to log in</Button>
        </Link>
      </GlassyWrapper>
    );
  }

  return (
    <GlassyWrapper>
      <Form action={dispatch}>
        <div>
          <h1>Reset your password</h1>
          {renderErrorInForm && <SimpleError message={state.message} />}
        </div>

        <InputWrapper>
          <InputLabel htmlFor="password">Password</InputLabel>
          <Input
            width="100%"
            autoComplete="new-password"
            type="password"
            id="password"
            name="password"
            value={formData.password}
            placeholder="Enter your password"
            onChange={handleInputChange}
            onFocus={() => setIsPasswordFocused(true)}
            onBlur={() => setIsPasswordFocused(false)}
          />
          <PasswordValidationList
            password={formData.password}
            confirmPassword={formData.confirmPassword}
            isPasswordFocused={isPasswordFocused}
          />
        </InputWrapper>

        <InputWrapper>
          <InputLabel htmlFor="confirmPassword">Confirm Password</InputLabel>
          <Input
            width="100%"
            autoComplete="new-password"
            type="password"
            id="confirmPassword"
            name="confirmPassword"
            value={formData.confirmPassword}
            placeholder="Confirm your password"
            onChange={handleInputChange}
          />
        </InputWrapper>

        <input
          readOnly
          aria-hidden
          value={token}
          type={"hidden"}
          name={"token"}
          id={"token"}
        />

        <Button variant={"primary"} type="submit">
          Update password
        </Button>
      </Form>
    </GlassyWrapper>
  );
};
