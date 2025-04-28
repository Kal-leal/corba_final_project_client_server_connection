package WhatsTheWord;


/**
 * Generated from IDL struct "PlayerEntry".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at Apr 24, 2025 9:01:22 AM
 */

public abstract class PlayerEntryHelper
{
	private volatile static org.omg.CORBA.TypeCode _type;
	public static org.omg.CORBA.TypeCode type ()
	{
		if (_type == null)
		{
			synchronized(PlayerEntryHelper.class)
			{
				if (_type == null)
				{
					_type = org.omg.CORBA.ORB.init().create_struct_tc(WhatsTheWord.PlayerEntryHelper.id(),"PlayerEntry",new org.omg.CORBA.StructMember[]{new org.omg.CORBA.StructMember("username", org.omg.CORBA.ORB.init().create_string_tc(0), null),new org.omg.CORBA.StructMember("games_played", org.omg.CORBA.ORB.init().get_primitive_tc(org.omg.CORBA.TCKind.from_int(3)), null),new org.omg.CORBA.StructMember("wins", org.omg.CORBA.ORB.init().get_primitive_tc(org.omg.CORBA.TCKind.from_int(3)), null),new org.omg.CORBA.StructMember("losses", org.omg.CORBA.ORB.init().get_primitive_tc(org.omg.CORBA.TCKind.from_int(3)), null),new org.omg.CORBA.StructMember("last_played", org.omg.CORBA.ORB.init().create_string_tc(0), null)});
				}
			}
		}
		return _type;
	}

	public static void insert (final org.omg.CORBA.Any any, final WhatsTheWord.PlayerEntry s)
	{
		any.type(type());
		write( any.create_output_stream(),s);
	}

	public static WhatsTheWord.PlayerEntry extract (final org.omg.CORBA.Any any)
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
		return "IDL:WhatsTheWord/PlayerEntry:1.0";
	}
	public static WhatsTheWord.PlayerEntry read (final org.omg.CORBA.portable.InputStream in)
	{
		WhatsTheWord.PlayerEntry result = new WhatsTheWord.PlayerEntry();
		result.username=in.read_string();
		result.games_played=in.read_long();
		result.wins=in.read_long();
		result.losses=in.read_long();
		result.last_played=in.read_string();
		return result;
	}
	public static void write (final org.omg.CORBA.portable.OutputStream out, final WhatsTheWord.PlayerEntry s)
	{
		java.lang.String tmpResult0 = s.username;
out.write_string( tmpResult0 );
		out.write_long(s.games_played);
		out.write_long(s.wins);
		out.write_long(s.losses);
		java.lang.String tmpResult1 = s.last_played;
out.write_string( tmpResult1 );
	}
}
