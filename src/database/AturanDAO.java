package database;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Aturan;

public class AturanDAO {
    private Connection conn;

    public AturanDAO() {
        this.conn = Koneksi.getConnection();
    }

    public boolean insert(Aturan a) {
        String sql = "INSERT INTO aturan (id_kerusakan, id_gejala, bobot) VALUES (?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, a.getIdKerusakan());
            ps.setString(2, a.getIdGejala());
            ps.setDouble(3, a.getBobot());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean delete(int idAturan) {
        String sql = "DELETE FROM aturan WHERE id_aturan=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idAturan);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Aturan> getAll() {
        List<Aturan> list = new ArrayList<>();
        String sql = "SELECT * FROM aturan";
        try (Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Aturan(
                    rs.getInt("id_aturan"),
                    rs.getString("id_kerusakan"),
                    rs.getString("id_gejala"),
                    rs.getDouble("bobot")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
