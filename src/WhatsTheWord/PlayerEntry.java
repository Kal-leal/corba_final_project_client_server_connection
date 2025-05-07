package WhatsTheWord;

/**
 * Generated from IDL struct "PlayerEntry".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at May 7, 2025, 11:49:51 PM
 */

public final class PlayerEntry
	implements org.omg.CORBA.portable.IDLEntity
{
	/** Serial version UID. */
	private static final long serialVersionUID = 1L;
	public PlayerEntry(){}
	public java.lang.String username = "";
	public int games_played;
	public int wins;
	public int losses;
	public java.lang.String last_played = "";
	public PlayerEntry(java.lang.String username, int games_played, int wins, int losses, java.lang.String last_played)
	{
		this.username = username;
		this.games_played = games_played;
		this.wins = wins;
		this.losses = losses;
		this.last_played = last_played;
	}
}
