package QL_HSBN_Model;

public class Khoa {
    private String maKhoa;
    private String tenKhoa;
    private String viTri;
    private String soDienThoai;
    private String maTruongKhoa;
    private String tenTruongKhoa;
    private String trangThai;
    private String moTa;

    public Khoa() {
    }

    public Khoa(String maKhoa, String tenKhoa, String viTri, String soDienThoai,
                String maTruongKhoa, String tenTruongKhoa, String trangThai, String moTa) {
        this.maKhoa = maKhoa;
        this.tenKhoa = tenKhoa;
        this.viTri = viTri;
        this.soDienThoai = soDienThoai;
        this.maTruongKhoa = maTruongKhoa;
        this.tenTruongKhoa = tenTruongKhoa;
        this.trangThai = trangThai;
        this.moTa = moTa;
    }

    public String getMaKhoa() {
        return maKhoa;
    }

    public void setMaKhoa(String maKhoa) {
        this.maKhoa = maKhoa;
    }

    public String getTenKhoa() {
        return tenKhoa;
    }

    public void setTenKhoa(String tenKhoa) {
        this.tenKhoa = tenKhoa;
    }

    public String getViTri() {
        return viTri;
    }

    public void setViTri(String viTri) {
        this.viTri = viTri;
    }

    public String getSoDienThoai() {
        return soDienThoai;
    }

    public void setSoDienThoai(String soDienThoai) {
        this.soDienThoai = soDienThoai;
    }

    public String getMaTruongKhoa() {
        return maTruongKhoa;
    }

    public void setMaTruongKhoa(String maTruongKhoa) {
        this.maTruongKhoa = maTruongKhoa;
    }

    public String getTenTruongKhoa() {
        return tenTruongKhoa;
    }

    public void setTenTruongKhoa(String tenTruongKhoa) {
        this.tenTruongKhoa = tenTruongKhoa;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }

    public String getMoTa() {
        return moTa;
    }

    public void setMoTa(String moTa) {
        this.moTa = moTa;
    }

    @Override
    public String toString() {
        return tenKhoa != null ? tenKhoa : maKhoa;
    }
}
