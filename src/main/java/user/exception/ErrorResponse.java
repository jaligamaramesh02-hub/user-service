package user.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;

public class ErrorResponse {


	private String message;
	private HttpStatus httpStatus;
	private LocalDateTime localDateTime;
	public String getMessage() {
		return message;
	}

	public ErrorResponse(String message, HttpStatus httpStatus, LocalDateTime localDateTime) {
		this.message = message;
		this.httpStatus = httpStatus;
		this.localDateTime = localDateTime;
	}

	public void setMessage(String message) {
		this.message = message;
	}
	public HttpStatus getHttpStatus() {
		return httpStatus;
	}
	public void setHttpStatus(HttpStatus httpStatus) {
		this.httpStatus = httpStatus;
	}
	public LocalDateTime getLocalDateTime() {
		return localDateTime;
	}
	public void setLocalDateTime(LocalDateTime localDateTime) {
		this.localDateTime = localDateTime;
	}

}
