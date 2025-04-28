package WhatsTheWord;

/**
 * Generated from IDL struct "LobbyData".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at Apr 24, 2025 9:01:22 AM
 */

public final class LobbyDataHolder
	implements org.omg.CORBA.portable.Streamable
{
	public WhatsTheWord.LobbyData value;

	public LobbyDataHolder ()
	{
	}
	public LobbyDataHolder(final WhatsTheWord.LobbyData initial)
	{
		value = initial;
	}
	public org.omg.CORBA.TypeCode _type ()
	{
		return WhatsTheWord.LobbyDataHelper.type ();
	}
	public void _read(final org.omg.CORBA.portable.InputStream _in)
	{
		value = WhatsTheWord.LobbyDataHelper.read(_in);
	}
	public void _write(final org.omg.CORBA.portable.OutputStream _out)
	{
		WhatsTheWord.LobbyDataHelper.write(_out, value);
	}
}
