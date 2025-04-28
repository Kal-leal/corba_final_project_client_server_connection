package WhatsTheWord;

/**
 * Generated from IDL alias "PlayerList".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at Apr 24, 2025 9:01:22 AM
 */

public abstract class PlayerListHelper
{
	private volatile static org.omg.CORBA.TypeCode _type;

	public static void insert (org.omg.CORBA.Any any, WhatsTheWord.PlayerEntry[] s)
	{
		any.type (type ());
		write (any.create_output_stream (), s);
	}

	public static WhatsTheWord.PlayerEntry[] extract (final org.omg.CORBA.Any any)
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
			synchronized(PlayerListHelper.class)
			{
				if (_type == null)
				{
					_type = org.omg.CORBA.ORB.init().create_alias_tc(WhatsTheWord.PlayerListHelper.id(), "PlayerList",org.omg.CORBA.ORB.init().create_sequence_tc(0, org.omg.CORBA.ORB.init().create_struct_tc(WhatsTheWord.PlayerEntryHelper.id(),"PlayerEntry",new org.omg.CORBA.StructMember[]{new org.omg.CORBA.StructMember("username", org.omg.CORBA.ORB.init().create_string_tc(0), null),new org.omg.CORBA.StructMember("games_played", org.omg.CORBA.ORB.init().get_primitive_tc(org.omg.CORBA.TCKind.from_int(3)), null),new org.omg.CORBA.StructMember("wins", org.omg.CORBA.ORB.init().get_primitive_tc(org.omg.CORBA.TCKind.from_int(3)), null),new org.omg.CORBA.StructMember("losses", org.omg.CORBA.ORB.init().get_primitive_tc(org.omg.CORBA.TCKind.from_int(3)), null),new org.omg.CORBA.StructMember("last_played", org.omg.CORBA.ORB.init().create_string_tc(0), null)})));
				}
			}
		}
		return _type;
	}

	public static String id()
	{
		return "IDL:WhatsTheWord/PlayerList:1.0";
	}
	public static WhatsTheWord.PlayerEntry[] read (final org.omg.CORBA.portable.InputStream _in)
	{
		WhatsTheWord.PlayerEntry[] _result;
		int _l_result1 = _in.read_long();
		try
		{
			 int x = _in.available();
			 if ( x > 0 && _l_result1 > x )
				{
					throw new org.omg.CORBA.MARSHAL("Sequence length too large. Only " + x + " available and trying to assign " + _l_result1);
				}
		}
		catch (java.io.IOException e)
		{
		}
		_result = new WhatsTheWord.PlayerEntry[_l_result1];
		for (int i=0;i<_result.length;i++)
		{
			_result[i]=WhatsTheWord.PlayerEntryHelper.read(_in);
		}

		return _result;
	}

	public static void write (final org.omg.CORBA.portable.OutputStream _out, WhatsTheWord.PlayerEntry[] _s)
	{
		
		_out.write_long(_s.length);
		for (int i=0; i<_s.length;i++)
		{
			WhatsTheWord.PlayerEntryHelper.write(_out,_s[i]);
		}

	}
}
