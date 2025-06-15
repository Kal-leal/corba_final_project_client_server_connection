package WhatsTheWord;

import org.omg.PortableServer.POA;

/**
 * Generated from IDL interface "WhatsTheWordInterface".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 06 15, 25 9:42:59 PM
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
	public boolean updateGameSettings(int lobbyWaitDuration, int roundDuration, int guessLimit)
	{
		return _delegate.updateGameSettings(lobbyWaitDuration,roundDuration,guessLimit);
	}

	public void submitGuess(java.lang.String username, java.lang.String letter)
	{
_delegate.submitGuess(username,letter);
	}

	public boolean joinLobby(java.lang.String username)
	{
		return _delegate.joinLobby(username);
	}

	public WhatsTheWord.UserInformation[] fetchAllUsers()
	{
		return _delegate.fetchAllUsers();
	}

	public int[] getGameDurations()
	{
		return _delegate.getGameDurations();
	}

	public boolean deleteUser(java.lang.String username)
	{
		return _delegate.deleteUser(username);
	}

	public WhatsTheWord.LobbyData checkLobbyStatus(java.lang.String username)
	{
		return _delegate.checkLobbyStatus(username);
	}

	public boolean createUser(java.lang.String username, java.lang.String password, java.lang.String role)
	{
		return _delegate.createUser(username,password,role);
	}

	public java.lang.String getUserRole(java.lang.String username)
	{
		return _delegate.getUserRole(username);
	}

	public boolean updateUser(java.lang.String oldUsername, java.lang.String username, java.lang.String password, java.lang.String role)
	{
		return _delegate.updateUser(oldUsername,username,password,role);
	}

	public WhatsTheWord.GameData fetchGameData(java.lang.String username)
	{
		return _delegate.fetchGameData(username);
	}

	public void logout(java.lang.String username)
	{
_delegate.logout(username);
	}

	public java.lang.String register(java.lang.String username, java.lang.String password)
	{
		return _delegate.register(username,password);
	}

	public void login(java.lang.String username, java.lang.String password) throws WhatsTheWord.InvalidCredentials,WhatsTheWord.UserActive
	{
_delegate.login(username,password);
	}

	public void leaveLobby(java.lang.String username)
	{
_delegate.leaveLobby(username);
	}

	public void removePlayer(java.lang.String username)
	{
_delegate.removePlayer(username);
	}

	public WhatsTheWord.PlayerEntry[] getTopPlayers()
	{
		return _delegate.getTopPlayers();
	}

}
