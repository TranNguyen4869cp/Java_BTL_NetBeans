package QL_HSBN_Dao;

import QL_HSBN_DB.DBConnection;
import QL_HSBN_Model.LichHen;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * DAO quan ly du lieu LichHen (ho tro SQL Server qua DBConnection va fallback bo nho).
 */
public class LichHenDao {

    private static final List<LichHen> DANH_SACH = new ArrayList<>();

    static {
        DANH_SACH.add(new LichHen("LH261201", "BN001", "Nguyễn Văn Hải", "BS001", "BS. Trần Quốc Tuấn",
                "18/12/2026", "07:30", "Tái khám tăng huyết áp, đo điện tim", "Đã chuyển khám"));
        DANH_SACH.add(new LichHen("LH261202", "BN002", "Trần Thị Mai Anh", "BS002", "BS. Lê Hoàng Nam",
                "18/12/2026", "08:00", "Đau thượng vị, ợ chua kéo dài", "Đã xác nhận"));
        DANH_SACH.add(new LichHen("LH261203", "BN003", "Lê Quang Vinh", "BS002", "BS. Lê Hoàng Nam",
                "18/12/2026", "08:30", "Kiểm tra đường huyết định kỳ", "Đã xác nhận"));
        DANH_SACH.add(new LichHen("LH261204", "BN004", "Phạm Hoàng Yến", "BS003", "BS. Phạm Thu Hương",
                "18/12/2026", "09:00", "Ho khan, sốt nhẹ 38.2 độ 2 ngày", "Chờ xác nhận"));
        DANH_SACH.add(new LichHen("LH261205", "BN005", "Vũ Đình Trọng", "BS001", "BS. Trần Quốc Tuấn",
                "18/12/2026", "09:30", "Tức ngực nhẹ khi leo cầu thang", "Chờ xác nhận"));
        DANH_SACH.add(new LichHen("LH261206", "BN006", "Đặng Thu Thảo", "BS005", "BS. Ngô Thanh Tùng",
                "18/12/2026", "10:00", "Viêm mũi dị ứng thời tiết", "Đã hủy"));
        DANH_SACH.add(new LichHen("LH261207", "BN007", "Hoàng Minh Đức", "BS004", "BS. Vũ Minh Đức",
                "18/12/2026", "14:00", "Tư vấn sỏi túi mật 8mm", "Đã xác nhận"));
        DANH_SACH.add(new LichHen("LH261208", "BN008", "Bùi Thị Ngọc", "BS002", "BS. Lê Hoàng Nam",
                "18/12/2026", "15:00", "Mất ngủ, đau đầu vùng thái dương", "Chờ xác nhận"));
    }

    public List<LichHen> getAll() {
        String sql = "SELECT MaLichHen, MaBenhNhan, TenBenhNhan, MaBacSi, TenBacSi, NgayKham, GioKham, LyDoKham, TrangThai "
                + "FROM dbo.LichHen ORDER BY NgayKham, GioKham";
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            List<LichHen> list = new ArrayList<>();
            while (rs.next()) {
                list.add(mapRow(rs));
            }
            return list;
        } catch (SQLException ignored) {
            List<LichHen> result = new ArrayList<>(DANH_SACH);
            result.sort(Comparator.comparing(LichHen::getNgayKham).thenComparing(LichHen::getGioKham));
            return result;
        }
    }

    public LichHen findById(String maLichHen) {
        if (maLichHen == null) {
            return null;
        }
        for (LichHen lh : getAll()) {
            if (lh.getMaLichHen().equalsIgnoreCase(maLichHen.trim())) {
                return lh;
            }
        }
        return null;
    }

    public boolean insert(LichHen lichHen) {
        if (lichHen == null || findById(lichHen.getMaLichHen()) != null) {
            return false;
        }
        String sql = "INSERT INTO dbo.LichHen (MaLichHen, MaBenhNhan, TenBenhNhan, MaBacSi, TenBacSi, NgayKham, GioKham, LyDoKham, TrangThai) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, lichHen.getMaLichHen());
            ps.setString(2, lichHen.getMaBenhNhan());
            ps.setString(3, lichHen.getTenBenhNhan());
            ps.setString(4, lichHen.getMaBacSi());
            ps.setString(5, lichHen.getTenBacSi());
            ps.setString(6, lichHen.getNgayKham());
            ps.setString(7, lichHen.getGioKham());
            ps.setString(8, lichHen.getLyDoKham());
            ps.setString(9, lichHen.getTrangThai());
            return ps.executeUpdate() > 0;
        } catch (SQLException ignored) {
            DANH_SACH.add(lichHen);
            return true;
        }
    }

    public boolean update(LichHen lichHen) {
        if (lichHen == null) {
            return false;
        }
        String sql = "UPDATE dbo.LichHen SET MaBenhNhan = ?, TenBenhNhan = ?, MaBacSi = ?, TenBacSi = ?, "
                + "NgayKham = ?, GioKham = ?, LyDoKham = ?, TrangThai = ? WHERE MaLichHen = ?";
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, lichHen.getMaBenhNhan());
            ps.setString(2, lichHen.getTenBenhNhan());
            ps.setString(3, lichHen.getMaBacSi());
            ps.setString(4, lichHen.getTenBacSi());
            ps.setString(5, lichHen.getNgayKham());
            ps.setString(6, lichHen.getGioKham());
            ps.setString(7, lichHen.getLyDoKham());
            ps.setString(8, lichHen.getTrangThai());
            ps.setString(9, lichHen.getMaLichHen());
            return ps.executeUpdate() > 0;
        } catch (SQLException ignored) {
            LichHen existing = findInMemory(lichHen.getMaLichHen());
            if (existing == null) {
                return false;
            }
            existing.setMaBenhNhan(lichHen.getMaBenhNhan());
            existing.setTenBenhNhan(lichHen.getTenBenhNhan());
            existing.setMaBacSi(lichHen.getMaBacSi());
            existing.setTenBacSi(lichHen.getTenBacSi());
            existing.setNgayKham(lichHen.getNgayKham());
            existing.setGioKham(lichHen.getGioKham());
            existing.setLyDoKham(lichHen.getLyDoKham());
            existing.setTrangThai(lichHen.getTrangThai());
            return true;
        }
    }

    public boolean delete(String maLichHen) {
        if (maLichHen == null) {
            return false;
        }
        String sql = "DELETE FROM dbo.LichHen WHERE MaLichHen = ?";
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maLichHen.trim());
            return ps.executeUpdate() > 0;
        } catch (SQLException ignored) {
            LichHen existing = findInMemory(maLichHen);
            return existing != null && DANH_SACH.remove(existing);
        }
    }

    public boolean updateTrangThai(String maLichHen, String trangThaiMoi) {
        if (maLichHen == null) {
            return false;
        }
        String sql = "UPDATE dbo.LichHen SET TrangThai = ? WHERE MaLichHen = ?";
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, trangThaiMoi);
            ps.setString(2, maLichHen.trim());
            return ps.executeUpdate() > 0;
        } catch (SQLException ignored) {
            LichHen existing = findInMemory(maLichHen);
            if (existing == null) {
                return false;
            }
            existing.setTrangThai(trangThaiMoi);
            return true;
        }
    }

    public boolean hasConflict(String maBacSi, String tenBacSi, String ngayKham, String gioKham, String excludeMaLH) {
        for (LichHen lh : getAll()) {
            if (excludeMaLH != null && lh.getMaLichHen().equalsIgnoreCase(excludeMaLH)) {
                continue;
            }
            if ("Đã hủy".equalsIgnoreCase(lh.getTrangThai())) {
                continue;
            }
            boolean sameDoctor = (maBacSi != null && !maBacSi.isEmpty() && maBacSi.equalsIgnoreCase(lh.getMaBacSi()))
                    || (tenBacSi != null && tenBacSi.equalsIgnoreCase(lh.getTenBacSi()));
            if (sameDoctor && lh.getNgayKham().equals(ngayKham) && lh.getGioKham().equals(gioKham)) {
                return true;
            }
        }
        return false;
    }

    public List<LichHen> filter(String ngayKham, String bacSiKeyword, String trangThai, String tuKhoa) {
        List<LichHen> result = new ArrayList<>();
        String ngay = ngayKham == null ? "" : ngayKham.trim();
        String kw = tuKhoa == null ? "" : tuKhoa.trim().toLowerCase();

        for (LichHen lh : getAll()) {
            if (!ngay.isEmpty() && !lh.getNgayKham().equals(ngay)) {
                continue;
            }
            if (bacSiKeyword != null && !bacSiKeyword.isEmpty() && !"Tất cả bác sĩ".equalsIgnoreCase(bacSiKeyword)) {
                String docName = extractDoctorCoreName(bacSiKeyword).toLowerCase();
                if (!lh.getTenBacSi().toLowerCase().contains(docName)) {
                    continue;
                }
            }
            if (trangThai != null && !trangThai.isEmpty() && !"Tất cả trạng thái".equalsIgnoreCase(trangThai)) {
                if (!lh.getTrangThai().equalsIgnoreCase(trangThai)) {
                    continue;
                }
            }
            if (!kw.isEmpty()) {
                boolean match = lh.getMaLichHen().toLowerCase().contains(kw)
                        || lh.getTenBenhNhan().toLowerCase().contains(kw)
                        || lh.getMaBenhNhan().toLowerCase().contains(kw)
                        || lh.getTenBacSi().toLowerCase().contains(kw)
                        || lh.getLyDoKham().toLowerCase().contains(kw);
                if (!match) {
                    continue;
                }
            }
            result.add(lh);
        }
        return result;
    }

    public String generateNextId() {
        int maxNum = 0;
        for (LichHen lh : getAll()) {
            String ma = lh.getMaLichHen();
            if (ma != null && ma.startsWith("LH")) {
                try {
                    int num = Integer.parseInt(ma.substring(2));
                    if (num > maxNum) {
                        maxNum = num;
                    }
                } catch (NumberFormatException ignored) {
                }
            }
        }
        if (maxNum == 0) {
            return "LH261201";
        }
        return "LH" + (maxNum + 1);
    }

    private LichHen findInMemory(String maLichHen) {
        if (maLichHen == null) {
            return null;
        }
        for (LichHen lh : DANH_SACH) {
            if (lh.getMaLichHen().equalsIgnoreCase(maLichHen.trim())) {
                return lh;
            }
        }
        return null;
    }

    private LichHen mapRow(ResultSet rs) throws SQLException {
        return new LichHen(
                rs.getString("MaLichHen"),
                rs.getString("MaBenhNhan"),
                rs.getString("TenBenhNhan"),
                rs.getString("MaBacSi"),
                rs.getString("TenBacSi"),
                rs.getString("NgayKham"),
                rs.getString("GioKham"),
                rs.getString("LyDoKham"),
                rs.getString("TrangThai")
        );
    }

    private String extractDoctorCoreName(String text) {
        String cleaned = text.replace("BS.CKII", "")
                .replace("TS.BS", "")
                .replace("ThS.BS", "")
                .replace("BS.", "");
        int parenIdx = cleaned.indexOf('(');
        if (parenIdx > 0) {
            cleaned = cleaned.substring(0, parenIdx);
        }
        return cleaned.trim();
    }
}
