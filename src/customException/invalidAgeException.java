package customException;

public class invalidAgeException extends RuntimeException{
	public invalidAgeException(String msg)
	{
		super(msg);
	}
}
