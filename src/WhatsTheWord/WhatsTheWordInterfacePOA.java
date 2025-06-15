package WhatsTheWord;


/**
 * Generated from IDL interface "WhatsTheWordInterface".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 06 15, 25 9:42:59 PM
 */

public abstract class WhatsTheWordInterfacePOA
	extends org.omg.PortableServer.Servant
	implements org.omg.CORBA.portable.InvokeHandler, WhatsTheWord.WhatsTheWordInterfaceOperations
{
	static private final java.util.HashMap<String,Integer> m_opsHash = new java.util.HashMap<String,Integer>();
	static
	{
		m_opsHash.put ( "updateGameSettings", Integer.valueOf(0));
		m_opsHash.put ( "submitGuess", Integer.valueOf(1));
		m_opsHash.put ( "joinLobby", Integer.valueOf(2));
		m_opsHash.put ( "fetchAllUsers", Integer.valueOf(3));
		m_opsHash.put ( "getGameDurations", Integer.valueOf(4));
		m_opsHash.put ( "deleteUser", Integer.valueOf(5));
		m_opsHash.put ( "checkLobbyStatus", Integer.valueOf(6));
		m_opsHash.put ( "createUser", Integer.valueOf(7));
		m_opsHash.put ( "getUserRole", Integer.valueOf(8));
		m_opsHash.put ( "updateUser", Integer.valueOf(9));
		m_opsHash.put ( "fetchGameData", Integer.valueOf(10));
		m_opsHash.put ( "logout", Integer.valueOf(11));
		m_opsHash.put ( "register", Integer.valueOf(12));
		m_opsHash.put ( "login", Integer.valueOf(13));
		m_opsHash.put ( "leaveLobby", Integer.valueOf(14));
		m_opsHash.put ( "removePlayer", Integer.valueOf(15));
		m_opsHash.put ( "getTopPlayers", Integer.valueOf(16));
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
			case 0: // updateGameSettings
			{
				int _arg0=_input.read_long();
				int _arg1=_input.read_long();
				int _arg2=_input.read_long();
				_out = handler.createReply();
				_out.write_boolean(updateGameSettings(_arg0,_arg1,_arg2));
				break;
			}
			case 1: // submitGuess
			{
				java.lang.String _arg0=_input.read_string();
				java.lang.String _arg1=_input.read_string();
				_out = handler.createReply();
				submitGuess(_arg0,_arg1);
				break;
			}
			case 2: // joinLobby
			{
				java.lang.String _arg0=_input.read_string();
				_out = handler.createReply();
				_out.write_boolean(joinLobby(_arg0));
				break;
			}
			case 3: // fetchAllUsers
			{
				_out = handler.createReply();
				WhatsTheWord.UserListHelper.write(_out,fetchAllUsers());
				break;
			}
			case 4: // getGameDurations
			{
				_out = handler.createReply();
				WhatsTheWord.IntArrayHelper.write(_out,getGameDurations());
				break;
			}
			case 5: // deleteUser
			{
				java.lang.String _arg0=_input.read_string();
				_out = handler.createReply();
				_out.write_boolean(deleteUser(_arg0));
				break;
			}
			case 6: // checkLobbyStatus
			{
				java.lang.String _arg0=_input.read_string();
				_out = handler.createReply();
				WhatsTheWord.LobbyDataHelper.write(_out,checkLobbyStatus(_arg0));
				break;
			}
			case 7: // createUser
			{
				java.lang.String _arg0=_input.read_string();
				java.lang.String _arg1=_input.read_string();
				java.lang.String _arg2=_input.read_string();
				_out = handler.createReply();
				_out.write_boolean(createUser(_arg0,_arg1,_arg2));
				break;
			}
			case 8: // getUserRole
			{
				java.lang.String _arg0=_input.read_string();
				_out = handler.createReply();
				java.lang.String tmpResult35 = getUserRole(_arg0);
_out.write_string( tmpResult35 );
				break;
			}
			case 9: // updateUser
			{
				java.lang.String _arg0=_input.read_string();
				java.lang.String _arg1=_input.read_string();
				java.lang.String _arg2=_input.read_string();
				java.lang.String _arg3=_input.read_string();
				_out = handler.createReply();
				_out.write_boolean(updateUser(_arg0,_arg1,_arg2,_arg3));
				break;
			}
			case 10: // fetchGameData
			{
				java.lang.String _arg0=_input.read_string();
				_out = handler.createReply();
				WhatsTheWord.GameDataHelper.write(_out,fetchGameData(_arg0));
				break;
			}
			case 11: // logout
			{
				java.lang.String _arg0=_input.read_string();
				_out = handler.createReply();
				logout(_arg0);
				break;
			}
			case 12: // register
			{
				java.lang.String _arg0=_input.read_string();
				java.lang.String _arg1=_input.read_string();
				_out = handler.createReply();
				java.lang.String tmpResult36 = register(_arg0,_arg1);
_out.write_string( tmpResult36 );
				break;
			}
			case 13: // login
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
			case 14: // leaveLobby
			{
				java.lang.String _arg0=_input.read_string();
				_out = handler.createReply();
				leaveLobby(_arg0);
				break;
			}
			case 15: // removePlayer
			{
				java.lang.String _arg0=_input.read_string();
				_out = handler.createReply();
				removePlayer(_arg0);
				break;
			}
			case 16: // getTopPlayers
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
