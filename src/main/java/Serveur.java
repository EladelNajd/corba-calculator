import org.omg.CORBA.*;
import org.omg.PortableServer.*;
import org.omg.CosNaming.*;
import eniso.*;

public class Serveur {
    public static void main(String[] args) {
        try {
            ORB orb = ORB.init(new String[]{"-ORBInitialPort", "5000", "-ORBInitialHost", "localhost"}, null);
            POA rootPOA = POAHelper.narrow(orb.resolve_initial_references("RootPOA"));
            rootPOA.the_POAManager().activate();
            NamingContextExt nameServer = NamingContextExtHelper.narrow(orb.resolve_initial_references("NameService"));
            CalcImpl calcImpl = new CalcImpl();
            Calc calc = CalcHelper.narrow(rootPOA.servant_to_reference(calcImpl));
            nameServer.rebind(nameServer.to_name("MyCalc"), calc);
            System.out.println("✓ Calculator Server is running...");
            System.out.println("✓ Waiting for client requests...");
            orb.run();
        } catch (Exception ex) {
            System.err.println("Server Error: " + ex);
            ex.printStackTrace();
        }
    }
}