package WhatsTheWord;

/**
 * Generated from IDL exception "UserActive".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at Apr 24, 2025 9:01:22 AM
 */

public final class UserActiveHolder
	implements org.omg.CORBA.portable.Streamable
{
	public WhatsTheWord.UserActive value;

	public UserActiveHolder ()
	{
	}
	public UserActiveHolder(final WhatsTheWord.UserActive initial)
	{
		value = initial;
	}
	public org.omg.CORBA.TypeCode _type ()
	{
		return WhatsTheWord.UserActiveHelper.type ();
	}
	public void _read(final org.omg.CORBA.portable.InputStream _in)
	{
		value = WhatsTheWord.UserActiveHelper.read(_in);
	}
	public void _write(final org.omg.CORBA.portable.OutputStream _out)
	{
		WhatsTheWord.UserActiveHelper.write(_out, value);
	}
}
