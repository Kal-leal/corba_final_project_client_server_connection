package WhatsTheWord;

/**
 * Generated from IDL struct "PlayerEntry".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at Apr 24, 2025 9:01:22 AM
 */

public final class PlayerEntryHolder
	implements org.omg.CORBA.portable.Streamable
{
	public WhatsTheWord.PlayerEntry value;

	public PlayerEntryHolder ()
	{
	}
	public PlayerEntryHolder(final WhatsTheWord.PlayerEntry initial)
	{
		value = initial;
	}
	public org.omg.CORBA.TypeCode _type ()
	{
		return WhatsTheWord.PlayerEntryHelper.type ();
	}
	public void _read(final org.omg.CORBA.portable.InputStream _in)
	{
		value = WhatsTheWord.PlayerEntryHelper.read(_in);
	}
	public void _write(final org.omg.CORBA.portable.OutputStream _out)
	{
		WhatsTheWord.PlayerEntryHelper.write(_out, value);
	}
}
