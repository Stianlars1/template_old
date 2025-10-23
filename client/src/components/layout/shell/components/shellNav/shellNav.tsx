"use client";
import { usePathname } from "next/navigation";
import Link from "next/link";
import styles from "./shellNav.module.css";
import { Inter } from "next/font/google";
import { ROUTE_ROOT, ROUTE_SIGN_IN, ROUTE_SIGN_UP } from "@/utils/urls";

const inter = Inter({ subsets: ["latin"] });
export const ShellNav = () => {
  const atPage = usePathname();
  const switchPageTitle =
    atPage.split("/")[1] === "sign-in" ? "Sign up" : "Sign in";
  const switchPageUrl =
    atPage.split("/")[1] === "sign-in" ? ROUTE_SIGN_UP : ROUTE_SIGN_IN;

  return (
    <nav className={styles.nav} style={inter.style}>
      <ul className={styles.list}>
        <Link className={styles.item} href={ROUTE_ROOT}>
          Home
        </Link>
        <Link className={styles.button} href={switchPageUrl}>
          {switchPageTitle}
        </Link>
      </ul>
    </nav>
  );
};
