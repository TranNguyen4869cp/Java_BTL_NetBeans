package QL_HSBN_Dao;

import QL_HSBN_DB.DBConnection;
import QL_HSBN_Model.PhieuKham;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO quan ly du lieu PhieuKham (ho tro SQL Server qua DBConnection va fallback bo nho).
 */
public class PhieuKhamDao {

    private static final List<PhieuKham> DANH_SACH = new ArrayList<>();

    static {
        DANH_SACH.add(new PhieuKham("PK261201", "LH261201", "BN001", "Nguyễn Văn Hải",
                "BS001", "BS. Trần Quốc Tuấn", "18/12/2026",
                170, 68.5, "145/90 mmHg", "36.8 °C",
                "Đau đầu vùng chẩm, hồi hộp nhẹ", "Đang khám"));
        DANH_SACH.add(new PhieuKham("PK261202", "LH261202", "BN002", "Trần Thị Mai Anh",
                "BS002", "BS. Lê Hoàng Nam", "18/12/2026",
                160, 52.0, "115/75 mmHg", "36.6 °C",
                "Đau thượng vị, ợ hơi ợ chua", "Đang khám"));
        DANH_SACH.add(new PhieuKham("PK261203", "LH261203", "BN003", "Lê Quang Vinh",
                "BS002", "BS. Lê Hoàng Nam", "18/12/2026",
                168, 72.0, "130/80 mmHg", "36.7 °C",
                "Khát nước nhiều, mệt mỏi", "Hoàn thành"));
        DANH_SACH.add(new PhieuKham("PK261204", "LH261204", "BN004", "Phạm Hoàng Yến",
                "BS003", "BS. Phạm Thu Hương", "18/12/2026",
                122, 24.0, "100/65 mmHg", "38.2 °C",
                "Ho khan, sốt nhẹ 2 ngày", "Chờ khám"));
        DANH_SACH.add(new PhieuKham("PK261205", "Trực tiếp", "BN005", "Vũ Đình Trọng",
                "BS001", "BS. Trần Quốc Tuấn", "18/12/2026",
                166, 65.0, "150/95 mmHg", "36.9 °C",
                "Tức ngực trái khi leo cầu thang", "Chờ khám"));
        DANH_SACH.add(new PhieuKham("PK261206", "LH261207", "BN007", "Hoàng Minh Đức",
                "BS004", "BS. Vũ Minh Đức", "18/12/2026",
                173, 70.5, "120/80 mmHg", "36.7 °C",
                "Đau tức hạ sườn phải sau ăn", "Hoàn thành"));
    }

    public List<PhieuKham> getAll() {
        String sql = "SELECT MaPhieuKham, MaLichHen, MaBenhNhan, TenBenhNhan, MaBacSi, TenBacSi, "
                + "NgayKham, ChieuCao, CanNang, HuyetAp, NhietDo, TrieuChung, TrangThai "
                + "FROM dbo.PhieuKham ORDER BY MaPhieuKham";
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            List<PhieuKham> list = new ArrayList<>();
            while (rs.next()) {
                list.add(mapRow(rs));
            }
            return list;
        } catch (SQLException ignored) {
            return new ArrayList<>(DANH_SACH);
        }
    }

    public PhieuKham findById(String maPhieuKham) {
        if (maPhieuKham == null) {
            return null;
        }
        for (PhieuKham pk : getAll()) {
            if (pk.getMaPhieuKham().equalsIgnoreCase(maPhieuKham.trim())) {
                return pk;
            }
        }
        return null;
    }

    public boolean insert(PhieuKham phieuKham) {
        if (phieuKham == null || findById(phieuKham.getMaPhieuKham()) != null) {
            return false;
        }
        String sql = "INSERT INTO dbo.PhieuKham (MaPhieuKham, MaLichHen, MaBenhNhan, TenBenhNhan, MaBacSi, TenBacSi, "
                + "NgayKham, ChieuCao, CanNang, HuyetAp, NhietDo, TrieuChung, TrangThai) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, phieuKham.getMaPhieuKham());
            ps.setString(2, phieuKham.getMaLichHen());
            ps.setString(3, phieuKham.getMaBenhNhan());
            ps.setString(4, phieuKham.getTenBenhNhan());
            ps.setString(5, phieuKham.getMaBacSi());
            ps.setString(6, phieuKham.getTenBacSi());
            ps.setString(7, phieuKham.getNgayKham());
            ps.setDouble(8, phieuKham.getChieuCao());
            ps.setDouble(9, phieuKham.getCanNang());
            ps.setString(10, phieuKham.getHuyetAp());
            ps.setString(11, phieuKham.getNhietDo());
            ps.setString(12, phieuKham.getTrieuChung());
            ps.setString(13, phieuKham.getTrangThai());
            return ps.executeUpdate() > 0;
        } catch (SQLException ignored) {
            DANH_SACH.add(phieuKham);
            return true;
        }
    }

    public boolean update(PhieuKham phieuKham) {
        if (phieuKham == null) {
            return false;
        }
        String sql = "UPDATE dbo.PhieuKham SET MaLichHen = ?, MaBenhNhan = ?, TenBenhNhan = ?, MaBacSi = ?, "
                + "TenBacSi = ?, NgayKham = ?, ChieuCao = ?, CanNang = ?, HuyetAp = ?, NhietDo = ?, "
                + "TrieuChung = ?, TrangThai = ? WHERE MaPhieuKham = ?";
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, phieuKham.getMaLichHen());
            ps.setString(2, phieuKham.getMaBenhNhan());
            ps.setString(3, phieuKham.getTenBenhNhan());
            ps.setString(4, phieuKham.getMaBacSi());
            ps.setString(5, phieuKham.getTenBacSi());
            ps.setString(6, phieuKham.getNgayKham());
            ps.setDouble(7, phieuKham.getChieuCao());
            ps.setDouble(8, phieuKham.getCanNang());
            ps.setString(9, phieuKham.getHuyetAp());
            ps.setString(10, phieuKham.getNhietDo());
            ps.setString(11, phieuKham.getTrieuChung());
            ps.setString(12, phieuKham.getTrangThai());
            ps.setString(13, phieuKham.getMaPhieuKham());
            return ps.executeUpdate() > 0;
        } catch (SQLException ignored) {
            PhieuKham existing = findInMemory(phieuKham.getMaPhieuKham());
            if (existing == null) {
                return false;
            }
            existing.setMaLichHen(phieuKham.getMaLichHen());
            existing.setMaBenhNhan(phieuKham.getMaBenhNhan());
            existing.setTenBenhNhan(phieuKham.getTenBenhNhan());
            existing.setMaBacSi(phieuKham.getMaBacSi());
            existing.setTenBacSi(phieuKham.getTenBacSi());
            existing.setNgayKham(phieuKham.getNgayKham());
            existing.setChieuCao(phieuKham.getChieuCao());
            existing.setCanNang(phieuKham.getCanNang());
            existing.setHuyetAp(phieuKham.getHuyetAp());
            existing.setNhietDo(phieuKham.getNhietDo());
            existing.setTrieuChung(phieuKham.getTrieuChung());
            existing.setTrangThai(phieuKham.getTrangThai());
            return true;
        }
    }

    public boolean delete(String maPhieuKham) {
        if (maPhieuKham == null) {
            return false;
        }
        String sql = "DELETE FROM dbo.PhieuKham WHERE MaPhieuKham = ?";
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maPhieuKham.trim());
            return ps.executeUpdate() > 0;
        } catch (SQLException ignored) {
            PhieuKham existing = findInMemory(maPhieuKham);
            return existing != null && DANH_SACH.remove(existing);
        }
    }

    public List<PhieuKham> filter(String tuKhoa, String trangThai) {
        List<PhieuKham> result = new ArrayList<>();
        String kw = tuKhoa == null ? "" : tuKhoa.trim().toLowerCase();

        for (PhieuKham pk : getAll()) {
            if (trangThai != null && !trangThai.isEmpty() && !"Tất cả trạng thái".equalsIgnoreCase(trangThai)) {
                if (!pk.getTrangThai().equalsIgnoreCase(trangThai)) {
                    continue;
                }
            }
            if (!kw.isEmpty()) {
                boolean match = pk.getMaPhieuKham().toLowerCase().contains(kw)
                        || pk.getMaLichHen().toLowerCase().contains(kw)
                        || pk.getTenBenhNhan().toLowerCase().contains(kw)
                        || pk.getMaBenhNhan().toLowerCase().contains(kw)
                        || pk.getTenBacSi().toLowerCase().contains(kw)
                        || pk.getTrieuChung().toLowerCase().contains(kw);
                if (!match) {
                    continue;
                }
            }
            result.add(pk);
        }
        return result;
    }

    public String generateNextId() {
        int maxNum = 0;
        for (PhieuKham pk : getAll()) {
            String ma = pk.getMaPhieuKham();
            if (ma != null && ma.startsWith("PK")) {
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
            return "PK261201";
        }
        return "PK" + (maxNum + 1);
    }

    private PhieuKham findInMemory(String maPhieuKham) {
        if (maPhieuKham == null) {
            return null;
        }
        for (PhieuKham pk : DANH_SACH) {
            if (pk.getMaPhieuKham().equalsIgnoreCase(maPhieuKham.trim())) {
                return pk;
            }
        }
        return null;
    }

    private PhieuKham mapRow(ResultSet rs) throws SQLException {
        return new PhieuKham(
                rs.getString("MaPhieuKham"),
                rs.getString("MaLichHen"),
                rs.getString("MaBenhNhan"),
                rs.getString("TenBenhNhan"),
                rs.getString("MaBacSi"),
                rs.getString("TenBacSi"),
                rs.getString("NgayKham"),
                rs.getDouble("ChieuCao"),
                rs.getDouble("CanNang"),
                rs.getString("HuyetAp"),
                rs.getString("NhietDo"),
                rs.getString("TrieuChung"),
                rs.getString("TrangThai")
        );
    }
}
