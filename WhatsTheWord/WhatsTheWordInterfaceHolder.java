package WhatsTheWord;

/**
 * Generated from IDL interface "WhatsTheWordInterface".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at Apr 24, 2025 9:01:22 AM
 */

public final class WhatsTheWordInterfaceHolder	implements org.omg.CORBA.portable.Streamable{
	 public WhatsTheWordInterface value;
	public WhatsTheWordInterfaceHolder()
	{
	}
	public WhatsTheWordInterfaceHolder (final WhatsTheWordInterface initial)
	{
		value = initial;
	}
	public org.omg.CORBA.TypeCode _type()
	{
		return WhatsTheWordInterfaceHelper.type();
	}
	public void _read (final org.omg.CORBA.portable.InputStream in)
	{
		value = WhatsTheWordInterfaceHelper.read (in);
	}
	public void _write (final org.omg.CORBA.portable.OutputStream _out)
	{
		WhatsTheWordInterfaceHelper.write (_out,value);
	}
}
