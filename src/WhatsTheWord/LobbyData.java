package WhatsTheWord;

/**
 * Generated from IDL struct "LobbyData".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 05 21, 25 11:19:53 AM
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
