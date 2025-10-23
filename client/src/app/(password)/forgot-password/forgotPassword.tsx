"use client";
import { GlassyWrapper } from "@/components/ui/glassyWrapper/glassyWrapper";
import { useActionState, useState } from "react";
import { Form } from "@/components/ui/form/customForm/customForm";
import {
  Input,
  InputLabel,
  InputWrapper,
} from "@/components/ui/form/customInput/customInput";
import { forgotPassword } from "@/app/actions/auth/forgotPassword";
import { Button } from "@/components/ui/button/button";
import { SimpleError } from "@/components/ui/error/simpleError/simpleError";

export const ForgotPassword = () => {
  const [state, dispatch] = useActionState(forgotPassword, undefined);
  const [email, setEmail] = useState<string>("");
  const renderOutsideForm =
    state?.success ||
    (!state?.success && !!state?.message.length && !state.renderInForm);
  const invalidEmail =
    !state?.success && !!state?.message.length && state.renderInForm;

  if (renderOutsideForm) {
    return (
      <GlassyWrapper>
        <h1>{state.message}</h1>

        {!state?.success && state.message.includes("An error occurred") && (
          <Button variant={"primary"} onClick={() => window.location.reload()}>
            Try again
          </Button>
        )}
      </GlassyWrapper>
    );
  }

  return (
    <GlassyWrapper>
      <Form action={dispatch}>
        <div>
          <h1>Reset your password</h1>
          {state && invalidEmail && <SimpleError message={state.message} />}
        </div>
        <InputWrapper>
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

        <Button variant={"primary"} type="submit">
          Sende reset password link
        </Button>
      </Form>
    </GlassyWrapper>
  );
};
