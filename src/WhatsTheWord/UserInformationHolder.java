package WhatsTheWord;

/**
 * Generated from IDL struct "UserInformation".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 05 21, 25 11:19:53 AM
 */

public final class UserInformationHolder
	implements org.omg.CORBA.portable.Streamable
{
	public WhatsTheWord.UserInformation value;

	public UserInformationHolder ()
	{
	}
	public UserInformationHolder(final WhatsTheWord.UserInformation initial)
	{
		value = initial;
	}
	public org.omg.CORBA.TypeCode _type ()
	{
		return WhatsTheWord.UserInformationHelper.type ();
	}
	public void _read(final org.omg.CORBA.portable.InputStream _in)
	{
		value = WhatsTheWord.UserInformationHelper.read(_in);
	}
	public void _write(final org.omg.CORBA.portable.OutputStream _out)
	{
		WhatsTheWord.UserInformationHelper.write(_out, value);
	}
}
