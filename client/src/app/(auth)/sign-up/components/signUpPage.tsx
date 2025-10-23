"use client";
import { ReCaptcha } from "next-recaptcha-v3";
import {
  useActionState,
  useCallback,
  useEffect,
  useRef,
  useState,
} from "react";
import { Form } from "@/components/ui/form/customForm/customForm";
import { Button } from "@/components/ui/button/button";
import {
  Input,
  InputLabel,
  InputWrapper,
} from "@/components/ui/form/customInput/customInput";
import {
  AvailableType,
  checkAvailability,
  signUp,
} from "@/app/actions/auth/signUp";
import styles from "./signUpPage.module.css";
import debounce from "lodash/debounce";
import type { AuthResponse } from "@/types/auth";
import { cx } from "@/utils/cx";
import {
  passwordRequirements,
  PasswordValidationList,
} from "@/components/ui/form/validation/passwordValidationList/PasswordValidationList";
import { StepIndicator } from "@/app/(auth)/sign-up/components/stepIndicator/stepIndicator";
import { FormSwitcher } from "@/app/(auth)/_components/formSwitcher/formSwitcher";

interface RegisterState {
  error?: string;
  success?: boolean;
  user?: Pick<AuthResponse, "user">;
}

export const SignUpPage = () => {
  const [state, dispatch] = useActionState<RegisterState | null, FormData>(
    signUp,
    null,
  );
  const recaptchaRef = useRef<HTMLInputElement>(null);
  const [token, setToken] = useState<string>("");
  const [recaptchaKey, setRecaptchaKey] = useState<string>("");

  const [currentStep, setCurrentStep] = useState(1);
  const [formData, setFormData] = useState({
    username: "",
    firstName: "",
    lastName: "",
    displayName: "",
    email: "",
    password: "",
    confirmPassword: "",
  });
  const [isPasswordFocused, setIsPasswordFocused] = useState(false);

  const [isCheckingUsername, setIsCheckingUsername] = useState(false);
  const [isCheckingEmail, setIsCheckingEmail] = useState(false);
  const [usernameAvailable, setUsernameAvailable] =
    useState<AvailableType | null>(null);
  const [emailAvailable, setEmailAvailable] = useState<AvailableType | null>(
    null,
  );

  const debouncedUsernameCheck = useCallback(
    debounce(async (username: string) => {
      if (username.length < 1) {
        setUsernameAvailable(null);
        setIsCheckingUsername(false);
        return;
      }

      try {
        const available = await checkAvailability("username", username);
        setUsernameAvailable(available);
      } catch (error) {
        console.error("Error checking username availability:", error);
        setUsernameAvailable(null);
      } finally {
        setIsCheckingUsername(false);
      }
    }, 500),
    [],
  );

  const debouncedEmailCheck = useCallback(
    debounce(async (email: string) => {
      if (!email.includes("@")) {
        setEmailAvailable(null);
        setIsCheckingEmail(false);
        return;
      }

      try {
        const available = await checkAvailability("email", email);
        setEmailAvailable(available);
      } catch (error) {
        console.error("Error checking email availability:", error);
        setEmailAvailable(null);
      } finally {
        setIsCheckingEmail(false);
      }
    }, 500),
    [],
  );

  useEffect(() => {
    return () => {
      debouncedUsernameCheck.cancel();
      debouncedEmailCheck.cancel();
    };
  }, [debouncedUsernameCheck, debouncedEmailCheck]);

  useEffect(() => {
    if (token && recaptchaRef.current) {
      recaptchaRef.current.value = token;
    }
  }, [token]);

  const handleInputChange = (e: React.ChangeEvent<HTMLInputElement>) => {
    const { name, value } = e.target;
    setFormData((prev) => ({ ...prev, [name]: value }));
  };

  const handleUsernameChange = (e: React.ChangeEvent<HTMLInputElement>) => {
    handleInputChange(e);
    setIsCheckingUsername(true);
    debouncedUsernameCheck(e.target.value);
  };

  const handleEmailChange = (e: React.ChangeEvent<HTMLInputElement>) => {
    handleInputChange(e);
    setIsCheckingEmail(true);
    debouncedEmailCheck(e.target.value);
  };

  const handleNextStep = () => {
    setCurrentStep((prev) => Math.min(prev + 1, 3));
  };

  const handlePreviousStep = () => {
    setCurrentStep((prev) => Math.max(prev - 1, 1));
  };

  const handleOnFocus = () => {
    // make the verify-recaptcha re-render by key
    setRecaptchaKey(Date.now().toString());
  };

  const renderStep = () => {
    switch (currentStep) {
      case 1:
        return (
          <InputWrapper>
            <InputLabel htmlFor="username">Username</InputLabel>
            <Input
              width="100%"
              autoComplete="text"
              type="text"
              id="username"
              name="username"
              value={formData.username}
              placeholder="Enter a username"
              onChange={handleUsernameChange}
            />
            {isCheckingUsername && (
              <div className={styles.availabilityCheck}>
                Checking availability...
              </div>
            )}
            {usernameAvailable !== null && !isCheckingUsername && (
              <div
                className={`${styles.availabilityCheck} ${usernameAvailable.available ? styles.available : styles.unavailable}`}
              >
                {usernameAvailable.message}
              </div>
            )}
          </InputWrapper>
        );

      case 2:
        return (
          <>
            <InputWrapper>
              <InputLabel htmlFor="firstName">First Name</InputLabel>
              <Input
                width="100%"
                autoComplete="given-name"
                type="text"
                id="firstName"
                name="firstName"
                value={formData.firstName}
                placeholder="Enter your first name"
                onChange={handleInputChange}
              />
            </InputWrapper>

            <InputWrapper>
              <InputLabel htmlFor="lastName">Last Name</InputLabel>
              <Input
                width="100%"
                autoComplete="family-name"
                type="text"
                id="lastName"
                name="lastName"
                value={formData.lastName}
                placeholder="Enter your last name"
                onChange={handleInputChange}
              />
            </InputWrapper>

            <InputWrapper>
              <InputLabel htmlFor="displayName">Display Name</InputLabel>
              <InputLabel>
                Pick any display name you want - your real name or artist name
                work great.
              </InputLabel>
              <Input
                width="100%"
                type="text"
                id="displayName"
                name="displayName"
                value={formData.displayName}
                placeholder="Choose a display name"
                onChange={handleInputChange}
              />
            </InputWrapper>
          </>
        );

      case 3:
        return (
          <>
            <InputWrapper>
              <InputLabel htmlFor="email">Email</InputLabel>
              <Input
                width="100%"
                autoComplete="email"
                type="email"
                id="email"
                name="email"
                value={formData.email}
                placeholder="Enter your email"
                onChange={handleEmailChange}
              />
              {isCheckingEmail && <div>Checking availability...</div>}
              {emailAvailable !== null && !isCheckingEmail && (
                <div
                  className={`${styles.availabilityCheck} ${emailAvailable.available ? styles.available : styles.unavailable}`}
                >
                  {emailAvailable.message}
                </div>
              )}
            </InputWrapper>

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
              <InputLabel htmlFor="confirmPassword">
                Confirm Password
              </InputLabel>
              <Input
                width="100%"
                autoComplete="new-password"
                type="password"
                id="confirmPassword"
                name="confirmPassword"
                value={formData.confirmPassword}
                placeholder="Confirm your password"
                onFocus={handleOnFocus}
                onChange={handleInputChange}
              />
            </InputWrapper>
          </>
        );

      default:
        return null;
    }
  };

  const canProceedToNextStep = () => {
    switch (currentStep) {
      case 1:
        return (
          formData.username &&
          usernameAvailable?.available &&
          !isCheckingUsername
        );
      case 2:
        return formData.firstName && formData.lastName && formData.displayName;
      case 3:
        const isPasswordValid = passwordRequirements.every((req) =>
          req.regex.test(formData.password),
        );
        return (
          formData.email &&
          formData.password &&
          formData.confirmPassword &&
          formData.password === formData.confirmPassword &&
          isPasswordValid &&
          emailAvailable?.available &&
          !isCheckingEmail
        );
      default:
        return false;
    }
  };

  return (
    <>
      <Form action={dispatch} className={styles.card}>
        <StepIndicator currentStep={currentStep} totalSteps={3} />
        {/* Hidden inputs to maintain state from previous steps */}
        {currentStep === 3 && (
          <>
            <input type="hidden" name="username" value={formData.username} />
            <input type="hidden" name="firstName" value={formData.firstName} />
            <input type="hidden" name="lastName" value={formData.lastName} />
            <input
              type="hidden"
              name="displayName"
              value={formData.displayName}
            />
          </>
        )}
        {renderStep()}

        <input
          ref={recaptchaRef}
          key={token}
          readOnly
          aria-hidden
          style={{ display: "none" }}
          value={token}
          id="recaptcha"
          name="recaptcha"
        />

        {state?.error && <div className={styles.formError}>{state.error}</div>}

        <div
          className={cx(
            styles.buttonContainer,
            currentStep > 1 && styles.hasMoreButtons,
          )}
        >
          {currentStep > 1 && (
            <Button
              type="button"
              variant="outline"
              onClick={handlePreviousStep}
            >
              Previous
            </Button>
          )}

          {currentStep < 3 ? (
            <Button
              type="button"
              variant="outline"
              onClick={handleNextStep}
              disabled={!canProceedToNextStep()}
              className={styles.nextPrimaryButton}
            >
              Next
            </Button>
          ) : (
            <Button
              type="submit"
              variant="primary"
              disabled={!canProceedToNextStep()}
              className={styles.nextPrimaryButton}
            >
              Register
            </Button>
          )}
        </div>

        <FormSwitcher variant={"sign-up"} />
      </Form>
      <ReCaptcha
        key={recaptchaKey}
        onValidate={setToken}
        action="signup_page"
      />
    </>
  );
};
