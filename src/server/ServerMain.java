package server;

import WhatsTheWord.WhatsTheWordInterface;
import WhatsTheWord.WhatsTheWordInterfaceHelper;
import org.omg.CORBA.ORB;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContextExt;
import org.omg.CosNaming.NamingContextExtHelper;
import org.omg.PortableServer.POA;
import org.omg.PortableServer.POAHelper;

import java.util.Properties;

/**
 * The servermain class will serve as the initial start of CORBA server
 * Hosting the WhatsWordService that registers clients using CORBA Service
 * to be identify.
 */
public class ServerMain {

    private static final String portNumber = "9999";
    private static final String hostName = "localhost";
    public static void main(String[] args) {
        try {
            // Initialize the ORB
            Properties props = new Properties();
            props.put("org.omg.CORBA.ORBInitialPort", portNumber); //set the port number
            props.put("org.omg.CORBA.ORBInitialHost", hostName); //set the host
            ORB orb = ORB.init(args, props);

            // Get reference to RootPOA and activate the POAManager
            POA rootPOA = POAHelper.narrow(orb.resolve_initial_references("RootPOA"));
            rootPOA.the_POAManager().activate();

            // Create servant
            WhatsTheWordImplementation servant = new WhatsTheWordImplementation();

            // Register the servant with the ORB
            org.omg.CORBA.Object ref = rootPOA.servant_to_reference(servant);
            WhatsTheWordInterface stub = WhatsTheWordInterfaceHelper.narrow(ref);

            // Get Naming Service reference
            org.omg.CORBA.Object nameServiceRef = orb.resolve_initial_references("NameService");
            NamingContextExt nameContext = NamingContextExtHelper.narrow(nameServiceRef);

            // Bind the object in Naming Service
            NameComponent[] name = nameContext.to_name("WhatsTheWordService");
            nameContext.rebind(name, stub);

            System.out.println("SERVER: WhatsTheWord CORBA server is ready and waiting on: " + hostName + ":" + portNumber);

            // Optional shutdown logic (nothing to clean up here, but placeholder if needed)
            Runtime.getRuntime().addShutdownHook(new Thread(() -> {
                System.out.println("SERVER: Server shutting down...");
                // Add cleanup logic here if needed
            }));

            // Run the ORB
            orb.run();
        } catch (Exception e) {
            System.err.println("SERVER ERROR: " + e.getMessage());
            e.printStackTrace(System.out);
        }
    }
}
