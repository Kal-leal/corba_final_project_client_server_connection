package WhatsTheWord;


/**
 * Generated from IDL interface "WhatsTheWordInterface".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 06 15, 25 9:42:59 PM
 */

public interface WhatsTheWordInterfaceOperations
{
	/* constants */
	/* operations  */
	void login(java.lang.String username, java.lang.String password) throws WhatsTheWord.InvalidCredentials,WhatsTheWord.UserActive;
	void logout(java.lang.String username);
	java.lang.String register(java.lang.String username, java.lang.String password);
	java.lang.String getUserRole(java.lang.String username);
	boolean createUser(java.lang.String username, java.lang.String password, java.lang.String role);
	boolean updateUser(java.lang.String oldUsername, java.lang.String username, java.lang.String password, java.lang.String role);
	boolean deleteUser(java.lang.String username);
	WhatsTheWord.UserInformation[] fetchAllUsers();
	boolean updateGameSettings(int lobbyWaitDuration, int roundDuration, int guessLimit);
	int[] getGameDurations();
	WhatsTheWord.PlayerEntry[] getTopPlayers();
	boolean joinLobby(java.lang.String username);
	WhatsTheWord.LobbyData checkLobbyStatus(java.lang.String username);
	void leaveLobby(java.lang.String username);
	WhatsTheWord.GameData fetchGameData(java.lang.String username);
	void submitGuess(java.lang.String username, java.lang.String letter);
	void removePlayer(java.lang.String username);
}
