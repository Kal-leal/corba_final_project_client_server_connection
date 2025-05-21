package WhatsTheWord;

/**
 * Generated from IDL alias "UserList".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 05 21, 25 11:19:53 AM
 */

public final class UserListHolder
	implements org.omg.CORBA.portable.Streamable
{
	public WhatsTheWord.UserInformation[] value;

	public UserListHolder ()
	{
	}
	public UserListHolder (final WhatsTheWord.UserInformation[] initial)
	{
		value = initial;
	}
	public org.omg.CORBA.TypeCode _type ()
	{
		return UserListHelper.type ();
	}
	public void _read (final org.omg.CORBA.portable.InputStream in)
	{
		value = UserListHelper.read (in);
	}
	public void _write (final org.omg.CORBA.portable.OutputStream out)
	{
		UserListHelper.write (out,value);
	}
}
