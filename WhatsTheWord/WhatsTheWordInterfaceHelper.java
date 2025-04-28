package WhatsTheWord;


/**
 * Generated from IDL interface "WhatsTheWordInterface".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at Apr 24, 2025 9:01:22 AM
 */

public abstract class WhatsTheWordInterfaceHelper
{
	private volatile static org.omg.CORBA.TypeCode _type;
	public static org.omg.CORBA.TypeCode type ()
	{
		if (_type == null)
		{
			synchronized(WhatsTheWordInterfaceHelper.class)
			{
				if (_type == null)
				{
					_type = org.omg.CORBA.ORB.init().create_interface_tc("IDL:WhatsTheWord/WhatsTheWordInterface:1.0", "WhatsTheWordInterface");
				}
			}
		}
		return _type;
	}

	public static void insert (final org.omg.CORBA.Any any, final WhatsTheWord.WhatsTheWordInterface s)
	{
			any.insert_Object(s);
	}
	public static WhatsTheWord.WhatsTheWordInterface extract(final org.omg.CORBA.Any any)
	{
		return narrow(any.extract_Object()) ;
	}
	public static String id()
	{
		return "IDL:WhatsTheWord/WhatsTheWordInterface:1.0";
	}
	public static WhatsTheWordInterface read(final org.omg.CORBA.portable.InputStream in)
	{
		return narrow(in.read_Object(WhatsTheWord._WhatsTheWordInterfaceStub.class));
	}
	public static void write(final org.omg.CORBA.portable.OutputStream _out, final WhatsTheWord.WhatsTheWordInterface s)
	{
		_out.write_Object(s);
	}
	public static WhatsTheWord.WhatsTheWordInterface narrow(final org.omg.CORBA.Object obj)
	{
		if (obj == null)
		{
			return null;
		}
		else if (obj instanceof WhatsTheWord.WhatsTheWordInterface)
		{
			return (WhatsTheWord.WhatsTheWordInterface)obj;
		}
		else if (obj._is_a("IDL:WhatsTheWord/WhatsTheWordInterface:1.0"))
		{
			WhatsTheWord._WhatsTheWordInterfaceStub stub;
			stub = new WhatsTheWord._WhatsTheWordInterfaceStub();
			stub._set_delegate(((org.omg.CORBA.portable.ObjectImpl)obj)._get_delegate());
			return stub;
		}
		else
		{
			throw new org.omg.CORBA.BAD_PARAM("Narrow failed");
		}
	}
	public static WhatsTheWord.WhatsTheWordInterface unchecked_narrow(final org.omg.CORBA.Object obj)
	{
		if (obj == null)
		{
			return null;
		}
		else if (obj instanceof WhatsTheWord.WhatsTheWordInterface)
		{
			return (WhatsTheWord.WhatsTheWordInterface)obj;
		}
		else
		{
			WhatsTheWord._WhatsTheWordInterfaceStub stub;
			stub = new WhatsTheWord._WhatsTheWordInterfaceStub();
			stub._set_delegate(((org.omg.CORBA.portable.ObjectImpl)obj)._get_delegate());
			return stub;
		}
	}
}
