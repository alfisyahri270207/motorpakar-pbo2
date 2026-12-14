package database;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Kerusakan;

public class KerusakanDAO implements BaseDAO<Kerusakan> {
    private Connection conn;

    public KerusakanDAO() {
        this.conn = Koneksi.getConnection();
    }

    @Override
    public boolean insert(Kerusakan k) {
        String sql = "INSERT INTO kerusakan (id_kerusakan, id_motor, nama_kerusakan, deskripsi, solusi, estimasi_biaya) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, k.getIdKerusakan());
            ps.setString(2, k.getIdMotor());
            ps.setString(3, k.getNamaKerusakan());
            ps.setString(4, k.getDeskripsi());
            ps.setString(5, k.getSolusi());
            ps.setString(6, k.getEstimasiBiaya());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean update(Kerusakan k) {
        String sql = "UPDATE kerusakan SET id_motor=?, nama_kerusakan=?, deskripsi=?, solusi=?, estimasi_biaya=? WHERE id_kerusakan=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, k.getIdMotor());
            ps.setString(2, k.getNamaKerusakan());
            ps.setString(3, k.getDeskripsi());
            ps.setString(4, k.getSolusi());
            ps.setString(5, k.getEstimasiBiaya());
            ps.setString(6, k.getIdKerusakan());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean delete(String id) {
        String sql = "DELETE FROM kerusakan WHERE id_kerusakan=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public List<Kerusakan> getAll() {
        List<Kerusakan> list = new ArrayList<>();
        String sql = "SELECT * FROM kerusakan ORDER BY id_kerusakan ASC";
        try (Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Kerusakan(
                    rs.getString("id_kerusakan"),
                    rs.getString("id_motor"),
                    rs.getString("nama_kerusakan"),
                    rs.getString("deskripsi"),
                    rs.getString("solusi"),
                    rs.getString("estimasi_biaya")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<Kerusakan> getByMotor(String idMotor) {
        List<Kerusakan> list = new ArrayList<>();
        String sql = "SELECT * FROM kerusakan WHERE id_motor=? ORDER BY id_kerusakan ASC";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, idMotor);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Kerusakan(
                    rs.getString("id_kerusakan"),
                    rs.getString("id_motor"),
                    rs.getString("nama_kerusakan"),
                    rs.getString("deskripsi"),
                    rs.getString("solusi"),
                    rs.getString("estimasi_biaya")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
