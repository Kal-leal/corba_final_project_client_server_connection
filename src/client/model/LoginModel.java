package client.model;

import WhatsTheWord.WhatsTheWordInterface;
import WhatsTheWord.WhatsTheWordInterfaceHelper;

import org.omg.CORBA.ORB;
import org.omg.CosNaming.NamingContextExt;
import org.omg.CosNaming.NamingContextExtHelper;

import java.util.Properties;

public class LoginModel {
    private final WhatsTheWordInterface stub;
    public LoginModel(WhatsTheWordInterface stub) {
        this.stub = stub;
    }
    public WhatsTheWordInterface connectToServer(String ipAddress) throws Exception {
        Properties props = new Properties();
        props.put("org.omg.CORBA.ORBInitialPort", "9999"); // Hardcoded port
        props.put("org.omg.CORBA.ORBInitialHost", ipAddress);

        ORB orb = ORB.init(new String[]{}, props);

        org.omg.CORBA.Object objRef = orb.resolve_initial_references("NameService");
        NamingContextExt ncRef = NamingContextExtHelper.narrow(objRef);

        return WhatsTheWordInterfaceHelper.narrow(ncRef.resolve_str("WhatsTheWordService"));
    }

    public WhatsTheWordInterface getStub() {
        return stub;
    }
}
