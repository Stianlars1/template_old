import { cx } from "@/utils/cx";
import styles from "./stepIndicator.module.css";

interface StepProps {
  currentStep: number;
  totalSteps: number;
}

const stepTitles = ["Username", "Personal details", "Account setup"];

export const StepIndicator = ({ currentStep, totalSteps }: StepProps) => {
  return (
    <div className={styles.stepIndicator}>
      {Array.from({ length: totalSteps }, (_, index) => {
        const stepNumber = index + 1;
        const isActive = stepNumber === currentStep;
        const isCompleted = stepNumber < currentStep;

        return (
          <div
            key={index}
            className={cx(
              styles.step,
              isActive && styles.active,
              isCompleted && styles.completed,
            )}
            data-text={stepTitles[index]}
          >
            {isCompleted ? "✓" : stepNumber}
          </div>
        );
      })}
    </div>
  );
};
