package WhatsTheWord;

/**
 * Generated from IDL struct "LobbyData".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at Apr 24, 2025 9:01:22 AM
 */

public final class LobbyData
	implements org.omg.CORBA.portable.IDLEntity
{
	/** Serial version UID. */
	private static final long serialVersionUID = 1L;
	public LobbyData(){}
	public boolean matchReady;
	public int timeLeft;
	public java.lang.String[] playersInLobby;
	public LobbyData(boolean matchReady, int timeLeft, java.lang.String[] playersInLobby)
	{
		this.matchReady = matchReady;
		this.timeLeft = timeLeft;
		this.playersInLobby = playersInLobby;
	}
}
