import org.omg.CORBA.*;
import org.omg.CosNaming.*;
import eniso.*;

public class Client {
    public static void main(String[] args) {
        try {
            ORB orb = ORB.init(new String[]{"-ORBInitialPort", "5000", "-ORBInitialHost", "localhost"}, null);
            NamingContextExt nameServer = NamingContextExtHelper.narrow(orb.resolve_initial_references("NameService"));
            Calc calc = CalcHelper.narrow(nameServer.resolve_str("MyCalc"));
            System.out.println("✓ Connected to Calculator Server");
            try {
                int result1 = calc.div(8, 3);
                System.out.println("Client: 8 / 3 = " + result1);
                int result2 = calc.div(20, 4);
                System.out.println("Client: 20 / 4 = " + result2);
                int result3 = calc.div(10, 0);
                System.out.println("Client: 10 / 0 = " + result3);
            } catch (DivByZeroException ex) {
                System.out.println("Client: Exception caught - " + ex.message);
            }
        } catch (Exception ex) {
            System.err.println("Client Error: " + ex);
            ex.printStackTrace();
        }
    }
}