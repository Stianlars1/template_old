import styles from "./glassyWrapper.module.css";
import { ReactNode } from "react";

export const GlassyWrapper = ({ children }: { children: ReactNode }) => {
  return <div className={styles.glassyWrapper}>{children}</div>;
};
