package WhatsTheWord;

/**
 * Generated from IDL exception "InvalidCredentials".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 05 21, 25 11:19:53 AM
 */

public final class InvalidCredentials
	extends org.omg.CORBA.UserException
{
	/** Serial version UID. */
	private static final long serialVersionUID = 1L;
	public InvalidCredentials()
	{
		super(WhatsTheWord.InvalidCredentialsHelper.id());
	}

	public java.lang.String message = "";
	public InvalidCredentials(java.lang.String _reason,java.lang.String message)
	{
		super(_reason);
		this.message = message;
	}
	public InvalidCredentials(java.lang.String message)
	{
		super(WhatsTheWord.InvalidCredentialsHelper.id());
		this.message = message;
	}
}
