package WhatsTheWord;


/**
 * Generated from IDL struct "GameData".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 05 21, 25 11:19:53 AM
 */

public abstract class GameDataHelper
{
	private volatile static org.omg.CORBA.TypeCode _type;
	public static org.omg.CORBA.TypeCode type ()
	{
		if (_type == null)
		{
			synchronized(GameDataHelper.class)
			{
				if (_type == null)
				{
					_type = org.omg.CORBA.ORB.init().create_struct_tc(WhatsTheWord.GameDataHelper.id(),"GameData",new org.omg.CORBA.StructMember[]{new org.omg.CORBA.StructMember("currentWord", org.omg.CORBA.ORB.init().create_string_tc(0), null),new org.omg.CORBA.StructMember("guessedLetters", org.omg.CORBA.ORB.init().create_string_tc(0), null),new org.omg.CORBA.StructMember("remainingTime", org.omg.CORBA.ORB.init().get_primitive_tc(org.omg.CORBA.TCKind.from_int(3)), null),new org.omg.CORBA.StructMember("currentPhase", org.omg.CORBA.ORB.init().create_string_tc(0), null),new org.omg.CORBA.StructMember("winnerUsername", org.omg.CORBA.ORB.init().create_string_tc(0), null),new org.omg.CORBA.StructMember("finalWinnerUsername", org.omg.CORBA.ORB.init().create_string_tc(0), null)});
				}
			}
		}
		return _type;
	}

	public static void insert (final org.omg.CORBA.Any any, final WhatsTheWord.GameData s)
	{
		any.type(type());
		write( any.create_output_stream(),s);
	}

	public static WhatsTheWord.GameData extract (final org.omg.CORBA.Any any)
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
		return "IDL:WhatsTheWord/GameData:1.0";
	}
	public static WhatsTheWord.GameData read (final org.omg.CORBA.portable.InputStream in)
	{
		WhatsTheWord.GameData result = new WhatsTheWord.GameData();
		result.currentWord=in.read_string();
		result.guessedLetters=in.read_string();
		result.remainingTime=in.read_long();
		result.currentPhase=in.read_string();
		result.winnerUsername=in.read_string();
		result.finalWinnerUsername=in.read_string();
		return result;
	}
	public static void write (final org.omg.CORBA.portable.OutputStream out, final WhatsTheWord.GameData s)
	{
		java.lang.String tmpResult7 = s.currentWord;
out.write_string( tmpResult7 );
		java.lang.String tmpResult8 = s.guessedLetters;
out.write_string( tmpResult8 );
		out.write_long(s.remainingTime);
		java.lang.String tmpResult9 = s.currentPhase;
out.write_string( tmpResult9 );
		java.lang.String tmpResult10 = s.winnerUsername;
out.write_string( tmpResult10 );
		java.lang.String tmpResult11 = s.finalWinnerUsername;
out.write_string( tmpResult11 );
	}
}
