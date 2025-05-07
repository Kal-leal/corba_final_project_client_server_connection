package WhatsTheWord;

import org.omg.PortableServer.POA;

/**
 * Generated from IDL interface "WhatsTheWordInterface".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at May 7, 2025, 11:49:51 PM
 */

public class WhatsTheWordInterfacePOATie
	extends WhatsTheWordInterfacePOA
{
	private WhatsTheWordInterfaceOperations _delegate;

	private POA _poa;
	public WhatsTheWordInterfacePOATie(WhatsTheWordInterfaceOperations delegate)
	{
		_delegate = delegate;
	}
	public WhatsTheWordInterfacePOATie(WhatsTheWordInterfaceOperations delegate, POA poa)
	{
		_delegate = delegate;
		_poa = poa;
	}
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
	public WhatsTheWordInterfaceOperations _delegate()
	{
		return _delegate;
	}
	public void _delegate(WhatsTheWordInterfaceOperations delegate)
	{
		_delegate = delegate;
	}
	public POA _default_POA()
	{
		if (_poa != null)
		{
			return _poa;
		}
		return super._default_POA();
	}
	public void leaveLobby(java.lang.String username)
	{
_delegate.leaveLobby(username);
	}

	public java.lang.String register(java.lang.String username, java.lang.String password)
	{
		return _delegate.register(username,password);
	}

	public WhatsTheWord.PlayerEntry[] getTopPlayers()
	{
		return _delegate.getTopPlayers();
	}

	public WhatsTheWord.LobbyData checkLobbyStatus(java.lang.String username)
	{
		return _delegate.checkLobbyStatus(username);
	}

	public void login(java.lang.String username, java.lang.String password) throws WhatsTheWord.InvalidCredentials,WhatsTheWord.UserActive
	{
_delegate.login(username,password);
	}

	public boolean joinLobby(java.lang.String username)
	{
		return _delegate.joinLobby(username);
	}

	public void logout(java.lang.String username)
	{
_delegate.logout(username);
	}

}
