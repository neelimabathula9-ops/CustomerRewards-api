package com.cap.exeception;


	import java.time.LocalDateTime;
	import java.util.Map;

	import org.springframework.http.HttpStatus;
	import org.springframework.http.ResponseEntity;
	import org.springframework.web.bind.annotation.ExceptionHandler;
	import org.springframework.web.bind.annotation.RestControllerAdvice;

	@RestControllerAdvice
	public class GlobalExceptionHandler {

	    @ExceptionHandler(CustomerNotFoundException.class)
	    public ResponseEntity<Map<String, Object>> handleCustomerNotFound(
	            CustomerNotFoundException exception) {

	        return buildResponse(
	                HttpStatus.NOT_FOUND,
	                exception.getMessage());
	    }

	    @ExceptionHandler(InvalidTransactionException.class)
	    public ResponseEntity<Map<String, Object>> handleInvalidTransaction(
	            InvalidTransactionException exception) {

	        return buildResponse(
	                HttpStatus.BAD_REQUEST,
	                exception.getMessage());
	    }

	    private ResponseEntity<Map<String, Object>> buildResponse(
	            HttpStatus status,
	            String message) {

	        Map<String, Object> response = Map.of(
	                "timestamp", LocalDateTime.now(),
	                "status", status.value(),
	                "error", status.getReasonPhrase(),
	                "message", message);

	        return ResponseEntity.status(status).body(response);
	    }
	

}
