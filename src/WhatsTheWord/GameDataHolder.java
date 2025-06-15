package WhatsTheWord;

/**
 * Generated from IDL struct "GameData".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 06 15, 25 9:42:59 PM
 */

public final class GameDataHolder
	implements org.omg.CORBA.portable.Streamable
{
	public WhatsTheWord.GameData value;

	public GameDataHolder ()
	{
	}
	public GameDataHolder(final WhatsTheWord.GameData initial)
	{
		value = initial;
	}
	public org.omg.CORBA.TypeCode _type ()
	{
		return WhatsTheWord.GameDataHelper.type ();
	}
	public void _read(final org.omg.CORBA.portable.InputStream _in)
	{
		value = WhatsTheWord.GameDataHelper.read(_in);
	}
	public void _write(final org.omg.CORBA.portable.OutputStream _out)
	{
		WhatsTheWord.GameDataHelper.write(_out, value);
	}
}
