package QL_HSBN_Model;

/**
 * Model PhieuKham - Dai dien cho mot phieu tiep nhan kham benh.
 */
public class PhieuKham {

    private String maPhieuKham;
    private String maLichHen;
    private String maBenhNhan;
    private String tenBenhNhan;
    private String maBacSi;
    private String tenBacSi;
    private String ngayKham;
    private double chieuCao;
    private double canNang;
    private String huyetAp;
    private String nhietDo;
    private String trieuChung;
    private String trangThai;

    public PhieuKham() {
    }

    public PhieuKham(String maPhieuKham, String maLichHen, String maBenhNhan,
            String tenBenhNhan, String maBacSi, String tenBacSi, String ngayKham,
            double chieuCao, double canNang, String huyetAp, String nhietDo,
            String trieuChung, String trangThai) {
        this.maPhieuKham = maPhieuKham;
        this.maLichHen = maLichHen;
        this.maBenhNhan = maBenhNhan;
        this.tenBenhNhan = tenBenhNhan;
        this.maBacSi = maBacSi;
        this.tenBacSi = tenBacSi;
        this.ngayKham = ngayKham;
        this.chieuCao = chieuCao;
        this.canNang = canNang;
        this.huyetAp = huyetAp;
        this.nhietDo = nhietDo;
        this.trieuChung = trieuChung;
        this.trangThai = trangThai;
    }

    public String getMaPhieuKham() {
        return maPhieuKham;
    }

    public void setMaPhieuKham(String maPhieuKham) {
        this.maPhieuKham = maPhieuKham;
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

    public double getChieuCao() {
        return chieuCao;
    }

    public void setChieuCao(double chieuCao) {
        this.chieuCao = chieuCao;
    }

    public double getCanNang() {
        return canNang;
    }

    public void setCanNang(double canNang) {
        this.canNang = canNang;
    }

    public String getHuyetAp() {
        return huyetAp;
    }

    public void setHuyetAp(String huyetAp) {
        this.huyetAp = huyetAp;
    }

    public String getNhietDo() {
        return nhietDo;
    }

    public void setNhietDo(String nhietDo) {
        this.nhietDo = nhietDo;
    }

    public String getTrieuChung() {
        return trieuChung;
    }

    public void setTrieuChung(String trieuChung) {
        this.trieuChung = trieuChung;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }

    public String getCaoNangDisplay() {
        String cao = (chieuCao == (long) chieuCao) ? String.valueOf((long) chieuCao) : String.valueOf(chieuCao);
        return cao + "cm / " + canNang + "kg";
    }

    @Override
    public String toString() {
        return maPhieuKham + " - " + tenBenhNhan;
    }
}
