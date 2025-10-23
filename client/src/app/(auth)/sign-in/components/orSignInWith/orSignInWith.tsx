import styles from "./orSignInWith.module.css";

export const OrSignInWith = () => {
  return (
    <div className={styles.relative}>
      <div className={styles.lineWrapper}>
        <span className={styles.line} />
      </div>
      <div className={styles.text}>or</div>
    </div>
  );
};
