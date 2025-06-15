package WhatsTheWord;

/**
 * Generated from IDL alias "IntArray".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 06 15, 25 9:42:59 PM
 */

public final class IntArrayHolder
	implements org.omg.CORBA.portable.Streamable
{
	public int[] value;

	public IntArrayHolder ()
	{
	}
	public IntArrayHolder (final int[] initial)
	{
		value = initial;
	}
	public org.omg.CORBA.TypeCode _type ()
	{
		return IntArrayHelper.type ();
	}
	public void _read (final org.omg.CORBA.portable.InputStream in)
	{
		value = IntArrayHelper.read (in);
	}
	public void _write (final org.omg.CORBA.portable.OutputStream out)
	{
		IntArrayHelper.write (out,value);
	}
}
