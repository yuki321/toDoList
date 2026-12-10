package todolist.exception;

public class ToDoOperationException extends RuntimeException {
	
	public ToDoOperationException(String message, Throwable cause) {
		super(message, cause);
	}
}

