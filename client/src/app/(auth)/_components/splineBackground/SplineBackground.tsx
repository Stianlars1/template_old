"use client";
import React from "react";
import Spline from "@splinetool/react-spline/";

export const SplineBackground = () => {
  const [hasMounted, setHasMounted] = React.useState(false);
  React.useEffect(() => {
    setHasMounted(true);
  }, []);

  if (!hasMounted) {
    return null;
  }
  return (
    <Spline scene="https://prod.spline.design/W3qfcaDe-3ZiUGAI/scene.splinecode" />
  );
};
