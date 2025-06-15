package WhatsTheWord;

/**
 * Generated from IDL struct "LobbyData".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 06 15, 25 9:42:59 PM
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
