package QL_HSBN_Dao;

import QL_HSBN_DB.DBConnection;
import QL_HSBN_Model.BacSi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class BacSiDao {

    private static final String BASE_SELECT =
        "SELECT bs.ma_bac_si, bs.ho_ten, bs.ngay_sinh, bs.gioi_tinh, bs.so_dien_thoai, "
        + "bs.email, bs.chuyen_mon, bs.ma_khoa, k.ten_khoa, bs.trang_thai, bs.anh_dai_dien "
        + "FROM dbo.bac_si bs "
        + "INNER JOIN dbo.khoa k ON bs.ma_khoa = k.ma_khoa ";

    private BacSi mapRow(ResultSet rs) throws SQLException {
        return new BacSi(
            rs.getString("ma_bac_si"),
            rs.getString("ho_ten"),
            rs.getDate("ngay_sinh"),
            rs.getString("gioi_tinh"),
            rs.getString("so_dien_thoai"),
            rs.getString("email"),
            rs.getString("chuyen_mon"),
            rs.getString("ma_khoa"),
            rs.getString("ten_khoa"),
            rs.getString("trang_thai"),
            rs.getString("anh_dai_dien")
        );
    }

    public List<BacSi> getAll() throws SQLException {
        String sql = BASE_SELECT + "ORDER BY bs.ma_bac_si";
        List<BacSi> list = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        }
        return list;
    }

    public List<BacSi> getByMaKhoa(String maKhoa) throws SQLException {
        String sql = BASE_SELECT + "WHERE bs.ma_khoa = ? ORDER BY bs.ma_bac_si";
        List<BacSi> list = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maKhoa);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        }
        return list;
    }

    public List<BacSi> search(String keyword, String tenKhoa, String trangThai) throws SQLException {
        StringBuilder sql = new StringBuilder(BASE_SELECT).append("WHERE 1=1");
        List<String> params = new ArrayList<>();
        if (keyword != null && !keyword.trim().isEmpty()) {
            sql.append(" AND (bs.ma_bac_si LIKE ? OR bs.ho_ten LIKE ? OR bs.chuyen_mon LIKE ? OR bs.so_dien_thoai LIKE ?)");
            String like = "%" + keyword.trim() + "%";
            params.add(like);
            params.add(like);
            params.add(like);
            params.add(like);
        }
        if (tenKhoa != null && !tenKhoa.equals("Tất cả khoa")) {
            sql.append(" AND k.ten_khoa = ?");
            params.add(tenKhoa);
        }
        if (trangThai != null && !trangThai.equals("Tất cả trạng thái")) {
            sql.append(" AND bs.trang_thai = ?");
            params.add(trangThai);
        }
        sql.append(" ORDER BY bs.ma_bac_si");

        List<BacSi> list = new ArrayList<>();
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

    public boolean insert(BacSi bs) throws SQLException {
        String sql = "INSERT INTO dbo.bac_si (ma_bac_si, ho_ten, ngay_sinh, gioi_tinh, so_dien_thoai, "
                   + "email, chuyen_mon, ma_khoa, trang_thai, anh_dai_dien) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, bs.getMaBacSi());
            ps.setString(2, bs.getHoTen());
            if (bs.getNgaySinh() == null) {
                ps.setNull(3, Types.DATE);
            } else {
                ps.setDate(3, bs.getNgaySinh());
            }
            ps.setString(4, bs.getGioiTinh());
            ps.setString(5, bs.getSoDienThoai());
            ps.setString(6, bs.getEmail());
            ps.setString(7, bs.getChuyenMon());
            ps.setString(8, bs.getMaKhoa());
            ps.setString(9, bs.getTrangThai());
            ps.setString(10, bs.getAnhDaiDien());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean update(BacSi bs) throws SQLException {
        String sql = "UPDATE dbo.bac_si SET ho_ten = ?, ngay_sinh = ?, gioi_tinh = ?, so_dien_thoai = ?, "
                   + "email = ?, chuyen_mon = ?, ma_khoa = ?, trang_thai = ?, anh_dai_dien = ? "
                   + "WHERE ma_bac_si = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, bs.getHoTen());
            if (bs.getNgaySinh() == null) {
                ps.setNull(2, Types.DATE);
            } else {
                ps.setDate(2, bs.getNgaySinh());
            }
            ps.setString(3, bs.getGioiTinh());
            ps.setString(4, bs.getSoDienThoai());
            ps.setString(5, bs.getEmail());
            ps.setString(6, bs.getChuyenMon());
            ps.setString(7, bs.getMaKhoa());
            ps.setString(8, bs.getTrangThai());
            ps.setString(9, bs.getAnhDaiDien());
            ps.setString(10, bs.getMaBacSi());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(String maBacSi) throws SQLException {
        String sql = "DELETE FROM dbo.bac_si WHERE ma_bac_si = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maBacSi);
            return ps.executeUpdate() > 0;
        }
    }
}
