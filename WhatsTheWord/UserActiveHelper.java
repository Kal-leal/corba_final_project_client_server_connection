package WhatsTheWord;


/**
 * Generated from IDL exception "UserActive".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at Apr 24, 2025 9:01:22 AM
 */

public abstract class UserActiveHelper
{
	private volatile static org.omg.CORBA.TypeCode _type;
	public static org.omg.CORBA.TypeCode type ()
	{
		if (_type == null)
		{
			synchronized(UserActiveHelper.class)
			{
				if (_type == null)
				{
					_type = org.omg.CORBA.ORB.init().create_exception_tc(WhatsTheWord.UserActiveHelper.id(),"UserActive",new org.omg.CORBA.StructMember[]{new org.omg.CORBA.StructMember("message", org.omg.CORBA.ORB.init().create_string_tc(0), null)});
				}
			}
		}
		return _type;
	}

	public static void insert (final org.omg.CORBA.Any any, final WhatsTheWord.UserActive s)
	{
		any.type(type());
		write( any.create_output_stream(),s);
	}

	public static WhatsTheWord.UserActive extract (final org.omg.CORBA.Any any)
	{
		org.omg.CORBA.portable.InputStream in = any.create_input_stream();
		try
		{
			return read (in);
		}
		finally
		{
			try
			{
				in.close();
			}
			catch (java.io.IOException e)
			{
			throw new RuntimeException("Unexpected exception " + e.toString() );
			}
		}
	}

	public static String id()
	{
		return "IDL:WhatsTheWord/UserActive:1.0";
	}
	public static WhatsTheWord.UserActive read (final org.omg.CORBA.portable.InputStream in)
	{
		String id = in.read_string();
		if (!id.equals(id())) throw new org.omg.CORBA.MARSHAL("wrong id: " + id);
		java.lang.String x0;
		x0=in.read_string();
		final WhatsTheWord.UserActive result = new WhatsTheWord.UserActive(id, x0);
		return result;
	}
	public static void write (final org.omg.CORBA.portable.OutputStream out, final WhatsTheWord.UserActive s)
	{
		out.write_string(id());
		java.lang.String tmpResult4 = s.message;
out.write_string( tmpResult4 );
	}
}
