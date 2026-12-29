package QL_HSBN_UI;

/**
 * Giao dien XetNghiemPanel - He thong Quan ly Ho so Benh nhan MediCare.
 * Tuong thich 100% voi Apache NetBeans GUI Builder (Matisse).
 */
public class XetNghiemPanel extends javax.swing.JPanel {

    public XetNghiemPanel() {
        initComponents();
        UITheme.styleInputs(this);
        UITheme.styleTable(tblKetQuaXetNghiem);
        UITheme.applyStatusRenderer(tblKetQuaXetNghiem, 5, 8, 9);
        UITheme.setColumnWidths(tblKetQuaXetNghiem, 74, 72, 125, 155, 86, 140, 62, 82, 195, 100);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlThongTinXetNghiem = new javax.swing.JPanel();
        lblPhieuKham = new javax.swing.JLabel();
        cboMaPhieuKham = new javax.swing.JComboBox<>();
        lblThongTinBN = new javax.swing.JLabel();
        txtThongTinBenhNhan = new javax.swing.JTextField();
        lblBacSiChiDinh = new javax.swing.JLabel();
        txtBacSiChiDinh = new javax.swing.JTextField();
        lblMaXetNghiem = new javax.swing.JLabel();
        txtMaXetNghiem = new javax.swing.JTextField();
        lblTenXetNghiem = new javax.swing.JLabel();
        cboTenXetNghiem = new javax.swing.JComboBox<>();
        lblNgayXetNghiem = new javax.swing.JLabel();
        txtNgayXetNghiem = new javax.swing.JTextField();
        lblTrangThai = new javax.swing.JLabel();
        cboTrangThai = new javax.swing.JComboBox<>();
        lblKetQua = new javax.swing.JLabel();
        txtKetQua = new javax.swing.JTextField();
        lblDonViDo = new javax.swing.JLabel();
        txtDonViDo = new javax.swing.JTextField();
        lblChiSoThamChieu = new javax.swing.JLabel();
        txtChiSoThamChieu = new javax.swing.JTextField();
        lblKetLuan = new javax.swing.JLabel();
        txtKetLuan = new javax.swing.JTextField();
        pnlTacVuXetNghiem = new javax.swing.JPanel();
        lblTimKiem = new javax.swing.JLabel();
        txtTimKiem = new javax.swing.JTextField();
        cboLocTrangThai = new javax.swing.JComboBox<>();
        btnTimKiem = new javax.swing.JButton();
        btnThem = new javax.swing.JButton();
        btnCapNhat = new javax.swing.JButton();
        btnXoa = new javax.swing.JButton();
        btnLamMoi = new javax.swing.JButton();
        pnlBangKetQuaXetNghiem = new javax.swing.JPanel();
        scrKetQuaXetNghiem = new javax.swing.JScrollPane();
        tblKetQuaXetNghiem = new javax.swing.JTable();

        setBackground(new java.awt.Color(244, 246, 248));
        setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 12, 10, 12));

        pnlThongTinXetNghiem.setBackground(new java.awt.Color(255, 255, 255));
        pnlThongTinXetNghiem.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), "Thông tin bệnh nhân, phiếu khám & nhập chỉ số phòng xét nghiệm", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 13), new java.awt.Color(23, 107, 103)), javax.swing.BorderFactory.createEmptyBorder(8, 12, 10, 12))); // NOI18N

        lblPhieuKham.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblPhieuKham.setForeground(new java.awt.Color(36, 52, 71));
        lblPhieuKham.setText("<html><nobr>Phiếu khám <font color='#D9534F'>*</font></nobr></html>");

        cboMaPhieuKham.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cboMaPhieuKham.setForeground(new java.awt.Color(36, 52, 71));
        cboMaPhieuKham.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "PK261203 - BN003 Lê Quang Vinh", "PK261201 - BN001 Nguyễn Văn Hải", "PK261202 - BN002 Trần Thị Mai Anh", "PK261204 - BN004 Phạm Hoàng Yến" }));
        cboMaPhieuKham.setPreferredSize(new java.awt.Dimension(160, 30));

        lblThongTinBN.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblThongTinBN.setForeground(new java.awt.Color(36, 52, 71));
        lblThongTinBN.setText("Bệnh nhân:");

        txtThongTinBenhNhan.setEditable(false);
        txtThongTinBenhNhan.setBackground(new java.awt.Color(244, 246, 248));
        txtThongTinBenhNhan.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtThongTinBenhNhan.setForeground(new java.awt.Color(36, 52, 71));
        txtThongTinBenhNhan.setText("Lê Quang Vinh - Nam (08/11/1975)");
        txtThongTinBenhNhan.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtThongTinBenhNhan.setPreferredSize(new java.awt.Dimension(160, 30));

        lblBacSiChiDinh.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblBacSiChiDinh.setForeground(new java.awt.Color(36, 52, 71));
        lblBacSiChiDinh.setText("BS chỉ định:");

        txtBacSiChiDinh.setEditable(false);
        txtBacSiChiDinh.setBackground(new java.awt.Color(244, 246, 248));
        txtBacSiChiDinh.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtBacSiChiDinh.setForeground(new java.awt.Color(36, 52, 71));
        txtBacSiChiDinh.setText("BS.CKII Lê Hoàng Nam - Khoa Nội TH");
        txtBacSiChiDinh.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtBacSiChiDinh.setPreferredSize(new java.awt.Dimension(160, 30));

        lblMaXetNghiem.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblMaXetNghiem.setForeground(new java.awt.Color(36, 52, 71));
        lblMaXetNghiem.setText("<html><nobr>Mã XN <font color='#D9534F'>*</font></nobr></html>");

        txtMaXetNghiem.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtMaXetNghiem.setForeground(new java.awt.Color(36, 52, 71));
        txtMaXetNghiem.setText("XN261205");
        txtMaXetNghiem.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtMaXetNghiem.setPreferredSize(new java.awt.Dimension(160, 30));

        lblTenXetNghiem.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblTenXetNghiem.setForeground(new java.awt.Color(36, 52, 71));
        lblTenXetNghiem.setText("<html><nobr>Tên xét nghiệm <font color='#D9534F'>*</font></nobr></html>");

        cboTenXetNghiem.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cboTenXetNghiem.setForeground(new java.awt.Color(36, 52, 71));
        cboTenXetNghiem.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Định lượng Glucose máu lúc đói", "Chỉ số HbA1c máu", "Tổng phân tích tế bào máu (CBC)", "Cholesterol toàn phần", "Định lượng Acid Uric máu", "Men gan AST (GOT) / ALT (GPT)", "Định lượng Creatinin huyết thanh" }));
        cboTenXetNghiem.setPreferredSize(new java.awt.Dimension(160, 30));

        lblNgayXetNghiem.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblNgayXetNghiem.setForeground(new java.awt.Color(36, 52, 71));
        lblNgayXetNghiem.setText("<html><nobr>Ngày XN <font color='#D9534F'>*</font></nobr></html>");

        txtNgayXetNghiem.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtNgayXetNghiem.setForeground(new java.awt.Color(36, 52, 71));
        txtNgayXetNghiem.setText("18/12/2026");
        txtNgayXetNghiem.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtNgayXetNghiem.setPreferredSize(new java.awt.Dimension(160, 30));

        lblTrangThai.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblTrangThai.setForeground(new java.awt.Color(36, 52, 71));
        lblTrangThai.setText("Trạng thái");

        cboTrangThai.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cboTrangThai.setForeground(new java.awt.Color(36, 52, 71));
        cboTrangThai.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Cảnh báo bất thường", "Đã có kết quả", "Chờ kết quả" }));
        cboTrangThai.setPreferredSize(new java.awt.Dimension(160, 30));

        lblKetQua.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblKetQua.setForeground(new java.awt.Color(36, 52, 71));
        lblKetQua.setText("<html><nobr>Kết quả đo <font color='#D9534F'>*</font></nobr></html>");

        txtKetQua.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtKetQua.setForeground(new java.awt.Color(36, 52, 71));
        txtKetQua.setText("9.8");
        txtKetQua.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtKetQua.setPreferredSize(new java.awt.Dimension(160, 30));

        lblDonViDo.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblDonViDo.setForeground(new java.awt.Color(36, 52, 71));
        lblDonViDo.setText("<html><nobr>Đơn vị đo <font color='#D9534F'>*</font></nobr></html>");

        txtDonViDo.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtDonViDo.setForeground(new java.awt.Color(36, 52, 71));
        txtDonViDo.setText("mmol/L");
        txtDonViDo.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtDonViDo.setPreferredSize(new java.awt.Dimension(160, 30));

        lblChiSoThamChieu.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblChiSoThamChieu.setForeground(new java.awt.Color(36, 52, 71));
        lblChiSoThamChieu.setText("<html><nobr>Chỉ số tham chiếu <font color='#D9534F'>*</font></nobr></html>");

        txtChiSoThamChieu.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtChiSoThamChieu.setForeground(new java.awt.Color(36, 52, 71));
        txtChiSoThamChieu.setText("3.9 - 6.4");
        txtChiSoThamChieu.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtChiSoThamChieu.setPreferredSize(new java.awt.Dimension(160, 30));

        lblKetLuan.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblKetLuan.setForeground(new java.awt.Color(36, 52, 71));
        lblKetLuan.setText("<html><nobr>Kết luận xét nghiệm <font color='#D9534F'>*</font></nobr></html>");

        txtKetLuan.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtKetLuan.setForeground(new java.awt.Color(36, 52, 71));
        txtKetLuan.setText("[CẢNH BÁO] Đường huyết tăng cao bất thường");
        txtKetLuan.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtKetLuan.setPreferredSize(new java.awt.Dimension(160, 30));

        javax.swing.GroupLayout pnlThongTinXetNghiemLayout = new javax.swing.GroupLayout(pnlThongTinXetNghiem);
        pnlThongTinXetNghiem.setLayout(pnlThongTinXetNghiemLayout);
        pnlThongTinXetNghiemLayout.setHorizontalGroup(
            pnlThongTinXetNghiemLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlThongTinXetNghiemLayout.createSequentialGroup()
                .addComponent(lblPhieuKham, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(cboMaPhieuKham, javax.swing.GroupLayout.PREFERRED_SIZE, 235, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(lblThongTinBN)
                .addGap(6, 6, 6)
                .addComponent(txtThongTinBenhNhan, 0, 1, Short.MAX_VALUE)
                .addGap(14, 14, 14)
                .addComponent(lblBacSiChiDinh)
                .addGap(6, 6, 6)
                .addComponent(txtBacSiChiDinh, 0, 1, Short.MAX_VALUE))
            .addGroup(pnlThongTinXetNghiemLayout.createSequentialGroup()
                .addComponent(lblMaXetNghiem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(txtMaXetNghiem, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(lblTenXetNghiem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(cboTenXetNghiem, 0, 1, Short.MAX_VALUE)
                .addGap(12, 12, 12)
                .addComponent(lblNgayXetNghiem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(txtNgayXetNghiem, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(lblTrangThai)
                .addGap(6, 6, 6)
                .addComponent(cboTrangThai, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(pnlThongTinXetNghiemLayout.createSequentialGroup()
                .addComponent(lblKetQua, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(txtKetQua, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(lblDonViDo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(txtDonViDo, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(lblChiSoThamChieu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(txtChiSoThamChieu, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(lblKetLuan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(txtKetLuan, 0, 1, Short.MAX_VALUE))
        );
        pnlThongTinXetNghiemLayout.setVerticalGroup(
            pnlThongTinXetNghiemLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlThongTinXetNghiemLayout.createSequentialGroup()
                .addGroup(pnlThongTinXetNghiemLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblPhieuKham, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cboMaPhieuKham, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblThongTinBN)
                    .addComponent(txtThongTinBenhNhan, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblBacSiChiDinh)
                    .addComponent(txtBacSiChiDinh, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(pnlThongTinXetNghiemLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblMaXetNghiem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtMaXetNghiem, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTenXetNghiem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cboTenXetNghiem, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblNgayXetNghiem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNgayXetNghiem, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTrangThai)
                    .addComponent(cboTrangThai, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(pnlThongTinXetNghiemLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblKetQua, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtKetQua, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblDonViDo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtDonViDo, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblChiSoThamChieu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtChiSoThamChieu, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblKetLuan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtKetLuan, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );

        pnlTacVuXetNghiem.setBackground(new java.awt.Color(255, 255, 255));
        pnlTacVuXetNghiem.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(8, 12, 8, 12)));

        lblTimKiem.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblTimKiem.setForeground(new java.awt.Color(36, 52, 71));
        lblTimKiem.setText("Tìm kiếm:");

        txtTimKiem.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtTimKiem.setForeground(new java.awt.Color(36, 52, 71));
        txtTimKiem.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtTimKiem.setPreferredSize(new java.awt.Dimension(180, 30));

        cboLocTrangThai.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cboLocTrangThai.setForeground(new java.awt.Color(36, 52, 71));
        cboLocTrangThai.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tất cả kết quả", "Cảnh báo bất thường", "Bình thường", "Chờ kết quả" }));
        cboLocTrangThai.setPreferredSize(new java.awt.Dimension(170, 30));

        btnTimKiem.setBackground(new java.awt.Color(23, 107, 103));
        btnTimKiem.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnTimKiem.setForeground(new java.awt.Color(255, 255, 255));
        btnTimKiem.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/search.png"))); // NOI18N
        btnTimKiem.setText("Lọc");
        btnTimKiem.setBorder(javax.swing.BorderFactory.createEmptyBorder(6, 12, 6, 12));
        btnTimKiem.setFocusPainted(false);
        btnTimKiem.setIconTextGap(6);

        btnThem.setBackground(new java.awt.Color(33, 140, 116));
        btnThem.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnThem.setForeground(new java.awt.Color(255, 255, 255));
        btnThem.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/add.png"))); // NOI18N
        btnThem.setText("Thêm");
        btnThem.setBorder(javax.swing.BorderFactory.createEmptyBorder(6, 12, 6, 12));
        btnThem.setFocusPainted(false);
        btnThem.setIconTextGap(6);

        btnCapNhat.setBackground(new java.awt.Color(52, 120, 184));
        btnCapNhat.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnCapNhat.setForeground(new java.awt.Color(255, 255, 255));
        btnCapNhat.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/edit.png"))); // NOI18N
        btnCapNhat.setText("Cập nhật");
        btnCapNhat.setBorder(javax.swing.BorderFactory.createEmptyBorder(6, 12, 6, 12));
        btnCapNhat.setFocusPainted(false);
        btnCapNhat.setIconTextGap(6);

        btnXoa.setBackground(new java.awt.Color(217, 83, 79));
        btnXoa.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnXoa.setForeground(new java.awt.Color(255, 255, 255));
        btnXoa.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/delete.png"))); // NOI18N
        btnXoa.setText("Xóa");
        btnXoa.setBorder(javax.swing.BorderFactory.createEmptyBorder(6, 12, 6, 12));
        btnXoa.setFocusPainted(false);
        btnXoa.setIconTextGap(6);

        btnLamMoi.setBackground(new java.awt.Color(100, 116, 139));
        btnLamMoi.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnLamMoi.setForeground(new java.awt.Color(255, 255, 255));
        btnLamMoi.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/refresh.png"))); // NOI18N
        btnLamMoi.setText("Làm mới");
        btnLamMoi.setBorder(javax.swing.BorderFactory.createEmptyBorder(6, 12, 6, 12));
        btnLamMoi.setFocusPainted(false);
        btnLamMoi.setIconTextGap(6);

        javax.swing.GroupLayout pnlTacVuXetNghiemLayout = new javax.swing.GroupLayout(pnlTacVuXetNghiem);
        pnlTacVuXetNghiem.setLayout(pnlTacVuXetNghiemLayout);
        pnlTacVuXetNghiemLayout.setHorizontalGroup(
            pnlTacVuXetNghiemLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTacVuXetNghiemLayout.createSequentialGroup()
                .addComponent(lblTimKiem)
                .addGap(6, 6, 6)
                .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(cboLocTrangThai, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(btnTimKiem)
                .addGap(0, 137, Short.MAX_VALUE)
                .addComponent(btnThem)
                .addGap(6, 6, 6)
                .addComponent(btnCapNhat)
                .addGap(6, 6, 6)
                .addComponent(btnXoa)
                .addGap(6, 6, 6)
                .addComponent(btnLamMoi)
                .addGap(115, 115, 115))
        );
        pnlTacVuXetNghiemLayout.setVerticalGroup(
            pnlTacVuXetNghiemLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
            .addComponent(lblTimKiem)
            .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(cboLocTrangThai, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(btnTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(btnThem, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(btnCapNhat, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(btnXoa, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(btnLamMoi, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pnlBangKetQuaXetNghiem.setBackground(new java.awt.Color(255, 255, 255));
        pnlBangKetQuaXetNghiem.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), "Bảng tổng hợp kết quả phòng xét nghiệm (Đánh dấu đỏ các chỉ số bất thường)", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 13), new java.awt.Color(23, 107, 103)), javax.swing.BorderFactory.createEmptyBorder(6, 10, 10, 10))); // NOI18N
        pnlBangKetQuaXetNghiem.setLayout(new java.awt.BorderLayout());

        scrKetQuaXetNghiem.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)));

        tblKetQuaXetNghiem.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        tblKetQuaXetNghiem.setForeground(new java.awt.Color(36, 52, 71));
        tblKetQuaXetNghiem.setFillsViewportHeight(true);
        tblKetQuaXetNghiem.setGridColor(new java.awt.Color(213, 223, 229));
        tblKetQuaXetNghiem.setRowHeight(28);
        tblKetQuaXetNghiem.setSelectionBackground(new java.awt.Color(220, 239, 235));
        tblKetQuaXetNghiem.setSelectionForeground(new java.awt.Color(36, 52, 71));
        tblKetQuaXetNghiem.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"XN261205", "PK261203", "Lê Quang Vinh", "Glucose máu lúc đói", "18/12/2026", "9.8 (Cao - Bất thường)", "mmol/L", "3.9 - 6.4", "[CẢNH BÁO] Tăng đường huyết cao", "Bất thường"},
                {"XN261206", "PK261203", "Lê Quang Vinh", "Chỉ số HbA1c", "18/12/2026", "8.2 (Cao - Bất thường)", "%", "4.0 - 6.0", "[CẢNH BÁO] Kiểm soát đường kém", "Bất thường"},
                {"XN261201", "PK261201", "Nguyễn Văn Hải", "Cholesterol toàn phần", "18/12/2026", "5.9 (Bất thường)", "mmol/L", "3.9 - 5.2", "[CẢNH BÁO] Rối loạn mỡ máu", "Bất thường"},
                {"XN261202", "PK261201", "Nguyễn Văn Hải", "Creatinin huyết thanh", "18/12/2026", "88", "µmol/L", "62 - 106", "Bình thường", "Đã có kết quả"},
                {"XN261207", "PK261204", "Phạm Hoàng Yến", "Số lượng Bạch cầu (WBC)", "18/12/2026", "14.6 (Cao - Bất thường)", "G/L", "4.0 - 10.0", "[CẢNH BÁO] Nghi nhiễm khuẩn cấp", "Bất thường"},
                {"XN261208", "PK261202", "Trần Thị Mai Anh", "Test vi khuẩn H.Pylori", "18/12/2026", "Âm tính", "Định tính", "Âm tính", "Bình thường", "Đã có kết quả"},
                {"XN261209", "PK261206", "Hoàng Minh Đức", "Men gan ALT (GPT)", "18/12/2026", "31", "U/L", "< 40", "Bình thường", "Đã có kết quả"},
                {"XN261210", "PK261205", "Vũ Đình Trọng", "Troponin T siêu nhạy", "18/12/2026", "Đang phân tích", "ng/L", "< 14", "Chờ máy sinh hóa trả KQ", "Chờ kết quả"}
            },
            new String [] {
                "Mã XN", "Mã PK", "Bệnh nhân", "Tên xét nghiệm", "Ngày XN", "Kết quả", "Đơn vị", "Tham chiếu", "Kết luận & Cảnh báo", "Trạng thái"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrKetQuaXetNghiem.setViewportView(tblKetQuaXetNghiem);

        pnlBangKetQuaXetNghiem.add(scrKetQuaXetNghiem);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlThongTinXetNghiem, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(pnlTacVuXetNghiem, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(pnlBangKetQuaXetNghiem, 0, 1137, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlThongTinXetNghiem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(pnlTacVuXetNghiem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(pnlBangKetQuaXetNghiem, 0, 453, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCapNhat;
    private javax.swing.JButton btnLamMoi;
    private javax.swing.JButton btnThem;
    private javax.swing.JButton btnTimKiem;
    private javax.swing.JButton btnXoa;
    private javax.swing.JComboBox<String> cboLocTrangThai;
    private javax.swing.JComboBox<String> cboMaPhieuKham;
    private javax.swing.JComboBox<String> cboTenXetNghiem;
    private javax.swing.JComboBox<String> cboTrangThai;
    private javax.swing.JLabel lblBacSiChiDinh;
    private javax.swing.JLabel lblChiSoThamChieu;
    private javax.swing.JLabel lblDonViDo;
    private javax.swing.JLabel lblKetLuan;
    private javax.swing.JLabel lblKetQua;
    private javax.swing.JLabel lblMaXetNghiem;
    private javax.swing.JLabel lblNgayXetNghiem;
    private javax.swing.JLabel lblPhieuKham;
    private javax.swing.JLabel lblTenXetNghiem;
    private javax.swing.JLabel lblThongTinBN;
    private javax.swing.JLabel lblTimKiem;
    private javax.swing.JLabel lblTrangThai;
    private javax.swing.JPanel pnlBangKetQuaXetNghiem;
    private javax.swing.JPanel pnlTacVuXetNghiem;
    private javax.swing.JPanel pnlThongTinXetNghiem;
    private javax.swing.JScrollPane scrKetQuaXetNghiem;
    private javax.swing.JTable tblKetQuaXetNghiem;
    private javax.swing.JTextField txtBacSiChiDinh;
    private javax.swing.JTextField txtChiSoThamChieu;
    private javax.swing.JTextField txtDonViDo;
    private javax.swing.JTextField txtKetLuan;
    private javax.swing.JTextField txtKetQua;
    private javax.swing.JTextField txtMaXetNghiem;
    private javax.swing.JTextField txtNgayXetNghiem;
    private javax.swing.JTextField txtThongTinBenhNhan;
    private javax.swing.JTextField txtTimKiem;
    // End of variables declaration//GEN-END:variables
}
