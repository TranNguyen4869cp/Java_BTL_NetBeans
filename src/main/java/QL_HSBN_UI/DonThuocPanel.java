package QL_HSBN_UI;

public class DonThuocPanel extends javax.swing.JPanel {

    public DonThuocPanel() {
        initComponents();
        UITheme.styleInputs(this);
        UITheme.styleTable(tblChiTietDonThuoc);
        UITheme.setColumnWidths(tblChiTietDonThuoc, 42, 72, 175, 55, 72, 92, 195, 145, 98, 115);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlThongTinChungDon = new javax.swing.JPanel();
        lblMaDonThuoc = new javax.swing.JLabel();
        txtMaDonThuoc = new javax.swing.JTextField();
        lblMaBenhAn = new javax.swing.JLabel();
        cboMaBenhAn = new javax.swing.JComboBox<>();
        lblNgayKeDon = new javax.swing.JLabel();
        txtNgayKeDon = new javax.swing.JTextField();
        lblBacSiKeDon = new javax.swing.JLabel();
        cboBacSiKeDon = new javax.swing.JComboBox<>();
        lblThongTinBenhNhan = new javax.swing.JLabel();
        txtThongTinBenhNhan = new javax.swing.JTextField();
        pnlChonVaKeThuoc = new javax.swing.JPanel();
        lblTimThuoc = new javax.swing.JLabel();
        txtTimKiemThuoc = new javax.swing.JTextField();
        cboLocNhomThuoc = new javax.swing.JComboBox<>();
        lblChonThuoc = new javax.swing.JLabel();
        cboChonThuoc = new javax.swing.JComboBox<>();
        lblSoLuong = new javax.swing.JLabel();
        spnSoLuong = new javax.swing.JSpinner();
        lblSoNgayUong = new javax.swing.JLabel();
        spnSoNgayUong = new javax.swing.JSpinner();
        lblLieuDung = new javax.swing.JLabel();
        txtLieuDung = new javax.swing.JTextField();
        lblCachSuDung = new javax.swing.JLabel();
        cboCachSuDung = new javax.swing.JComboBox<>();
        btnThemThuocVaoDon = new javax.swing.JButton();
        btnSuaThuoc = new javax.swing.JButton();
        btnXoaThuocKhoiDon = new javax.swing.JButton();
        pnlBangThuocDaKe = new javax.swing.JPanel();
        scrChiTietDonThuoc = new javax.swing.JScrollPane();
        tblChiTietDonThuoc = new javax.swing.JTable();
        pnlTacVuVaTongTien = new javax.swing.JPanel();
        btnTaoDon = new javax.swing.JButton();
        btnCapNhatDon = new javax.swing.JButton();
        btnXoaDon = new javax.swing.JButton();
        btnLamMoi = new javax.swing.JButton();
        btnXemDanhSachDon = new javax.swing.JButton();
        lblNhanTongTien = new javax.swing.JLabel();
        lblTongTien = new javax.swing.JLabel();

        setBackground(new java.awt.Color(244, 246, 248));
        setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 12, 10, 12));

        pnlThongTinChungDon.setBackground(new java.awt.Color(255, 255, 255));
        pnlThongTinChungDon.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), "Thông tin hành chính đơn thuốc, bệnh nhân & bác sĩ kê đơn", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 13), new java.awt.Color(23, 107, 103)), javax.swing.BorderFactory.createEmptyBorder(8, 12, 8, 12))); // NOI18N

        lblMaDonThuoc.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblMaDonThuoc.setForeground(new java.awt.Color(36, 52, 71));
        lblMaDonThuoc.setText("<html><nobr>Mã đơn thuốc <font color='#D9534F'>*</font></nobr></html>");

        txtMaDonThuoc.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtMaDonThuoc.setForeground(new java.awt.Color(36, 52, 71));
        txtMaDonThuoc.setText("DT261201");
        txtMaDonThuoc.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtMaDonThuoc.setPreferredSize(new java.awt.Dimension(160, 30));

        lblMaBenhAn.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblMaBenhAn.setForeground(new java.awt.Color(36, 52, 71));
        lblMaBenhAn.setText("<html><nobr>Mã bệnh án <font color='#D9534F'>*</font></nobr></html>");

        cboMaBenhAn.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cboMaBenhAn.setForeground(new java.awt.Color(36, 52, 71));
        cboMaBenhAn.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "BA261201 - BN001 Nguyễn Văn Hải", "BA261202 - BN002 Trần Thị Mai Anh", "BA261203 - BN003 Lê Quang Vinh" }));
        cboMaBenhAn.setPreferredSize(new java.awt.Dimension(160, 30));

        lblNgayKeDon.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblNgayKeDon.setForeground(new java.awt.Color(36, 52, 71));
        lblNgayKeDon.setText("<html><nobr>Ngày kê đơn <font color='#D9534F'>*</font></nobr></html>");

        txtNgayKeDon.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtNgayKeDon.setForeground(new java.awt.Color(36, 52, 71));
        txtNgayKeDon.setText("18/12/2026");
        txtNgayKeDon.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtNgayKeDon.setPreferredSize(new java.awt.Dimension(160, 30));

        lblBacSiKeDon.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblBacSiKeDon.setForeground(new java.awt.Color(36, 52, 71));
        lblBacSiKeDon.setText("<html><nobr>Bác sĩ kê đơn <font color='#D9534F'>*</font></nobr></html>");

        cboBacSiKeDon.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cboBacSiKeDon.setForeground(new java.awt.Color(36, 52, 71));
        cboBacSiKeDon.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "BS.CKII Trần Quốc Tuấn - Khoa Tim mạch", "BS.CKII Lê Hoàng Nam - Khoa Nội TH", "TS.BS Phạm Thu Hương - Khoa Nhi" }));
        cboBacSiKeDon.setPreferredSize(new java.awt.Dimension(160, 30));

        lblThongTinBenhNhan.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblThongTinBenhNhan.setForeground(new java.awt.Color(36, 52, 71));
        lblThongTinBenhNhan.setText("Bệnh nhân:");

        txtThongTinBenhNhan.setEditable(false);
        txtThongTinBenhNhan.setBackground(new java.awt.Color(244, 246, 248));
        txtThongTinBenhNhan.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtThongTinBenhNhan.setForeground(new java.awt.Color(36, 52, 71));
        txtThongTinBenhNhan.setText("Nguyễn Văn Hải (Nam, 1986) - Chẩn đoán: Tăng huyết áp độ 1 (Dị ứng Penicillin)");
        txtThongTinBenhNhan.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtThongTinBenhNhan.setPreferredSize(new java.awt.Dimension(160, 30));

        javax.swing.GroupLayout pnlThongTinChungDonLayout = new javax.swing.GroupLayout(pnlThongTinChungDon);
        pnlThongTinChungDon.setLayout(pnlThongTinChungDonLayout);
        pnlThongTinChungDonLayout.setHorizontalGroup(
            pnlThongTinChungDonLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlThongTinChungDonLayout.createSequentialGroup()
                .addComponent(lblMaDonThuoc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(txtMaDonThuoc, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16)
                .addComponent(lblMaBenhAn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(cboMaBenhAn, 0, 1, Short.MAX_VALUE)
                .addGap(16, 16, 16)
                .addComponent(lblNgayKeDon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(txtNgayKeDon, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16)
                .addComponent(lblBacSiKeDon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(cboBacSiKeDon, 0, 1, Short.MAX_VALUE))
            .addGroup(pnlThongTinChungDonLayout.createSequentialGroup()
                .addComponent(lblThongTinBenhNhan)
                .addGap(18, 18, 18)
                .addComponent(txtThongTinBenhNhan, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlThongTinChungDonLayout.setVerticalGroup(
            pnlThongTinChungDonLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlThongTinChungDonLayout.createSequentialGroup()
                .addGroup(pnlThongTinChungDonLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblMaDonThuoc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtMaDonThuoc, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblMaBenhAn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cboMaBenhAn, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblNgayKeDon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNgayKeDon, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblBacSiKeDon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cboBacSiKeDon, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(pnlThongTinChungDonLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblThongTinBenhNhan)
                    .addComponent(txtThongTinBenhNhan, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );

        pnlChonVaKeThuoc.setBackground(new java.awt.Color(255, 255, 255));
        pnlChonVaKeThuoc.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), "Tìm kiếm, lựa chọn thuốc & chỉ định liều dùng", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 13), new java.awt.Color(23, 107, 103)), javax.swing.BorderFactory.createEmptyBorder(8, 12, 8, 12))); // NOI18N

        lblTimThuoc.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblTimThuoc.setForeground(new java.awt.Color(36, 52, 71));
        lblTimThuoc.setText("Tìm thuốc:");

        txtTimKiemThuoc.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtTimKiemThuoc.setForeground(new java.awt.Color(36, 52, 71));
        txtTimKiemThuoc.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtTimKiemThuoc.setPreferredSize(new java.awt.Dimension(155, 30));

        cboLocNhomThuoc.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cboLocNhomThuoc.setForeground(new java.awt.Color(36, 52, 71));
        cboLocNhomThuoc.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tất cả nhóm thuốc", "Tim mạch - Huyết áp", "Tiêu hóa - Dạ dày", "Giảm đau - Hạ sốt", "Vitamin & Khoáng chất" }));
        cboLocNhomThuoc.setPreferredSize(new java.awt.Dimension(165, 30));

        lblChonThuoc.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblChonThuoc.setForeground(new java.awt.Color(36, 52, 71));
        lblChonThuoc.setText("<html><nobr>Chọn thuốc <font color='#D9534F'>*</font></nobr></html>");

        cboChonThuoc.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cboChonThuoc.setForeground(new java.awt.Color(36, 52, 71));
        cboChonThuoc.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "TH001 - Amlodipin Stada 5mg (Viên) - Giá: 2.500 VNĐ | Tồn: 450", "TH002 - Losartan Kali 50mg (Viên) - Giá: 4.200 VNĐ | Tồn: 380", "TH004 - Atorvastatin 10mg (Viên) - Giá: 5.500 VNĐ | Tồn: 520", "TH008 - Magnesi Vitamin B6 (Viên) - Giá: 1.800 VNĐ | Tồn: 890" }));
        cboChonThuoc.setPreferredSize(new java.awt.Dimension(160, 30));

        lblSoLuong.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblSoLuong.setForeground(new java.awt.Color(36, 52, 71));
        lblSoLuong.setText("<html><nobr>Số lượng <font color='#D9534F'>*</font></nobr></html>");

        spnSoLuong.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        spnSoLuong.setModel(new javax.swing.SpinnerNumberModel(30, 1, null, 1));
        spnSoLuong.setPreferredSize(new java.awt.Dimension(75, 30));

        lblSoNgayUong.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblSoNgayUong.setForeground(new java.awt.Color(36, 52, 71));
        lblSoNgayUong.setText("<html><nobr>Số ngày <font color='#D9534F'>*</font></nobr></html>");

        spnSoNgayUong.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        spnSoNgayUong.setModel(new javax.swing.SpinnerNumberModel(30, 1, null, 1));
        spnSoNgayUong.setPreferredSize(new java.awt.Dimension(75, 30));

        lblLieuDung.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblLieuDung.setForeground(new java.awt.Color(36, 52, 71));
        lblLieuDung.setText("<html><nobr>Liều dùng <font color='#D9534F'>*</font></nobr></html>");

        txtLieuDung.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtLieuDung.setForeground(new java.awt.Color(36, 52, 71));
        txtLieuDung.setText("Ngày 1 lần, mỗi lần 1 viên sáng");
        txtLieuDung.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtLieuDung.setPreferredSize(new java.awt.Dimension(160, 30));

        lblCachSuDung.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblCachSuDung.setForeground(new java.awt.Color(36, 52, 71));
        lblCachSuDung.setText("Cách dùng");

        cboCachSuDung.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cboCachSuDung.setForeground(new java.awt.Color(36, 52, 71));
        cboCachSuDung.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Uống sau ăn sáng", "Uống sau ăn tối", "Uống trước ăn 30 phút", "Hòa tan với nước" }));
        cboCachSuDung.setPreferredSize(new java.awt.Dimension(160, 30));

        btnThemThuocVaoDon.setBackground(new java.awt.Color(33, 140, 116));
        btnThemThuocVaoDon.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnThemThuocVaoDon.setForeground(new java.awt.Color(255, 255, 255));
        btnThemThuocVaoDon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/add.png"))); // NOI18N
        btnThemThuocVaoDon.setText("Thêm thuốc vào đơn");
        btnThemThuocVaoDon.setBorder(javax.swing.BorderFactory.createEmptyBorder(6, 12, 6, 12));
        btnThemThuocVaoDon.setFocusPainted(false);
        btnThemThuocVaoDon.setIconTextGap(6);

        btnSuaThuoc.setBackground(new java.awt.Color(52, 120, 184));
        btnSuaThuoc.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnSuaThuoc.setForeground(new java.awt.Color(255, 255, 255));
        btnSuaThuoc.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/edit.png"))); // NOI18N
        btnSuaThuoc.setText("Sửa thuốc");
        btnSuaThuoc.setBorder(javax.swing.BorderFactory.createEmptyBorder(6, 12, 6, 12));
        btnSuaThuoc.setFocusPainted(false);
        btnSuaThuoc.setIconTextGap(6);

        btnXoaThuocKhoiDon.setBackground(new java.awt.Color(217, 83, 79));
        btnXoaThuocKhoiDon.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnXoaThuocKhoiDon.setForeground(new java.awt.Color(255, 255, 255));
        btnXoaThuocKhoiDon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/delete.png"))); // NOI18N
        btnXoaThuocKhoiDon.setText("Xóa thuốc khỏi đơn");
        btnXoaThuocKhoiDon.setBorder(javax.swing.BorderFactory.createEmptyBorder(6, 12, 6, 12));
        btnXoaThuocKhoiDon.setFocusPainted(false);
        btnXoaThuocKhoiDon.setIconTextGap(6);

        javax.swing.GroupLayout pnlChonVaKeThuocLayout = new javax.swing.GroupLayout(pnlChonVaKeThuoc);
        pnlChonVaKeThuoc.setLayout(pnlChonVaKeThuocLayout);
        pnlChonVaKeThuocLayout.setHorizontalGroup(
            pnlChonVaKeThuocLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlChonVaKeThuocLayout.createSequentialGroup()
                .addComponent(lblTimThuoc)
                .addGap(6, 6, 6)
                .addComponent(txtTimKiemThuoc, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(cboLocNhomThuoc, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(lblChonThuoc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(cboChonThuoc, 0, 1, Short.MAX_VALUE))
            .addGroup(pnlChonVaKeThuocLayout.createSequentialGroup()
                .addComponent(lblSoLuong, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(spnSoLuong, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(lblSoNgayUong, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(spnSoNgayUong, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(lblLieuDung, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(txtLieuDung, 0, 1, Short.MAX_VALUE)
                .addGap(12, 12, 12)
                .addComponent(lblCachSuDung)
                .addGap(6, 6, 6)
                .addComponent(cboCachSuDung, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(pnlChonVaKeThuocLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(btnThemThuocVaoDon)
                .addGap(8, 8, 8)
                .addComponent(btnSuaThuoc)
                .addGap(8, 8, 8)
                .addComponent(btnXoaThuocKhoiDon))
        );
        pnlChonVaKeThuocLayout.setVerticalGroup(
            pnlChonVaKeThuocLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlChonVaKeThuocLayout.createSequentialGroup()
                .addGroup(pnlChonVaKeThuocLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTimThuoc)
                    .addComponent(txtTimKiemThuoc, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cboLocNhomThuoc, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblChonThuoc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cboChonThuoc, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(pnlChonVaKeThuocLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblSoLuong, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(spnSoLuong, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblSoNgayUong, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(spnSoNgayUong, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblLieuDung, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtLieuDung, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblCachSuDung)
                    .addComponent(cboCachSuDung, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(pnlChonVaKeThuocLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnThemThuocVaoDon, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSuaThuoc, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnXoaThuocKhoiDon, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );

        pnlBangThuocDaKe.setBackground(new java.awt.Color(255, 255, 255));
        pnlBangThuocDaKe.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), "Chi tiết danh mục các thuốc đã kê trong đơn", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 13), new java.awt.Color(23, 107, 103)), javax.swing.BorderFactory.createEmptyBorder(6, 10, 8, 10))); // NOI18N
        pnlBangThuocDaKe.setLayout(new java.awt.BorderLayout());

        scrChiTietDonThuoc.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)));

        tblChiTietDonThuoc.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        tblChiTietDonThuoc.setForeground(new java.awt.Color(36, 52, 71));
        tblChiTietDonThuoc.setFillsViewportHeight(true);
        tblChiTietDonThuoc.setGridColor(new java.awt.Color(213, 223, 229));
        tblChiTietDonThuoc.setRowHeight(28);
        tblChiTietDonThuoc.setSelectionBackground(new java.awt.Color(220, 239, 235));
        tblChiTietDonThuoc.setSelectionForeground(new java.awt.Color(36, 52, 71));
        tblChiTietDonThuoc.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"1", "TH001", "Amlodipin Stada 5mg", "Viên", "30", "30 ngày", "Ngày 1 lần, mỗi lần 1 viên", "Uống sau ăn sáng", "2.500", "75.000"},
                {"2", "TH002", "Losartan Kali 50mg", "Viên", "30", "30 ngày", "Ngày 1 lần, mỗi lần 1 viên", "Uống sau ăn sáng", "4.200", "126.000"},
                {"3", "TH004", "Atorvastatin 10mg", "Viên", "30", "30 ngày", "Ngày 1 lần, mỗi lần 1 viên", "Uống sau ăn tối", "5.500", "165.000"},
                {"4", "TH008", "Magnesi - Vitamin B6", "Viên", "60", "30 ngày", "Ngày 2 lần, mỗi lần 1 viên", "Uống sau ăn sáng - tối", "1.800", "108.000"}
            },
            new String [] {
                "STT", "Mã thuốc", "Tên thuốc & Hàm lượng", "ĐVT", "Số lượng", "Số ngày uống", "Liều dùng", "Cách sử dụng", "Đơn giá (VNĐ)", "Thành tiền (VNĐ)"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrChiTietDonThuoc.setViewportView(tblChiTietDonThuoc);

        pnlBangThuocDaKe.add(scrChiTietDonThuoc);

        pnlTacVuVaTongTien.setBackground(new java.awt.Color(255, 255, 255));
        pnlTacVuVaTongTien.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(8, 12, 8, 16)));

        btnTaoDon.setBackground(new java.awt.Color(33, 140, 116));
        btnTaoDon.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnTaoDon.setForeground(new java.awt.Color(255, 255, 255));
        btnTaoDon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/add.png"))); // NOI18N
        btnTaoDon.setText("Tạo đơn");
        btnTaoDon.setBorder(javax.swing.BorderFactory.createEmptyBorder(6, 12, 6, 12));
        btnTaoDon.setFocusPainted(false);
        btnTaoDon.setIconTextGap(6);

        btnCapNhatDon.setBackground(new java.awt.Color(52, 120, 184));
        btnCapNhatDon.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnCapNhatDon.setForeground(new java.awt.Color(255, 255, 255));
        btnCapNhatDon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/edit.png"))); // NOI18N
        btnCapNhatDon.setText("Cập nhật đơn");
        btnCapNhatDon.setBorder(javax.swing.BorderFactory.createEmptyBorder(6, 12, 6, 12));
        btnCapNhatDon.setFocusPainted(false);
        btnCapNhatDon.setIconTextGap(6);

        btnXoaDon.setBackground(new java.awt.Color(217, 83, 79));
        btnXoaDon.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnXoaDon.setForeground(new java.awt.Color(255, 255, 255));
        btnXoaDon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/delete.png"))); // NOI18N
        btnXoaDon.setText("Xóa đơn");
        btnXoaDon.setBorder(javax.swing.BorderFactory.createEmptyBorder(6, 12, 6, 12));
        btnXoaDon.setFocusPainted(false);
        btnXoaDon.setIconTextGap(6);

        btnLamMoi.setBackground(new java.awt.Color(100, 116, 139));
        btnLamMoi.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnLamMoi.setForeground(new java.awt.Color(255, 255, 255));
        btnLamMoi.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/refresh.png"))); // NOI18N
        btnLamMoi.setText("Làm mới");
        btnLamMoi.setBorder(javax.swing.BorderFactory.createEmptyBorder(6, 12, 6, 12));
        btnLamMoi.setFocusPainted(false);
        btnLamMoi.setIconTextGap(6);

        btnXemDanhSachDon.setBackground(new java.awt.Color(100, 116, 139));
        btnXemDanhSachDon.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnXemDanhSachDon.setForeground(new java.awt.Color(255, 255, 255));
        btnXemDanhSachDon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/list.png"))); // NOI18N
        btnXemDanhSachDon.setText("Xem danh sách đơn");
        btnXemDanhSachDon.setBorder(javax.swing.BorderFactory.createEmptyBorder(6, 12, 6, 12));
        btnXemDanhSachDon.setFocusPainted(false);
        btnXemDanhSachDon.setIconTextGap(6);

        lblNhanTongTien.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblNhanTongTien.setForeground(new java.awt.Color(36, 52, 71));
        lblNhanTongTien.setText("TỔNG TIỀN ĐƠN THUỐC:");

        lblTongTien.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblTongTien.setForeground(new java.awt.Color(23, 107, 103));
        lblTongTien.setText("474.000 VNĐ");

        javax.swing.GroupLayout pnlTacVuVaTongTienLayout = new javax.swing.GroupLayout(pnlTacVuVaTongTien);
        pnlTacVuVaTongTien.setLayout(pnlTacVuVaTongTienLayout);
        pnlTacVuVaTongTienLayout.setHorizontalGroup(
            pnlTacVuVaTongTienLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTacVuVaTongTienLayout.createSequentialGroup()
                .addComponent(btnTaoDon)
                .addGap(6, 6, 6)
                .addComponent(btnCapNhatDon)
                .addGap(6, 6, 6)
                .addComponent(btnXoaDon)
                .addGap(6, 6, 6)
                .addComponent(btnLamMoi)
                .addGap(138, 138, 138)
                .addComponent(btnXemDanhSachDon)
                .addGap(0, 74, Short.MAX_VALUE)
                .addComponent(lblNhanTongTien)
                .addGap(10, 10, 10)
                .addComponent(lblTongTien))
        );
        pnlTacVuVaTongTienLayout.setVerticalGroup(
            pnlTacVuVaTongTienLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
            .addComponent(btnTaoDon, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(btnCapNhatDon, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(btnXoaDon, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(btnLamMoi, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(btnXemDanhSachDon, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(lblNhanTongTien)
            .addComponent(lblTongTien)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlThongTinChungDon, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(pnlChonVaKeThuoc, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(pnlBangThuocDaKe, 0, 1150, Short.MAX_VALUE)
            .addComponent(pnlTacVuVaTongTien, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlThongTinChungDon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(pnlChonVaKeThuoc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(pnlBangThuocDaKe, 0, 353, Short.MAX_VALUE)
                .addGap(8, 8, 8)
                .addComponent(pnlTacVuVaTongTien, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCapNhatDon;
    private javax.swing.JButton btnLamMoi;
    private javax.swing.JButton btnSuaThuoc;
    private javax.swing.JButton btnTaoDon;
    private javax.swing.JButton btnThemThuocVaoDon;
    private javax.swing.JButton btnXemDanhSachDon;
    private javax.swing.JButton btnXoaDon;
    private javax.swing.JButton btnXoaThuocKhoiDon;
    private javax.swing.JComboBox<String> cboBacSiKeDon;
    private javax.swing.JComboBox<String> cboCachSuDung;
    private javax.swing.JComboBox<String> cboChonThuoc;
    private javax.swing.JComboBox<String> cboLocNhomThuoc;
    private javax.swing.JComboBox<String> cboMaBenhAn;
    private javax.swing.JLabel lblBacSiKeDon;
    private javax.swing.JLabel lblCachSuDung;
    private javax.swing.JLabel lblChonThuoc;
    private javax.swing.JLabel lblLieuDung;
    private javax.swing.JLabel lblMaBenhAn;
    private javax.swing.JLabel lblMaDonThuoc;
    private javax.swing.JLabel lblNgayKeDon;
    private javax.swing.JLabel lblNhanTongTien;
    private javax.swing.JLabel lblSoLuong;
    private javax.swing.JLabel lblSoNgayUong;
    private javax.swing.JLabel lblThongTinBenhNhan;
    private javax.swing.JLabel lblTimThuoc;
    private javax.swing.JLabel lblTongTien;
    private javax.swing.JPanel pnlBangThuocDaKe;
    private javax.swing.JPanel pnlChonVaKeThuoc;
    private javax.swing.JPanel pnlTacVuVaTongTien;
    private javax.swing.JPanel pnlThongTinChungDon;
    private javax.swing.JScrollPane scrChiTietDonThuoc;
    private javax.swing.JSpinner spnSoLuong;
    private javax.swing.JSpinner spnSoNgayUong;
    private javax.swing.JTable tblChiTietDonThuoc;
    private javax.swing.JTextField txtLieuDung;
    private javax.swing.JTextField txtMaDonThuoc;
    private javax.swing.JTextField txtNgayKeDon;
    private javax.swing.JTextField txtThongTinBenhNhan;
    private javax.swing.JTextField txtTimKiemThuoc;
    // End of variables declaration//GEN-END:variables
}
