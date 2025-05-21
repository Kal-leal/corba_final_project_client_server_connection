package WhatsTheWord;

/**
 * Generated from IDL struct "UserInformation".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 05 21, 25 11:19:53 AM
 */

public final class UserInformation
	implements org.omg.CORBA.portable.IDLEntity
{
	/** Serial version UID. */
	private static final long serialVersionUID = 1L;
	public UserInformation(){}
	public java.lang.String username = "";
	public java.lang.String password = "";
	public java.lang.String role = "";
	public java.lang.String status = "";
	public UserInformation(java.lang.String username, java.lang.String password, java.lang.String role, java.lang.String status)
	{
		this.username = username;
		this.password = password;
		this.role = role;
		this.status = status;
	}
}
