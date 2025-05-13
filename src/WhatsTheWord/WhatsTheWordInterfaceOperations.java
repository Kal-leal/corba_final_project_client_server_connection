package WhatsTheWord;


/**
 * Generated from IDL interface "WhatsTheWordInterface".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 05 14, 25 12:08:57 AM
 */

public interface WhatsTheWordInterfaceOperations
{
	/* constants */
	/* operations  */
	void login(java.lang.String username, java.lang.String password) throws WhatsTheWord.InvalidCredentials,WhatsTheWord.UserActive;
	void logout(java.lang.String username);
	java.lang.String register(java.lang.String username, java.lang.String password);
	WhatsTheWord.PlayerEntry[] getTopPlayers();
	boolean joinLobby(java.lang.String username);
	WhatsTheWord.LobbyData checkLobbyStatus(java.lang.String username);
	void leaveLobby(java.lang.String username);
	WhatsTheWord.GameData fetchGameData(java.lang.String username);
	void submitGuess(java.lang.String username, java.lang.String letter);
}
