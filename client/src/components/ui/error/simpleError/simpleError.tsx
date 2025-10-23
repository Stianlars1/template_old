import styles from './simpleError.module.css'
export const SimpleError = ({message}: {message: string}) => {
    return (
        <div className={styles.simpleError}>
            {message}
        </div>
    )
}