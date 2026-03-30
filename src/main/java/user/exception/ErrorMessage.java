package user.exception;

public enum ErrorMessage {


	USER_NOT_FOUND("User is not found"),
	USER_CREATE_FAILED("User create failed"),
	USER_UPDATE_FAILED("User update failed"),
	USER_DELETE_FAILED("User delete failed");

	private final String message;

	private ErrorMessage(String message)
	{
		this.message=message;
	}
	public String getMessage()
	{
		return message;
	}
}