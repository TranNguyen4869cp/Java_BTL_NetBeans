package QL_HSBN_Model;

/**
 * Model LichHen - Dai dien cho mot lich hen kham benh.
 */
public class LichHen {

    private String maLichHen;
    private String maBenhNhan;
    private String tenBenhNhan;
    private String maBacSi;
    private String tenBacSi;
    private String ngayKham;
    private String gioKham;
    private String lyDoKham;
    private String trangThai;

    public LichHen() {
    }

    public LichHen(String maLichHen, String maBenhNhan, String tenBenhNhan,
            String maBacSi, String tenBacSi, String ngayKham,
            String gioKham, String lyDoKham, String trangThai) {
        this.maLichHen = maLichHen;
        this.maBenhNhan = maBenhNhan;
        this.tenBenhNhan = tenBenhNhan;
        this.maBacSi = maBacSi;
        this.tenBacSi = tenBacSi;
        this.ngayKham = ngayKham;
        this.gioKham = gioKham;
        this.lyDoKham = lyDoKham;
        this.trangThai = trangThai;
    }

    public String getMaLichHen() {
        return maLichHen;
    }

    public void setMaLichHen(String maLichHen) {
        this.maLichHen = maLichHen;
    }

    public String getMaBenhNhan() {
        return maBenhNhan;
    }

    public void setMaBenhNhan(String maBenhNhan) {
        this.maBenhNhan = maBenhNhan;
    }

    public String getTenBenhNhan() {
        return tenBenhNhan;
    }

    public void setTenBenhNhan(String tenBenhNhan) {
        this.tenBenhNhan = tenBenhNhan;
    }

    public String getMaBacSi() {
        return maBacSi;
    }

    public void setMaBacSi(String maBacSi) {
        this.maBacSi = maBacSi;
    }

    public String getTenBacSi() {
        return tenBacSi;
    }

    public void setTenBacSi(String tenBacSi) {
        this.tenBacSi = tenBacSi;
    }

    public String getNgayKham() {
        return ngayKham;
    }

    public void setNgayKham(String ngayKham) {
        this.ngayKham = ngayKham;
    }

    public String getGioKham() {
        return gioKham;
    }

    public void setGioKham(String gioKham) {
        this.gioKham = gioKham;
    }

    public String getLyDoKham() {
        return lyDoKham;
    }

    public void setLyDoKham(String lyDoKham) {
        this.lyDoKham = lyDoKham;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }

    public String getBenhNhanDisplay() {
        if (maBenhNhan != null && !maBenhNhan.isEmpty()) {
            return tenBenhNhan + " (" + maBenhNhan + ")";
        }
        return tenBenhNhan;
    }

    @Override
    public String toString() {
        return maLichHen + " - " + gioKham + " (" + ngayKham + ")";
    }
}
