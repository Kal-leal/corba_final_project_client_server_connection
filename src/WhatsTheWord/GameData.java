package WhatsTheWord;

/**
 * Generated from IDL struct "GameData".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 05 14, 25 12:08:57 AM
 */

public final class GameData
	implements org.omg.CORBA.portable.IDLEntity
{
	/** Serial version UID. */
	private static final long serialVersionUID = 1L;
	public GameData(){}
	public java.lang.String currentWord = "";
	public java.lang.String guessedLetters = "";
	public int remainingTime;
	public java.lang.String currentPhase = "";
	public java.lang.String winnerUsername = "";
	public java.lang.String finalWinnerUsername = "";
	public GameData(java.lang.String currentWord, java.lang.String guessedLetters, int remainingTime, java.lang.String currentPhase, java.lang.String winnerUsername, java.lang.String finalWinnerUsername)
	{
		this.currentWord = currentWord;
		this.guessedLetters = guessedLetters;
		this.remainingTime = remainingTime;
		this.currentPhase = currentPhase;
		this.winnerUsername = winnerUsername;
		this.finalWinnerUsername = finalWinnerUsername;
	}
}
