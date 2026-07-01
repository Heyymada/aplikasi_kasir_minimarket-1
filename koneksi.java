import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;
 
public class koneksi {
    public static Connection getConnection() {
        Connection conn = null;
        try {
            String url = "jdbc:mysql://localhost:3306/db_kasir_minimarket";
            String user = "root";
            String password = "";
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(url, user, password);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Koneksi database gagal: " + e.getMessage());
        }
        return conn;
    }
 
    // Contoh cara test koneksi langsung dari class ini
    public static void main(String[] args) {
        Connection conn = getConnection();
        if (conn != null) {
            JOptionPane.showMessageDialog(null, "Koneksi berhasil!");
        }
    }
}
