package WhatsTheWord;


/**
 * Generated from IDL struct "LobbyData".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at Apr 24, 2025 9:01:22 AM
 */

public abstract class LobbyDataHelper
{
	private volatile static org.omg.CORBA.TypeCode _type;
	public static org.omg.CORBA.TypeCode type ()
	{
		if (_type == null)
		{
			synchronized(LobbyDataHelper.class)
			{
				if (_type == null)
				{
					_type = org.omg.CORBA.ORB.init().create_struct_tc(WhatsTheWord.LobbyDataHelper.id(),"LobbyData",new org.omg.CORBA.StructMember[]{new org.omg.CORBA.StructMember("matchReady", org.omg.CORBA.ORB.init().get_primitive_tc(org.omg.CORBA.TCKind.from_int(8)), null),new org.omg.CORBA.StructMember("timeLeft", org.omg.CORBA.ORB.init().get_primitive_tc(org.omg.CORBA.TCKind.from_int(3)), null),new org.omg.CORBA.StructMember("playersInLobby", org.omg.CORBA.ORB.init().create_sequence_tc(0, org.omg.CORBA.ORB.init().create_string_tc(0)), null)});
				}
			}
		}
		return _type;
	}

	public static void insert (final org.omg.CORBA.Any any, final WhatsTheWord.LobbyData s)
	{
		any.type(type());
		write( any.create_output_stream(),s);
	}

	public static WhatsTheWord.LobbyData extract (final org.omg.CORBA.Any any)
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
		return "IDL:WhatsTheWord/LobbyData:1.0";
	}
	public static WhatsTheWord.LobbyData read (final org.omg.CORBA.portable.InputStream in)
	{
		WhatsTheWord.LobbyData result = new WhatsTheWord.LobbyData();
		result.matchReady=in.read_boolean();
		result.timeLeft=in.read_long();
		int _lresult_playersInLobby0 = in.read_long();
		try
		{
			 int x = in.available();
			 if ( x > 0 && _lresult_playersInLobby0 > x )
				{
					throw new org.omg.CORBA.MARSHAL("Sequence length too large. Only " + x + " available and trying to assign " + _lresult_playersInLobby0);
				}
		}
		catch (java.io.IOException e)
		{
		}
		result.playersInLobby = new java.lang.String[_lresult_playersInLobby0];
		for (int i=0;i<result.playersInLobby.length;i++)
		{
			result.playersInLobby[i]=in.read_string();
		}

		return result;
	}
	public static void write (final org.omg.CORBA.portable.OutputStream out, final WhatsTheWord.LobbyData s)
	{
		out.write_boolean(s.matchReady);
		out.write_long(s.timeLeft);
		
		out.write_long(s.playersInLobby.length);
		for (int i=0; i<s.playersInLobby.length;i++)
		{
			java.lang.String tmpResult2 = s.playersInLobby[i];
out.write_string( tmpResult2 );
		}

	}
}
