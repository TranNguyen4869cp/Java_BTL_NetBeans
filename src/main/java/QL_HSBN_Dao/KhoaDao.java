package QL_HSBN_Dao;

import QL_HSBN_DB.DBConnection;
import QL_HSBN_Model.Khoa;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class KhoaDao {

    private static final String BASE_SELECT =
        "SELECT k.ma_khoa, k.ten_khoa, k.vi_tri, k.so_dien_thoai, "
        + "k.ma_truong_khoa, bs.ho_ten AS ten_truong_khoa, k.trang_thai, k.mo_ta "
        + "FROM dbo.khoa k "
        + "LEFT JOIN dbo.bac_si bs ON k.ma_truong_khoa = bs.ma_bac_si ";

    private Khoa mapRow(ResultSet rs) throws SQLException {
        return new Khoa(
            rs.getString("ma_khoa"),
            rs.getString("ten_khoa"),
            rs.getString("vi_tri"),
            rs.getString("so_dien_thoai"),
            rs.getString("ma_truong_khoa"),
            rs.getString("ten_truong_khoa"),
            rs.getString("trang_thai"),
            rs.getString("mo_ta")
        );
    }

    public List<Khoa> getAll() throws SQLException {
        String sql = BASE_SELECT + "ORDER BY k.ma_khoa";
        List<Khoa> list = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        }
        return list;
    }

    public List<Khoa> search(String keyword, String trangThai) throws SQLException {
        StringBuilder sql = new StringBuilder(BASE_SELECT).append("WHERE 1=1");
        List<String> params = new ArrayList<>();
        if (keyword != null && !keyword.trim().isEmpty()) {
            sql.append(" AND (k.ma_khoa LIKE ? OR k.ten_khoa LIKE ? OR bs.ho_ten LIKE ?)");
            String like = "%" + keyword.trim() + "%";
            params.add(like);
            params.add(like);
            params.add(like);
        }
        if (trangThai != null && !trangThai.equals("Tất cả trạng thái")) {
            sql.append(" AND k.trang_thai = ?");
            params.add(trangThai);
        }
        sql.append(" ORDER BY k.ma_khoa");

        List<Khoa> list = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {
            for (int i = 0; i < params.size(); i++) {
                ps.setString(i + 1, params.get(i));
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        }
        return list;
    }

    public boolean insert(Khoa k) throws SQLException {
        String sql = "INSERT INTO dbo.khoa (ma_khoa, ten_khoa, vi_tri, so_dien_thoai, ma_truong_khoa, trang_thai, mo_ta) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, k.getMaKhoa());
            ps.setString(2, k.getTenKhoa());
            ps.setString(3, k.getViTri());
            ps.setString(4, k.getSoDienThoai());
            if (k.getMaTruongKhoa() == null || k.getMaTruongKhoa().trim().isEmpty()) {
                ps.setNull(5, Types.VARCHAR);
            } else {
                ps.setString(5, k.getMaTruongKhoa().trim());
            }
            ps.setString(6, k.getTrangThai());
            ps.setString(7, k.getMoTa());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean update(Khoa k) throws SQLException {
        String sql = "UPDATE dbo.khoa SET ten_khoa = ?, vi_tri = ?, so_dien_thoai = ?, "
                   + "ma_truong_khoa = ?, trang_thai = ?, mo_ta = ? WHERE ma_khoa = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, k.getTenKhoa());
            ps.setString(2, k.getViTri());
            ps.setString(3, k.getSoDienThoai());
            if (k.getMaTruongKhoa() == null || k.getMaTruongKhoa().trim().isEmpty()) {
                ps.setNull(4, Types.VARCHAR);
            } else {
                ps.setString(4, k.getMaTruongKhoa().trim());
            }
            ps.setString(5, k.getTrangThai());
            ps.setString(6, k.getMoTa());
            ps.setString(7, k.getMaKhoa());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(String maKhoa) throws SQLException {
        String sql = "DELETE FROM dbo.khoa WHERE ma_khoa = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maKhoa);
            return ps.executeUpdate() > 0;
        }
    }
}
