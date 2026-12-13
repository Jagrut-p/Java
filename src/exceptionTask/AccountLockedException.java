package exceptionTask;

public class AccountLockedException extends RuntimeException
{
	public AccountLockedException(String msg)
	{
		super(msg);
	}
}
