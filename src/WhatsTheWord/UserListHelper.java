package WhatsTheWord;

/**
 * Generated from IDL alias "UserList".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 05 21, 25 11:19:53 AM
 */

public abstract class UserListHelper
{
	private volatile static org.omg.CORBA.TypeCode _type;

	public static void insert (org.omg.CORBA.Any any, WhatsTheWord.UserInformation[] s)
	{
		any.type (type ());
		write (any.create_output_stream (), s);
	}

	public static WhatsTheWord.UserInformation[] extract (final org.omg.CORBA.Any any)
	{
		if ( any.type().kind() == org.omg.CORBA.TCKind.tk_null)
		{
			throw new org.omg.CORBA.BAD_OPERATION ("Can't extract from Any with null type.");
		}
		return read (any.create_input_stream ());
	}

	public static org.omg.CORBA.TypeCode type ()
	{
		if (_type == null)
		{
			synchronized(UserListHelper.class)
			{
				if (_type == null)
				{
					_type = org.omg.CORBA.ORB.init().create_alias_tc(WhatsTheWord.UserListHelper.id(), "UserList",org.omg.CORBA.ORB.init().create_sequence_tc(0, org.omg.CORBA.ORB.init().create_struct_tc(WhatsTheWord.UserInformationHelper.id(),"UserInformation",new org.omg.CORBA.StructMember[]{new org.omg.CORBA.StructMember("username", org.omg.CORBA.ORB.init().create_string_tc(0), null),new org.omg.CORBA.StructMember("password", org.omg.CORBA.ORB.init().create_string_tc(0), null),new org.omg.CORBA.StructMember("role", org.omg.CORBA.ORB.init().create_string_tc(0), null),new org.omg.CORBA.StructMember("status", org.omg.CORBA.ORB.init().create_string_tc(0), null)})));
				}
			}
		}
		return _type;
	}

	public static String id()
	{
		return "IDL:WhatsTheWord/UserList:1.0";
	}
	public static WhatsTheWord.UserInformation[] read (final org.omg.CORBA.portable.InputStream _in)
	{
		WhatsTheWord.UserInformation[] _result;
		int _l_result2 = _in.read_long();
		try
		{
			 int x = _in.available();
			 if ( x > 0 && _l_result2 > x )
				{
					throw new org.omg.CORBA.MARSHAL("Sequence length too large. Only " + x + " available and trying to assign " + _l_result2);
				}
		}
		catch (java.io.IOException e)
		{
		}
		_result = new WhatsTheWord.UserInformation[_l_result2];
		for (int i=0;i<_result.length;i++)
		{
			_result[i]=WhatsTheWord.UserInformationHelper.read(_in);
		}

		return _result;
	}

	public static void write (final org.omg.CORBA.portable.OutputStream _out, WhatsTheWord.UserInformation[] _s)
	{
		
		_out.write_long(_s.length);
		for (int i=0; i<_s.length;i++)
		{
			WhatsTheWord.UserInformationHelper.write(_out,_s[i]);
		}

	}
}
