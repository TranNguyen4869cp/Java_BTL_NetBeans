package QL_HSBN_UI;

public class BaoHiemPanel extends javax.swing.JPanel {

    public BaoHiemPanel() {
        initComponents();
        UITheme.styleInputs(this);
        UITheme.styleTable(tblBaoHiem);
        UITheme.applyStatusRenderer(tblBaoHiem, 7);
        UITheme.setColumnWidths(tblBaoHiem, 130, 62, 135, 155, 88, 88, 80, 82);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlThongTinBaoHiem = new javax.swing.JPanel();
        lblMaBaoHiem = new javax.swing.JLabel();
        txtMaBaoHiem = new javax.swing.JTextField();
        lblMaBenhNhan = new javax.swing.JLabel();
        txtMaBenhNhan = new javax.swing.JTextField();
        lblHoTenBenhNhan = new javax.swing.JLabel();
        txtHoTenBenhNhan = new javax.swing.JTextField();
        lblNoiDangKy = new javax.swing.JLabel();
        txtNoiDangKy = new javax.swing.JTextField();
        lblNgayBatDau = new javax.swing.JLabel();
        txtNgayBatDau = new javax.swing.JTextField();
        lblNgayHetHan = new javax.swing.JLabel();
        txtNgayHetHan = new javax.swing.JTextField();
        lblMucHuong = new javax.swing.JLabel();
        cboMucHuong = new javax.swing.JComboBox<>();
        lblTrangThai = new javax.swing.JLabel();
        cboTrangThai = new javax.swing.JComboBox<>();
        btnThem = new javax.swing.JButton();
        btnCapNhat = new javax.swing.JButton();
        btnXoa = new javax.swing.JButton();
        btnLamMoi = new javax.swing.JButton();
        pnlDanhSachBaoHiem = new javax.swing.JPanel();
        lblTimKiem = new javax.swing.JLabel();
        txtTimKiem = new javax.swing.JTextField();
        lblLocTrangThai = new javax.swing.JLabel();
        cboLocTrangThai = new javax.swing.JComboBox<>();
        btnTimKiem = new javax.swing.JButton();
        scrBaoHiem = new javax.swing.JScrollPane();
        tblBaoHiem = new javax.swing.JTable();

        setBackground(new java.awt.Color(244, 246, 248));
        setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 12, 10, 12));

        pnlThongTinBaoHiem.setBackground(new java.awt.Color(255, 255, 255));
        pnlThongTinBaoHiem.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), "Thông tin thẻ Bảo hiểm y tế", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 13), new java.awt.Color(23, 107, 103)), javax.swing.BorderFactory.createEmptyBorder(10, 14, 12, 14))); // NOI18N

        lblMaBaoHiem.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblMaBaoHiem.setForeground(new java.awt.Color(36, 52, 71));
        lblMaBaoHiem.setText("<html><nobr>Mã thẻ bảo hiểm y tế <font color='#D9534F'>*</font></nobr></html>");

        txtMaBaoHiem.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtMaBaoHiem.setForeground(new java.awt.Color(36, 52, 71));
        txtMaBaoHiem.setText("DN4010124859632");
        txtMaBaoHiem.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtMaBaoHiem.setPreferredSize(new java.awt.Dimension(160, 30));

        lblMaBenhNhan.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblMaBenhNhan.setForeground(new java.awt.Color(36, 52, 71));
        lblMaBenhNhan.setText("<html><nobr>Mã bệnh nhân <font color='#D9534F'>*</font></nobr></html>");

        txtMaBenhNhan.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtMaBenhNhan.setForeground(new java.awt.Color(36, 52, 71));
        txtMaBenhNhan.setText("BN001");
        txtMaBenhNhan.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtMaBenhNhan.setPreferredSize(new java.awt.Dimension(160, 30));

        lblHoTenBenhNhan.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblHoTenBenhNhan.setForeground(new java.awt.Color(36, 52, 71));
        lblHoTenBenhNhan.setText("<html><nobr>Họ và tên bệnh nhân <font color='#D9534F'>*</font></nobr></html>");

        txtHoTenBenhNhan.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtHoTenBenhNhan.setForeground(new java.awt.Color(36, 52, 71));
        txtHoTenBenhNhan.setText("Nguyễn Văn Hải");
        txtHoTenBenhNhan.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtHoTenBenhNhan.setPreferredSize(new java.awt.Dimension(160, 30));

        lblNoiDangKy.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblNoiDangKy.setForeground(new java.awt.Color(36, 52, 71));
        lblNoiDangKy.setText("<html><nobr>Nơi đăng ký KCB ban đầu <font color='#D9534F'>*</font></nobr></html>");

        txtNoiDangKy.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtNoiDangKy.setForeground(new java.awt.Color(36, 52, 71));
        txtNoiDangKy.setText("Bệnh viện Bạch Mai - Mã 01002");
        txtNoiDangKy.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtNoiDangKy.setPreferredSize(new java.awt.Dimension(160, 30));

        lblNgayBatDau.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblNgayBatDau.setForeground(new java.awt.Color(36, 52, 71));
        lblNgayBatDau.setText("<html><nobr>Ngày bắt đầu hiệu lực <font color='#D9534F'>*</font></nobr></html>");

        txtNgayBatDau.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtNgayBatDau.setForeground(new java.awt.Color(36, 52, 71));
        txtNgayBatDau.setText("01/01/2026");
        txtNgayBatDau.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtNgayBatDau.setPreferredSize(new java.awt.Dimension(160, 30));

        lblNgayHetHan.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblNgayHetHan.setForeground(new java.awt.Color(36, 52, 71));
        lblNgayHetHan.setText("<html><nobr>Ngày hết hạn <font color='#D9534F'>*</font></nobr></html>");

        txtNgayHetHan.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtNgayHetHan.setForeground(new java.awt.Color(36, 52, 71));
        txtNgayHetHan.setText("31/12/2026");
        txtNgayHetHan.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtNgayHetHan.setPreferredSize(new java.awt.Dimension(160, 30));

        lblMucHuong.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblMucHuong.setForeground(new java.awt.Color(36, 52, 71));
        lblMucHuong.setText("<html><nobr>Mức hưởng BHYT <font color='#D9534F'>*</font></nobr></html>");

        cboMucHuong.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cboMucHuong.setForeground(new java.awt.Color(36, 52, 71));
        cboMucHuong.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "80% - Đúng tuyến", "95% - Hưu trí / Cận nghèo", "100% - Đối tượng ưu tiên", "40% - Trái tuyến nội trú" }));
        cboMucHuong.setPreferredSize(new java.awt.Dimension(160, 30));

        lblTrangThai.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblTrangThai.setForeground(new java.awt.Color(36, 52, 71));
        lblTrangThai.setText("Trạng thái thẻ");

        cboTrangThai.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cboTrangThai.setForeground(new java.awt.Color(36, 52, 71));
        cboTrangThai.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Còn hạn", "Hết hạn" }));
        cboTrangThai.setPreferredSize(new java.awt.Dimension(160, 30));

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

        javax.swing.GroupLayout pnlThongTinBaoHiemLayout = new javax.swing.GroupLayout(pnlThongTinBaoHiem);
        pnlThongTinBaoHiem.setLayout(pnlThongTinBaoHiemLayout);
        pnlThongTinBaoHiemLayout.setHorizontalGroup(
            pnlThongTinBaoHiemLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblMaBaoHiem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(txtMaBaoHiem, 0, 100, Short.MAX_VALUE)
            .addGroup(pnlThongTinBaoHiemLayout.createSequentialGroup()
                .addGroup(pnlThongTinBaoHiemLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblMaBenhNhan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtMaBenhNhan, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(pnlThongTinBaoHiemLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblHoTenBenhNhan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtHoTenBenhNhan, 0, 100, Short.MAX_VALUE)))
            .addComponent(lblNoiDangKy, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(txtNoiDangKy, 0, 100, Short.MAX_VALUE)
            .addGroup(pnlThongTinBaoHiemLayout.createSequentialGroup()
                .addGroup(pnlThongTinBaoHiemLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblNgayBatDau, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNgayBatDau, 0, 168, Short.MAX_VALUE))
                .addGap(10, 10, 10)
                .addGroup(pnlThongTinBaoHiemLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblNgayHetHan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNgayHetHan, 0, 169, Short.MAX_VALUE)))
            .addComponent(lblMucHuong, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(cboMucHuong, 0, 100, Short.MAX_VALUE)
            .addComponent(lblTrangThai)
            .addComponent(cboTrangThai, 0, 100, Short.MAX_VALUE)
            .addGroup(pnlThongTinBaoHiemLayout.createSequentialGroup()
                .addComponent(btnThem, 0, 160, Short.MAX_VALUE)
                .addGap(8, 8, 8)
                .addComponent(btnCapNhat, 0, 160, Short.MAX_VALUE))
            .addGroup(pnlThongTinBaoHiemLayout.createSequentialGroup()
                .addComponent(btnXoa, 0, 160, Short.MAX_VALUE)
                .addGap(8, 8, 8)
                .addComponent(btnLamMoi, 0, 160, Short.MAX_VALUE))
        );
        pnlThongTinBaoHiemLayout.setVerticalGroup(
            pnlThongTinBaoHiemLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlThongTinBaoHiemLayout.createSequentialGroup()
                .addComponent(lblMaBaoHiem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(4, 4, 4)
                .addComponent(txtMaBaoHiem, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addGroup(pnlThongTinBaoHiemLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblMaBenhNhan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblHoTenBenhNhan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(4, 4, 4)
                .addGroup(pnlThongTinBaoHiemLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtMaBenhNhan, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtHoTenBenhNhan, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addComponent(lblNoiDangKy, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(4, 4, 4)
                .addComponent(txtNoiDangKy, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addGroup(pnlThongTinBaoHiemLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNgayBatDau, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblNgayHetHan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(4, 4, 4)
                .addGroup(pnlThongTinBaoHiemLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNgayBatDau, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNgayHetHan, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addComponent(lblMucHuong, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(4, 4, 4)
                .addComponent(cboMucHuong, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(lblTrangThai)
                .addGap(4, 4, 4)
                .addComponent(cboTrangThai, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE)
                .addGroup(pnlThongTinBaoHiemLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnThem, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCapNhat, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(pnlThongTinBaoHiemLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnXoa, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnLamMoi, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );

        pnlDanhSachBaoHiem.setBackground(new java.awt.Color(255, 255, 255));
        pnlDanhSachBaoHiem.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), "Danh sách thẻ Bảo hiểm y tế", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 13), new java.awt.Color(23, 107, 103)), javax.swing.BorderFactory.createEmptyBorder(10, 12, 12, 12))); // NOI18N

        lblTimKiem.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblTimKiem.setForeground(new java.awt.Color(36, 52, 71));
        lblTimKiem.setText("Tìm kiếm:");

        txtTimKiem.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtTimKiem.setForeground(new java.awt.Color(36, 52, 71));
        txtTimKiem.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtTimKiem.setPreferredSize(new java.awt.Dimension(160, 30));

        lblLocTrangThai.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblLocTrangThai.setForeground(new java.awt.Color(36, 52, 71));
        lblLocTrangThai.setText("Trạng thái:");

        cboLocTrangThai.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cboLocTrangThai.setForeground(new java.awt.Color(36, 52, 71));
        cboLocTrangThai.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tất cả trạng thái", "Còn hạn", "Hết hạn" }));
        cboLocTrangThai.setPreferredSize(new java.awt.Dimension(165, 30));

        btnTimKiem.setBackground(new java.awt.Color(23, 107, 103));
        btnTimKiem.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnTimKiem.setForeground(new java.awt.Color(255, 255, 255));
        btnTimKiem.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/search.png"))); // NOI18N
        btnTimKiem.setText("Lọc dữ liệu");
        btnTimKiem.setBorder(javax.swing.BorderFactory.createEmptyBorder(6, 12, 6, 12));
        btnTimKiem.setFocusPainted(false);
        btnTimKiem.setIconTextGap(6);

        scrBaoHiem.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)));

        tblBaoHiem.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        tblBaoHiem.setForeground(new java.awt.Color(36, 52, 71));
        tblBaoHiem.setFillsViewportHeight(true);
        tblBaoHiem.setGridColor(new java.awt.Color(213, 223, 229));
        tblBaoHiem.setRowHeight(28);
        tblBaoHiem.setSelectionBackground(new java.awt.Color(220, 239, 235));
        tblBaoHiem.setSelectionForeground(new java.awt.Color(36, 52, 71));
        tblBaoHiem.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"DN4010124859632", "BN001", "Nguyễn Văn Hải", "BV Bạch Mai (01002)", "01/01/2026", "31/12/2026", "80%", "Còn hạn"},
                {"GD4010136987412", "BN002", "Trần Thị Mai Anh", "BV Đa khoa Đống Đa", "01/01/2026", "31/12/2026", "80%", "Còn hạn"},
                {"HT3010114523698", "BN003", "Lê Quang Vinh", "BV Quân Y 103", "01/01/2025", "31/12/2025", "95%", "Hết hạn"},
                {"TE1010198745632", "BN004", "Phạm Hoàng Yến", "BV Nhi Trung Ương", "17/02/2026", "16/02/2027", "100%", "Còn hạn"},
                {"HT2010154789631", "BN005", "Vũ Đình Trọng", "BV E Trung Ương", "01/06/2025", "31/05/2026", "95%", "Hết hạn"},
                {"DN4010178965412", "BN006", "Đặng Thu Thảo", "BV Thanh Nhàn", "01/03/2026", "28/02/2027", "80%", "Còn hạn"},
                {"GD4010165412398", "BN007", "Hoàng Minh Đức", "BV Đại học Y Hà Nội", "01/01/2026", "31/12/2026", "80%", "Còn hạn"}
            },
            new String [] {
                "Mã bảo hiểm", "Mã BN", "Họ tên bệnh nhân", "Nơi đăng ký KCB", "Ngày bắt đầu", "Ngày hết hạn", "Mức hưởng", "Trạng thái"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrBaoHiem.setViewportView(tblBaoHiem);

        javax.swing.GroupLayout pnlDanhSachBaoHiemLayout = new javax.swing.GroupLayout(pnlDanhSachBaoHiem);
        pnlDanhSachBaoHiem.setLayout(pnlDanhSachBaoHiemLayout);
        pnlDanhSachBaoHiemLayout.setHorizontalGroup(
            pnlDanhSachBaoHiemLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDanhSachBaoHiemLayout.createSequentialGroup()
                .addComponent(lblTimKiem)
                .addGap(8, 8, 8)
                .addComponent(txtTimKiem, 0, 329, Short.MAX_VALUE)
                .addGap(12, 12, 12)
                .addComponent(lblLocTrangThai)
                .addGap(8, 8, 8)
                .addComponent(cboLocTrangThai, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(btnTimKiem))
            .addComponent(scrBaoHiem, 0, 0, Short.MAX_VALUE)
        );
        pnlDanhSachBaoHiemLayout.setVerticalGroup(
            pnlDanhSachBaoHiemLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDanhSachBaoHiemLayout.createSequentialGroup()
                .addGroup(pnlDanhSachBaoHiemLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTimKiem)
                    .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblLocTrangThai)
                    .addComponent(cboLocTrangThai, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addComponent(scrBaoHiem, 0, 524, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlThongTinBaoHiem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(pnlDanhSachBaoHiem, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlThongTinBaoHiem, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(pnlDanhSachBaoHiem, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCapNhat;
    private javax.swing.JButton btnLamMoi;
    private javax.swing.JButton btnThem;
    private javax.swing.JButton btnTimKiem;
    private javax.swing.JButton btnXoa;
    private javax.swing.JComboBox<String> cboLocTrangThai;
    private javax.swing.JComboBox<String> cboMucHuong;
    private javax.swing.JComboBox<String> cboTrangThai;
    private javax.swing.JLabel lblHoTenBenhNhan;
    private javax.swing.JLabel lblLocTrangThai;
    private javax.swing.JLabel lblMaBaoHiem;
    private javax.swing.JLabel lblMaBenhNhan;
    private javax.swing.JLabel lblMucHuong;
    private javax.swing.JLabel lblNgayBatDau;
    private javax.swing.JLabel lblNgayHetHan;
    private javax.swing.JLabel lblNoiDangKy;
    private javax.swing.JLabel lblTimKiem;
    private javax.swing.JLabel lblTrangThai;
    private javax.swing.JPanel pnlDanhSachBaoHiem;
    private javax.swing.JPanel pnlThongTinBaoHiem;
    private javax.swing.JScrollPane scrBaoHiem;
    private javax.swing.JTable tblBaoHiem;
    private javax.swing.JTextField txtHoTenBenhNhan;
    private javax.swing.JTextField txtMaBaoHiem;
    private javax.swing.JTextField txtMaBenhNhan;
    private javax.swing.JTextField txtNgayBatDau;
    private javax.swing.JTextField txtNgayHetHan;
    private javax.swing.JTextField txtNoiDangKy;
    private javax.swing.JTextField txtTimKiem;
    // End of variables declaration//GEN-END:variables
}
