package net.maybemc.moogle.generator;

/**
 * @author Nico_ND1
 */
public class MoogleGenerateEmptyException extends RuntimeException {
    public MoogleGenerateEmptyException() {
    }

    public MoogleGenerateEmptyException(String message) {
        super(message);
    }

    public MoogleGenerateEmptyException(String message, Throwable cause) {
        super(message, cause);
    }

    public MoogleGenerateEmptyException(Throwable cause) {
        super(cause);
    }

    public MoogleGenerateEmptyException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
