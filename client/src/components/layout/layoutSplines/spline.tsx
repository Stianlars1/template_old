import Spline from "@splinetool/react-spline";
import styles from "./LayoutSplines.module.css";

export const SplineItself = ({ isLightmode }: { isLightmode: boolean }) => {
  return (
    <Spline
      renderOnDemand
      className={isLightmode ? styles.light : styles.dark}
      scene={
        isLightmode ? "/spline/waves.splinecode" : "/spline/planet.splinecode"
      }
    />
  );
};
