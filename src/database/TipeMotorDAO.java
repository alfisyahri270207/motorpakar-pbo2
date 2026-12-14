package database;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.TipeMotor;

public class TipeMotorDAO implements BaseDAO<TipeMotor> {
    private Connection conn;

    public TipeMotorDAO() {
        this.conn = Koneksi.getConnection();
    }

    @Override
    public boolean insert(TipeMotor m) {
        String sql = "INSERT INTO tipe_motor (id_motor, nama_motor, jenis_mesin) VALUES (?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, m.getIdMotor());
            ps.setString(2, m.getNamaMotor());
            ps.setString(3, m.getJenisMesin());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean update(TipeMotor m) {
        String sql = "UPDATE tipe_motor SET nama_motor=?, jenis_mesin=? WHERE id_motor=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, m.getNamaMotor());
            ps.setString(2, m.getJenisMesin());
            ps.setString(3, m.getIdMotor());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean delete(String id) {
        String sql = "DELETE FROM tipe_motor WHERE id_motor=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public List<TipeMotor> getAll() {
        List<TipeMotor> list = new ArrayList<>();
        String sql = "SELECT * FROM tipe_motor ORDER BY id_motor ASC";
        try (Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new TipeMotor(
                    rs.getString("id_motor"),
                    rs.getString("nama_motor"),
                    rs.getString("jenis_mesin")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
