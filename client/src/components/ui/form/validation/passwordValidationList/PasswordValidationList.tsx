import styles from "./PasswordValidationList.module.css";
import { cx } from "@/utils/cx";

interface PasswordRequirement {
  regex: RegExp;
  message: string;
  test?: (value: string) => boolean;
}

export const passwordRequirements: PasswordRequirement[] = [
  {
    regex: /.{8,}/,
    message: "At least 8 characters long",
  },
  {
    regex: /[A-Z]/,
    message: "Contains at least one uppercase letter",
  },
  {
    regex: /[a-z]/,
    message: "Contains at least one lowercase letter",
  },
  {
    regex: /[0-9]/,
    message: "Contains at least one number",
  },
];

export const PasswordValidationList = ({
  password,
  confirmPassword,
  isPasswordFocused,
}: {
  password: string;
  confirmPassword: string;
  isPasswordFocused: boolean;
}) => {
  if (!isPasswordFocused && !password) return null;

  return (
    <div className={styles.validationList}>
      <ul>
        {passwordRequirements.map((req, index) => (
          <li
            key={index}
            className={cx(
              styles.requirement,
              password && req.regex.test(password) && styles.valid,
            )}
          >
            {req.message}
          </li>
        ))}
      </ul>
      {confirmPassword && (
        <ul>
          <li
            className={cx(
              styles.requirement,
              confirmPassword && password === confirmPassword && styles.valid,
            )}
          >
            Passwords match
          </li>
        </ul>
      )}
    </div>
  );
};
