package WhatsTheWord;

/**
 * Generated from IDL exception "InvalidCredentials".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at Apr 24, 2025 9:01:22 AM
 */

public final class InvalidCredentialsHolder
	implements org.omg.CORBA.portable.Streamable
{
	public WhatsTheWord.InvalidCredentials value;

	public InvalidCredentialsHolder ()
	{
	}
	public InvalidCredentialsHolder(final WhatsTheWord.InvalidCredentials initial)
	{
		value = initial;
	}
	public org.omg.CORBA.TypeCode _type ()
	{
		return WhatsTheWord.InvalidCredentialsHelper.type ();
	}
	public void _read(final org.omg.CORBA.portable.InputStream _in)
	{
		value = WhatsTheWord.InvalidCredentialsHelper.read(_in);
	}
	public void _write(final org.omg.CORBA.portable.OutputStream _out)
	{
		WhatsTheWord.InvalidCredentialsHelper.write(_out, value);
	}
}
