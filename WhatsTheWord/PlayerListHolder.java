package WhatsTheWord;

/**
 * Generated from IDL alias "PlayerList".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at Apr 24, 2025 9:01:22 AM
 */

public final class PlayerListHolder
	implements org.omg.CORBA.portable.Streamable
{
	public WhatsTheWord.PlayerEntry[] value;

	public PlayerListHolder ()
	{
	}
	public PlayerListHolder (final WhatsTheWord.PlayerEntry[] initial)
	{
		value = initial;
	}
	public org.omg.CORBA.TypeCode _type ()
	{
		return PlayerListHelper.type ();
	}
	public void _read (final org.omg.CORBA.portable.InputStream in)
	{
		value = PlayerListHelper.read (in);
	}
	public void _write (final org.omg.CORBA.portable.OutputStream out)
	{
		PlayerListHelper.write (out,value);
	}
}
