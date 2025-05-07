package WhatsTheWord;


/**
 * Generated from IDL interface "WhatsTheWordInterface".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at May 7, 2025, 11:49:51 PM
 */

public interface WhatsTheWordInterfaceOperations
{
	/* constants */
	/* operations  */
	java.lang.String register(java.lang.String username, java.lang.String password);
	void login(java.lang.String username, java.lang.String password) throws WhatsTheWord.InvalidCredentials,WhatsTheWord.UserActive;
	void logout(java.lang.String username);
	WhatsTheWord.PlayerEntry[] getTopPlayers();
	boolean joinLobby(java.lang.String username);
	WhatsTheWord.LobbyData checkLobbyStatus(java.lang.String username);
	void leaveLobby(java.lang.String username);
}
