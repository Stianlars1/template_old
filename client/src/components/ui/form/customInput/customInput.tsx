import {
  CSSProperties,
  forwardRef,
  InputHTMLAttributes,
  LabelHTMLAttributes,
  ReactElement,
  ReactNode,
} from "react";
import "./css/customInput.css";

interface CustomInputProps extends InputHTMLAttributes<HTMLInputElement> {
  width?: "100%" | "fit-content";
}

interface CustomInputLabelProps extends LabelHTMLAttributes<HTMLLabelElement> {
  children: React.ReactNode;
}

export const Input = forwardRef<HTMLInputElement, CustomInputProps>(
  ({ width, ...props }, ref) => {
    const customStyle: CSSProperties = width ? { width: width } : {};

    return (
      <input
        style={customStyle}
        {...props}
        ref={ref}
        className={`custom-input ${props.className ? props.className : " "}`}
      />
    );
  },
);

Input.displayName = "Input";

export const InputLabel = ({ children, ...props }: CustomInputLabelProps) => {
  return (
    <label
      {...props}
      className={`custom-input-label  ${
        props.className ? props.className : " "
      }`}
      style={{ fontFamily: "var(--font-geist-sans)" }}
    >
      {children}
    </label>
  );
};

export const InputWrapper = ({
  children,
  style = {},
  className = "",
}: {
  children: ReactElement | ReactElement[] | ReactNode | ReactNode[];
  style?: CSSProperties;
  className?: string;
}) => {
  return (
    <div
      style={{ ...style, fontFamily: "var(--font-geist-sans)" }}
      suppressHydrationWarning
      className={`custom-input-label-wrapper ${className}`}
    >
      {children}
    </div>
  );
};
