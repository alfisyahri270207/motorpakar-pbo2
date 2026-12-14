package database;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Gejala;

public class GejalaDAO implements BaseDAO<Gejala> {
    private Connection conn;

    public GejalaDAO() {
        this.conn = Koneksi.getConnection();
    }

    @Override
    public boolean insert(Gejala g) {
        String sql = "INSERT INTO gejala (id_gejala, nama_gejala, gambar) VALUES (?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, g.getIdGejala());
            ps.setString(2, g.getNamaGejala());
            ps.setString(3, g.getGambar());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean update(Gejala g) {
        String sql = "UPDATE gejala SET nama_gejala=?, gambar=? WHERE id_gejala=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, g.getNamaGejala());
            ps.setString(2, g.getGambar());
            ps.setString(3, g.getIdGejala());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean delete(String id) {
        String sql = "DELETE FROM gejala WHERE id_gejala=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public List<Gejala> getAll() {
        List<Gejala> list = new ArrayList<>();
        String sql = "SELECT * FROM gejala ORDER BY id_gejala ASC";
        try (Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Gejala(
                    rs.getString("id_gejala"),
                    rs.getString("nama_gejala"),
                    rs.getString("gambar")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
