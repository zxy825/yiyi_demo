package com.yiyi.ootd.common;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Wraps every API response with a consistent envelope.
 *
 * @param <T> response payload type
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponse<T> {

    private boolean success;
    private String message;
    private T data;

    /**
     * Builds a success response.
     *
     * @param data response data
     * @param <T>  payload type
     * @return success envelope
     */
    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>(true, "OK", data);
    }

    /**
     * Builds an error response.
     *
     * @param message error message
     * @param <T>     payload type
     * @return error envelope
     */
    public static <T> ApiResponse<T> error(String message) {
        return new ApiResponse<>(false, message, null);
    }
}

