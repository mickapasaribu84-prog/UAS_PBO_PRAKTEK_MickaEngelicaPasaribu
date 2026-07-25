import java.util.ArrayList;

public class SecurityLogger {
    private static SecurityLogger instance;
    private ArrayList<String> logList;

    // [UAS] - Bukti Pemahaman: Private constructor mencegah instansiasi langsung dari luar class
    private SecurityLogger() {
        logList = new ArrayList<>();
    }

    // Thread-safe Singleton instance
    public static synchronized SecurityLogger getInstance() {
        if (instance == null) {
            instance = new SecurityLogger();
        }
        return instance;
    }

    public synchronized void catatLog(String aksi) {
        logList.add(aksi);
        System.out.println("SECURITY LOG: " + aksi);
    }
}