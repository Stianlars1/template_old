"use client";
import { ReactElement } from "react";
import { Loader } from "../loader/loader";
import {
  ButtonProps,
  ButtonVariantProps,
  IconVariantPropsWithHref,
  IconVariantPropsWithOnClick,
  LinkVariantPropsWithHref,
  LinkVariantPropsWithOnClick,
} from "./buttonTypes";
import "./css/button.css";
import { getButtonClasses } from "./utils/utils";
import { useFormStatus } from "react-dom";
import { cx } from "@/utils/cx";

export const Button: React.FC<ButtonProps> = (props): ReactElement => {
  const {
    children,
    width = "fit-content",
    className = "",
    loading = false,
    variant = "default",
    onColoredBg,
    ...rest
  } = props;

  const { pending } = useFormStatus();

  // link or icon variant
  const isLink = variant === "link" || variant === "icon";
  const classNames = getButtonClasses(variant, className, loading, rest);

  // Separate props for button and link to avoid passing invalid props
  const commonProps = {
    className: `${classNames} `, // Apply the ui-kit class here
    style: { width },
    "aria-disabled": loading ? true : undefined,
  };

  if (isLink) {
    const { href, onClick, ...linkProps } = rest as
      | LinkVariantPropsWithHref
      | LinkVariantPropsWithOnClick
      | IconVariantPropsWithHref
      | IconVariantPropsWithOnClick;

    const { ...finalProps } = linkProps as typeof linkProps & {
      border?: unknown;
    };

    // Prioritize onClick over href if both are provided
    const linkHandler = onClick
      ? (e: React.MouseEvent<HTMLAnchorElement, MouseEvent>) => {
          e.preventDefault(); // Prevent default if href is present but onClick should be prioritized
          onClick(e);
        }
      : undefined;

    return (
      <a {...commonProps} href={href} onClick={linkHandler} {...finalProps}>
        <span className={cx(loading || pending ? "button-loader" : "")}>
          <Loader onColoredBg={onColoredBg} />
        </span>

        <span className={cx(loading || pending ? "button-children" : "")}>
          {children}
        </span>
      </a>
    );
  } else {
    const { disabled, ...buttonProps } = rest as ButtonVariantProps;
    return (
      <button
        {...commonProps}
        disabled={disabled || loading || pending}
        {...buttonProps}
      >
        <span
          className={cx(
            loading || pending ? "button-loader" : "button-loader-hidden",
          )}
        >
          <Loader onColoredBg={onColoredBg} />
        </span>

        <span
          className={cx(
            loading || pending ? "button-children-hidden" : "button-children",
          )}
        >
          {children}
        </span>
      </button>
    );
  }
};
