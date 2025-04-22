package ambient_intelligence.messages;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(code = HttpStatus.NOT_FOUND)
public class AfekaMessageNotFoundException extends RuntimeException {

	public AfekaMessageNotFoundException() {
	}

	public AfekaMessageNotFoundException(String message) {
		super(message);
	}

	public AfekaMessageNotFoundException(Throwable cause) {
		super(cause);
	}

	public AfekaMessageNotFoundException(String message, Throwable cause) {
		super(message, cause);
	}
}
