import { geistMono, geistSans } from "@/fonts/geist";
import "../globals.css";
import { Shell } from "@/components/layout/shell/shell";
import React from "react";
import { LayoutSplines } from "@/components/layout/layoutSplines/LayoutSplines";

export default function RootLayout({
  children,
}: Readonly<{
  children: React.ReactNode;
}>) {
  return (
    <html lang="en">
      <body className={`${geistSans.variable} ${geistMono.variable}`}>
        <LayoutSplines />

        <Shell>{children}</Shell>
      </body>
    </html>
  );
}
