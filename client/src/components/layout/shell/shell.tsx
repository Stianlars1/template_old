import styles from "./shell.module.css";
import Image from "next/image";
import { ReactNode } from "react";
import { ShellNav } from "@/components/layout/shell/components/shellNav/shellNav";
import { Assistant } from "next/font/google";
import { ROUTE_ROOT } from "@/utils/urls";
import Link from "next/link";
import { APP_NAME, DOMAIN } from "@/utils/config";

const logoFont = Assistant({ subsets: ["latin"] });
export const Shell = ({ children }: { children: ReactNode }) => {
  return (
    <main className={styles.shell}>
      <header className={styles.header}>
        <Link href={ROUTE_ROOT} className={styles.logoWrapper}>
          <Image
            src={"/logo2/square/black/sonio.svg"}
            alt={`${APP_NAME} logo`}
            width={35}
            height={35}
            className={styles.logo}
            quality={100}
            fetchPriority={"high"}
            priority={true}
          />
          <p className={`${logoFont.className} ${styles.logoText}`}>
            <span className={styles.fontSONIO}>{APP_NAME}.</span>
            <span className={styles.fontFM}>{DOMAIN}</span>
          </p>
        </Link>

        <ShellNav />
      </header>
      {children}
    </main>
  );
};
