package com.yiyi.ootd.common;

import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Translates exceptions into frontend-friendly responses.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Handles business exceptions.
     *
     * @param exception business exception
     * @return error response
     */
    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ApiResponse<Void>> handleBusinessException(BusinessException exception) {
        return ResponseEntity.badRequest().body(ApiResponse.error(exception.getMessage()));
    }

    /**
     * Handles request body validation failures.
     *
     * @param exception validation exception
     * @return error response
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Void>> handleMethodArgumentNotValid(MethodArgumentNotValidException exception) {
        String message = exception.getBindingResult().getFieldErrors().stream()
                .findFirst()
                .map(error -> error.getDefaultMessage())
                .orElse("请求参数不合法");
        return ResponseEntity.badRequest().body(ApiResponse.error(message));
    }

    /**
     * Handles form and query validation failures.
     *
     * @param exception validation exception
     * @return error response
     */
    @ExceptionHandler({BindException.class, ConstraintViolationException.class})
    public ResponseEntity<ApiResponse<Void>> handleBindException(Exception exception) {
        return ResponseEntity.badRequest().body(ApiResponse.error("请求参数不合法"));
    }

    /**
     * Handles unknown failures.
     *
     * @param exception unexpected exception
     * @return error response
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Void>> handleException(Exception exception) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiResponse.error("服务开小差了，请稍后再试"));
    }
}
