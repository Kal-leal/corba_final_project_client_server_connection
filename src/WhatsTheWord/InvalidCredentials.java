package WhatsTheWord;

/**
 * Generated from IDL exception "InvalidCredentials".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at May 7, 2025, 11:49:51 PM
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
