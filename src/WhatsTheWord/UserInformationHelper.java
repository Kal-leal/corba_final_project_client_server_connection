package WhatsTheWord;


/**
 * Generated from IDL struct "UserInformation".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 05 21, 25 11:19:53 AM
 */

public abstract class UserInformationHelper
{
	private volatile static org.omg.CORBA.TypeCode _type;
	public static org.omg.CORBA.TypeCode type ()
	{
		if (_type == null)
		{
			synchronized(UserInformationHelper.class)
			{
				if (_type == null)
				{
					_type = org.omg.CORBA.ORB.init().create_struct_tc(WhatsTheWord.UserInformationHelper.id(),"UserInformation",new org.omg.CORBA.StructMember[]{new org.omg.CORBA.StructMember("username", org.omg.CORBA.ORB.init().create_string_tc(0), null),new org.omg.CORBA.StructMember("password", org.omg.CORBA.ORB.init().create_string_tc(0), null),new org.omg.CORBA.StructMember("role", org.omg.CORBA.ORB.init().create_string_tc(0), null),new org.omg.CORBA.StructMember("status", org.omg.CORBA.ORB.init().create_string_tc(0), null)});
				}
			}
		}
		return _type;
	}

	public static void insert (final org.omg.CORBA.Any any, final WhatsTheWord.UserInformation s)
	{
		any.type(type());
		write( any.create_output_stream(),s);
	}

	public static WhatsTheWord.UserInformation extract (final org.omg.CORBA.Any any)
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
		return "IDL:WhatsTheWord/UserInformation:1.0";
	}
	public static WhatsTheWord.UserInformation read (final org.omg.CORBA.portable.InputStream in)
	{
		WhatsTheWord.UserInformation result = new WhatsTheWord.UserInformation();
		result.username=in.read_string();
		result.password=in.read_string();
		result.role=in.read_string();
		result.status=in.read_string();
		return result;
	}
	public static void write (final org.omg.CORBA.portable.OutputStream out, final WhatsTheWord.UserInformation s)
	{
		java.lang.String tmpResult2 = s.username;
out.write_string( tmpResult2 );
		java.lang.String tmpResult3 = s.password;
out.write_string( tmpResult3 );
		java.lang.String tmpResult4 = s.role;
out.write_string( tmpResult4 );
		java.lang.String tmpResult5 = s.status;
out.write_string( tmpResult5 );
	}
}
