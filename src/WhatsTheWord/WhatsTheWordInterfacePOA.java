package WhatsTheWord;


/**
 * Generated from IDL interface "WhatsTheWordInterface".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 05 14, 25 12:08:57 AM
 */

public abstract class WhatsTheWordInterfacePOA
	extends org.omg.PortableServer.Servant
	implements org.omg.CORBA.portable.InvokeHandler, WhatsTheWord.WhatsTheWordInterfaceOperations
{
	static private final java.util.HashMap<String,Integer> m_opsHash = new java.util.HashMap<String,Integer>();
	static
	{
		m_opsHash.put ( "submitGuess", Integer.valueOf(0));
		m_opsHash.put ( "joinLobby", Integer.valueOf(1));
		m_opsHash.put ( "checkLobbyStatus", Integer.valueOf(2));
		m_opsHash.put ( "fetchGameData", Integer.valueOf(3));
		m_opsHash.put ( "logout", Integer.valueOf(4));
		m_opsHash.put ( "register", Integer.valueOf(5));
		m_opsHash.put ( "login", Integer.valueOf(6));
		m_opsHash.put ( "leaveLobby", Integer.valueOf(7));
		m_opsHash.put ( "getTopPlayers", Integer.valueOf(8));
	}
	private String[] ids = {"IDL:WhatsTheWord/WhatsTheWordInterface:1.0"};
	public WhatsTheWord.WhatsTheWordInterface _this()
	{
		org.omg.CORBA.Object __o = _this_object() ;
		WhatsTheWord.WhatsTheWordInterface __r = WhatsTheWord.WhatsTheWordInterfaceHelper.narrow(__o);
		return __r;
	}
	public WhatsTheWord.WhatsTheWordInterface _this(org.omg.CORBA.ORB orb)
	{
		org.omg.CORBA.Object __o = _this_object(orb) ;
		WhatsTheWord.WhatsTheWordInterface __r = WhatsTheWord.WhatsTheWordInterfaceHelper.narrow(__o);
		return __r;
	}
	public org.omg.CORBA.portable.OutputStream _invoke(String method, org.omg.CORBA.portable.InputStream _input, org.omg.CORBA.portable.ResponseHandler handler)
		throws org.omg.CORBA.SystemException
	{
		org.omg.CORBA.portable.OutputStream _out = null;
		// do something
		// quick lookup of operation
		java.lang.Integer opsIndex = (java.lang.Integer)m_opsHash.get ( method );
		if ( null == opsIndex )
			throw new org.omg.CORBA.BAD_OPERATION(method + " not found");
		switch ( opsIndex.intValue() )
		{
			case 0: // submitGuess
			{
				java.lang.String _arg0=_input.read_string();
				java.lang.String _arg1=_input.read_string();
				_out = handler.createReply();
				submitGuess(_arg0,_arg1);
				break;
			}
			case 1: // joinLobby
			{
				java.lang.String _arg0=_input.read_string();
				_out = handler.createReply();
				_out.write_boolean(joinLobby(_arg0));
				break;
			}
			case 2: // checkLobbyStatus
			{
				java.lang.String _arg0=_input.read_string();
				_out = handler.createReply();
				WhatsTheWord.LobbyDataHelper.write(_out,checkLobbyStatus(_arg0));
				break;
			}
			case 3: // fetchGameData
			{
				java.lang.String _arg0=_input.read_string();
				_out = handler.createReply();
				WhatsTheWord.GameDataHelper.write(_out,fetchGameData(_arg0));
				break;
			}
			case 4: // logout
			{
				java.lang.String _arg0=_input.read_string();
				_out = handler.createReply();
				logout(_arg0);
				break;
			}
			case 5: // register
			{
				java.lang.String _arg0=_input.read_string();
				java.lang.String _arg1=_input.read_string();
				_out = handler.createReply();
				java.lang.String tmpResult21 = register(_arg0,_arg1);
_out.write_string( tmpResult21 );
				break;
			}
			case 6: // login
			{
			try
			{
				java.lang.String _arg0=_input.read_string();
				java.lang.String _arg1=_input.read_string();
				_out = handler.createReply();
				login(_arg0,_arg1);
			}
			catch(WhatsTheWord.InvalidCredentials _ex0)
			{
				_out = handler.createExceptionReply();
				WhatsTheWord.InvalidCredentialsHelper.write(_out, _ex0);
			}
			catch(WhatsTheWord.UserActive _ex1)
			{
				_out = handler.createExceptionReply();
				WhatsTheWord.UserActiveHelper.write(_out, _ex1);
			}
				break;
			}
			case 7: // leaveLobby
			{
				java.lang.String _arg0=_input.read_string();
				_out = handler.createReply();
				leaveLobby(_arg0);
				break;
			}
			case 8: // getTopPlayers
			{
				_out = handler.createReply();
				WhatsTheWord.PlayerListHelper.write(_out,getTopPlayers());
				break;
			}
		}
		return _out;
	}

	public String[] _all_interfaces(org.omg.PortableServer.POA poa, byte[] obj_id)
	{
		return ids;
	}
}
