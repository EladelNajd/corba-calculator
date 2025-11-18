public class ServeurDeNom {
    public static void main(String[] args) {
        try {
            String javaHome = System.getProperty("java.home");
            String orbdPath = javaHome + "/bin/orbd";
            System.out.println("✓ Starting Name Server (ORBD)...");
            Process process = Runtime.getRuntime().exec(new String[]{orbdPath, "-ORBInitialPort", "5000"});
            System.out.println("✓ Name Server running on port 5000");
            System.out.println("✓ Press Ctrl+C to stop");
            Object lock = new Object();
            synchronized(lock) { lock.wait(); }
        } catch (Exception ex) {
            System.err.println("Name Server Error: " + ex);
            ex.printStackTrace();
        }
    }
}