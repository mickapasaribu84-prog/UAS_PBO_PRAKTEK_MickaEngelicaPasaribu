import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TargetDAO {

    public void simpanTarget(Target t) {
        // [UAS] - Bukti Pemahaman: Menggunakan PreparedStatement dengan parameter (?) untuk mencegah SQL Injection
        String query = "INSERT INTO bounty_list (nama_target, harga_bounty) VALUES (?, ?)";
        
        try (Connection conn = DatabaseKoneksi.getKoneksi();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, t.getNamaTarget());
            pstmt.setInt(2, t.getHargaBounty());
            pstmt.executeUpdate();

            // Panggil Singleton Logger setelah sukses simpan
            SecurityLogger.getInstance().catatLog("Berhasil menambah target: " + t.getNamaTarget());

        } catch (SQLException e) {
            System.out.println("Gagal simpan target: " + e.getMessage());
        }
    }

    public List<Target> tampilkanData() {
        List<Target> list = new ArrayList<>();
        String query = "SELECT * FROM bounty_list";

        try (Connection conn = DatabaseKoneksi.getKoneksi();
             PreparedStatement pstmt = conn.prepareStatement(query);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                Target t = new Target(
                    rs.getInt("id"),
                    rs.getString("nama_target"),
                    rs.getInt("harga_bounty")
                );
                list.add(t);
            }
        } catch (SQLException e) {
            System.out.println("Gagal ambil data: " + e.getMessage());
        }
        return list;
    }
}