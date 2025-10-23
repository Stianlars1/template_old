"use client";
import { useEffect, useState } from "react";

type Theme = "dark" | "light";

interface UseSystemThemeReturn {
  theme: Theme;
  isDarkmode: boolean;
  isLightmode: boolean;
  isSupported: boolean;
}

export const useSystemTheme = (): UseSystemThemeReturn => {
  const [systemTheme, setSystemTheme] = useState<Theme>("light");
  const [isSupported, setIsSupported] = useState<boolean>(true);

  useEffect(() => {
    // Check if window and matchMedia are available
    if (typeof window === "undefined" || !window.matchMedia) {
      setIsSupported(false);
      return;
    }

    // Create media query for dark mode
    const darkThemeQuery = window.matchMedia("(prefers-color-scheme: dark)");

    // Function to update theme based on system preference
    const updateTheme = (e: MediaQueryListEvent | MediaQueryList): void => {
      setSystemTheme(e.matches ? "dark" : "light");
    };

    // Set initial theme
    updateTheme(darkThemeQuery);

    // Add listener for theme changes
    darkThemeQuery.addEventListener("change", updateTheme);

    // Cleanup
    return () => {
      darkThemeQuery.removeEventListener("change", updateTheme);
    };
  }, []);

  return {
    theme: systemTheme,
    isLightmode: systemTheme === "light",
    isDarkmode: systemTheme === "dark",
    isSupported,
  };
};
