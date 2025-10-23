import { ReactElement } from "react";
import "./css/loader.css";
import { LoaderType } from "./loaderTypes";
import { cx } from "@/utils/cx";

export const Loader: React.FC<LoaderType> = ({
  widthAndHeight,
  onColoredBg = false,
}): ReactElement => {
  const width = widthAndHeight || "1em";

  return (
    <div
      className={cx("loader", onColoredBg && "onColoredBg")}
      style={{ width: width, height: width }}
    />
  );
};
