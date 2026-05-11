package com.yiyi.ootd.common;

/**
 * Represents predictable business-level failures.
 */
public class BusinessException extends RuntimeException {

    /**
     * Creates a business exception with a readable message.
     *
     * @param message error message
     */
    public BusinessException(String message) {
        super(message);
    }
}

