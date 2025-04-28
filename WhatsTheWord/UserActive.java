package WhatsTheWord;

/**
 * Generated from IDL exception "UserActive".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at Apr 24, 2025 9:01:22 AM
 */

public final class UserActive
	extends org.omg.CORBA.UserException
{
	/** Serial version UID. */
	private static final long serialVersionUID = 1L;
	public UserActive()
	{
		super(WhatsTheWord.UserActiveHelper.id());
	}

	public java.lang.String message = "";
	public UserActive(java.lang.String _reason,java.lang.String message)
	{
		super(_reason);
		this.message = message;
	}
	public UserActive(java.lang.String message)
	{
		super(WhatsTheWord.UserActiveHelper.id());
		this.message = message;
	}
}
