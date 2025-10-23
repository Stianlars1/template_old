"use client";
import styles from "./LayoutSplines.module.css";
import React from "react";
import { useSystemTheme } from "@/hooks/useSystemTheme";
import { SplineItself } from "@/components/layout/layoutSplines/spline";

export const LayoutSplines = () => {
  const { isLightmode } = useSystemTheme();

  return (
    <div className={styles.splineBackground}>
      <SplineItself isLightmode={isLightmode} />
    </div>
  );
};
