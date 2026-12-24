package fr.eni.zoo.bll;

public class BLLException extends Exception {
	private static final long serialVersionUID = 1L;

	public BLLException(String message) {
		super(message);
	}

	public BLLException(String message, Throwable cause) {
		super(message, cause);
	}
}
