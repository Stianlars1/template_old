import { geistMono, geistSans } from "@/fonts/geist";
import "../globals.css";
import { Shell } from "@/components/layout/shell/shell";
import React from "react";
import Script from "next/script";
import { LayoutSplines } from "@/components/layout/layoutSplines/LayoutSplines";

export default function AuthLayout({
  children,
}: Readonly<{
  children: React.ReactNode;
}>) {
  return (
    <html lang="en">
      <body className={`${geistSans.variable} ${geistMono.variable}`}>
        <Script
          src="https://accounts.google.com/gsi/client"
          strategy="beforeInteractive"
        />
        <LayoutSplines />

        <Shell>{children}</Shell>
      </body>
    </html>
  );
}
