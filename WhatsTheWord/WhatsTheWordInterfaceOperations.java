package WhatsTheWord;


/**
 * Generated from IDL interface "WhatsTheWordInterface".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at Apr 24, 2025 9:01:22 AM
 */

public interface WhatsTheWordInterfaceOperations
{
	/* constants */
	/* operations  */
	void login(java.lang.String username, java.lang.String password) throws WhatsTheWord.InvalidCredentials,WhatsTheWord.UserActive;
	void logout(java.lang.String username);
	WhatsTheWord.PlayerEntry[] getTopPlayers();
	boolean joinLobby(java.lang.String username);
	WhatsTheWord.LobbyData checkLobbyStatus(java.lang.String username);
	void leaveLobby(java.lang.String username);
}
