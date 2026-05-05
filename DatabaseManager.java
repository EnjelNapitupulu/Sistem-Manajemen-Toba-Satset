import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DatabaseManager {
    // URL disesuaikan dengan port 5433 milikmu!
    private static final String URL = "jdbc:postgresql://localhost:5433/tobasatset_db";
    private static final String USER = "postgres";
    // UBAH TULISAN DI BAWAH JADI PASSWORD POSTGRESQL KAMU:
    private static final String PASSWORD = "enjel123"; 

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public void tambahPaket(String nama, int durasi, double harga) {
        String sql = "INSERT INTO paket_wisata (nama_paket, durasi_hari, harga) VALUES (?, ?, ?)";
        
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, nama);
            pstmt.setInt(2, durasi);
            pstmt.setDouble(3, harga);
            
            pstmt.executeUpdate();
            System.out.println(">> Yeay! Paket wisata '" + nama + "' berhasil ditambahkan!");
            
        } catch (SQLException e) {
            System.err.println("Gagal nambahin data nih.");
            e.printStackTrace();
        }
    }

    public void tampilkanSemuaPaket() {
        String sql = "SELECT * FROM paket_wisata";
        
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            System.out.println("\n=== KATALOG TOBASATSET ===");
            while (rs.next()) { 
                int id = rs.getInt("id_paket");
                String nama = rs.getString("nama_paket");
                int durasi = rs.getInt("durasi_hari");
                double harga = rs.getDouble("harga");
                
                PaketWisata paket = new PaketWisata(id, nama, durasi, harga);
                System.out.println(paket.getIdPaket() + ". " + paket.getNamaPaket() + 
                                   " (" + paket.getDurasiHari() + " Hari) - Rp" + paket.getHarga());
            }
            System.out.println("==========================\n");
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}