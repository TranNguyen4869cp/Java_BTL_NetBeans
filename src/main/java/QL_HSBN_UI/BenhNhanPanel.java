package QL_HSBN_UI;

public class BenhNhanPanel extends javax.swing.JPanel {

    public BenhNhanPanel() {
        initComponents();
        UITheme.styleInputs(this);
        UITheme.styleTable(tblBenhNhan);
        UITheme.setColumnWidths(tblBenhNhan, 65, 145, 88, 70, 108, 102, 92, 225, 155);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btgGioiTinh = new javax.swing.ButtonGroup();
        pnlThongTinBenhNhan = new javax.swing.JPanel();
        pnlAnhBenhNhan = new javax.swing.JPanel();
        lblAnhDaiDien = new javax.swing.JLabel();
        lblMaBenhNhan = new javax.swing.JLabel();
        txtMaBenhNhan = new javax.swing.JTextField();
        lblHoTen = new javax.swing.JLabel();
        txtHoTen = new javax.swing.JTextField();
        lblNgaySinh = new javax.swing.JLabel();
        txtNgaySinh = new javax.swing.JTextField();
        lblGioiTinh = new javax.swing.JLabel();
        rdoNam = new javax.swing.JRadioButton();
        rdoNu = new javax.swing.JRadioButton();
        lblCCCD = new javax.swing.JLabel();
        txtCCCD = new javax.swing.JTextField();
        lblSoDienThoai = new javax.swing.JLabel();
        txtSoDienThoai = new javax.swing.JTextField();
        lblNhomMau = new javax.swing.JLabel();
        cboNhomMau = new javax.swing.JComboBox<>();
        lblDiaChi = new javax.swing.JLabel();
        txtDiaChi = new javax.swing.JTextField();
        lblTienSuBenh = new javax.swing.JLabel();
        scrTienSuBenh = new javax.swing.JScrollPane();
        txtTienSuBenh = new javax.swing.JTextArea();
        lblDiUng = new javax.swing.JLabel();
        scrDiUng = new javax.swing.JScrollPane();
        txtDiUng = new javax.swing.JTextArea();
        pnlThanhTacVu = new javax.swing.JPanel();
        lblTimKiem = new javax.swing.JLabel();
        txtTimKiem = new javax.swing.JTextField();
        cboLocNhomMau = new javax.swing.JComboBox<>();
        btnTimKiem = new javax.swing.JButton();
        btnThem = new javax.swing.JButton();
        btnSua = new javax.swing.JButton();
        btnXoa = new javax.swing.JButton();
        btnLamMoi = new javax.swing.JButton();
        pnlDanhSachBenhNhan = new javax.swing.JPanel();
        scrBenhNhan = new javax.swing.JScrollPane();
        tblBenhNhan = new javax.swing.JTable();

        setBackground(new java.awt.Color(244, 246, 248));
        setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 12, 10, 12));

        pnlThongTinBenhNhan.setBackground(new java.awt.Color(255, 255, 255));
        pnlThongTinBenhNhan.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), "Thông tin hồ sơ cá nhân bệnh nhân", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 13), new java.awt.Color(23, 107, 103)), javax.swing.BorderFactory.createEmptyBorder(8, 12, 8, 12))); // NOI18N

        pnlAnhBenhNhan.setBackground(new java.awt.Color(255, 255, 255));

        lblAnhDaiDien.setBackground(new java.awt.Color(237, 243, 242));
        lblAnhDaiDien.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblAnhDaiDien.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/avatar_patient.png"))); // NOI18N
        lblAnhDaiDien.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)));
        lblAnhDaiDien.setOpaque(true);
        lblAnhDaiDien.setPreferredSize(new java.awt.Dimension(104, 114));

        javax.swing.GroupLayout pnlAnhBenhNhanLayout = new javax.swing.GroupLayout(pnlAnhBenhNhan);
        pnlAnhBenhNhan.setLayout(pnlAnhBenhNhanLayout);
        pnlAnhBenhNhanLayout.setHorizontalGroup(
            pnlAnhBenhNhanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblAnhDaiDien, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        pnlAnhBenhNhanLayout.setVerticalGroup(
            pnlAnhBenhNhanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlAnhBenhNhanLayout.createSequentialGroup()
                .addComponent(lblAnhDaiDien, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(34, 34, 34))
        );

        lblMaBenhNhan.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblMaBenhNhan.setForeground(new java.awt.Color(36, 52, 71));
        lblMaBenhNhan.setText("<html><nobr>Mã bệnh nhân <font color='#D9534F'>*</font></nobr></html>");

        txtMaBenhNhan.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtMaBenhNhan.setForeground(new java.awt.Color(36, 52, 71));
        txtMaBenhNhan.setText("BN001");
        txtMaBenhNhan.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtMaBenhNhan.setPreferredSize(new java.awt.Dimension(160, 30));

        lblHoTen.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblHoTen.setForeground(new java.awt.Color(36, 52, 71));
        lblHoTen.setText("<html><nobr>Họ và tên <font color='#D9534F'>*</font></nobr></html>");

        txtHoTen.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtHoTen.setForeground(new java.awt.Color(36, 52, 71));
        txtHoTen.setText("Nguyễn Văn Hải");
        txtHoTen.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtHoTen.setPreferredSize(new java.awt.Dimension(160, 30));

        lblNgaySinh.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblNgaySinh.setForeground(new java.awt.Color(36, 52, 71));
        lblNgaySinh.setText("<html><nobr>Ngày sinh <font color='#D9534F'>*</font></nobr></html>");

        txtNgaySinh.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtNgaySinh.setForeground(new java.awt.Color(36, 52, 71));
        txtNgaySinh.setText("14/05/1986");
        txtNgaySinh.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtNgaySinh.setPreferredSize(new java.awt.Dimension(160, 30));

        lblGioiTinh.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblGioiTinh.setForeground(new java.awt.Color(36, 52, 71));
        lblGioiTinh.setText("<html><nobr>Giới tính <font color='#D9534F'>*</font></nobr></html>");

        rdoNam.setBackground(new java.awt.Color(255, 255, 255));
        btgGioiTinh.add(rdoNam);
        rdoNam.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        rdoNam.setForeground(new java.awt.Color(36, 52, 71));
        rdoNam.setSelected(true);
        rdoNam.setText("Nam");

        rdoNu.setBackground(new java.awt.Color(255, 255, 255));
        btgGioiTinh.add(rdoNu);
        rdoNu.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        rdoNu.setForeground(new java.awt.Color(36, 52, 71));
        rdoNu.setText("Nữ");

        lblCCCD.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblCCCD.setForeground(new java.awt.Color(36, 52, 71));
        lblCCCD.setText("<html><nobr>Số CCCD <font color='#D9534F'>*</font></nobr></html>");

        txtCCCD.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtCCCD.setForeground(new java.awt.Color(36, 52, 71));
        txtCCCD.setText("001086014528");
        txtCCCD.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtCCCD.setPreferredSize(new java.awt.Dimension(160, 30));

        lblSoDienThoai.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblSoDienThoai.setForeground(new java.awt.Color(36, 52, 71));
        lblSoDienThoai.setText("<html><nobr>Số điện thoại <font color='#D9534F'>*</font></nobr></html>");

        txtSoDienThoai.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtSoDienThoai.setForeground(new java.awt.Color(36, 52, 71));
        txtSoDienThoai.setText("0912458736");
        txtSoDienThoai.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtSoDienThoai.setPreferredSize(new java.awt.Dimension(160, 30));

        lblNhomMau.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblNhomMau.setForeground(new java.awt.Color(36, 52, 71));
        lblNhomMau.setText("Nhóm máu");

        cboNhomMau.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cboNhomMau.setForeground(new java.awt.Color(36, 52, 71));
        cboNhomMau.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "O", "A", "B", "AB", "Chưa xác định" }));
        cboNhomMau.setPreferredSize(new java.awt.Dimension(160, 30));

        lblDiaChi.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblDiaChi.setForeground(new java.awt.Color(36, 52, 71));
        lblDiaChi.setText("<html><nobr>Địa chỉ <font color='#D9534F'>*</font></nobr></html>");

        txtDiaChi.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtDiaChi.setForeground(new java.awt.Color(36, 52, 71));
        txtDiaChi.setText("128 Giải Phóng, Đống Đa, Hà Nội");
        txtDiaChi.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtDiaChi.setPreferredSize(new java.awt.Dimension(160, 30));

        lblTienSuBenh.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblTienSuBenh.setForeground(new java.awt.Color(36, 52, 71));
        lblTienSuBenh.setText("Tiền sử bệnh");

        scrTienSuBenh.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)));

        txtTienSuBenh.setColumns(18);
        txtTienSuBenh.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtTienSuBenh.setForeground(new java.awt.Color(36, 52, 71));
        txtTienSuBenh.setLineWrap(true);
        txtTienSuBenh.setRows(2);
        txtTienSuBenh.setText("Tăng huyết áp độ 1 phát hiện năm 2023, khám định kỳ.");
        txtTienSuBenh.setWrapStyleWord(true);
        txtTienSuBenh.setBorder(javax.swing.BorderFactory.createEmptyBorder(4, 6, 4, 6));
        scrTienSuBenh.setViewportView(txtTienSuBenh);

        lblDiUng.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblDiUng.setForeground(new java.awt.Color(36, 52, 71));
        lblDiUng.setText("Dị ứng thuốc / thức ăn");

        scrDiUng.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)));

        txtDiUng.setColumns(18);
        txtDiUng.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtDiUng.setForeground(new java.awt.Color(36, 52, 71));
        txtDiUng.setLineWrap(true);
        txtDiUng.setRows(2);
        txtDiUng.setText("Dị ứng kháng sinh nhóm Penicillin.");
        txtDiUng.setWrapStyleWord(true);
        txtDiUng.setBorder(javax.swing.BorderFactory.createEmptyBorder(4, 6, 4, 6));
        scrDiUng.setViewportView(txtDiUng);

        javax.swing.GroupLayout pnlThongTinBenhNhanLayout = new javax.swing.GroupLayout(pnlThongTinBenhNhan);
        pnlThongTinBenhNhan.setLayout(pnlThongTinBenhNhanLayout);
        pnlThongTinBenhNhanLayout.setHorizontalGroup(
            pnlThongTinBenhNhanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlThongTinBenhNhanLayout.createSequentialGroup()
                .addComponent(pnlAnhBenhNhan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addGroup(pnlThongTinBenhNhanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblMaBenhNhan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblHoTen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblNgaySinh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblGioiTinh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(pnlThongTinBenhNhanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtMaBenhNhan, 0, 1, Short.MAX_VALUE)
                    .addComponent(txtHoTen, 0, 1, Short.MAX_VALUE)
                    .addComponent(txtNgaySinh, 0, 1, Short.MAX_VALUE)
                    .addGroup(pnlThongTinBenhNhanLayout.createSequentialGroup()
                        .addComponent(rdoNam)
                        .addGap(16, 16, 16)
                        .addComponent(rdoNu)))
                .addGap(16, 16, 16)
                .addGroup(pnlThongTinBenhNhanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblCCCD, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblSoDienThoai, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblNhomMau)
                    .addComponent(lblDiaChi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(pnlThongTinBenhNhanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtCCCD, 0, 1, Short.MAX_VALUE)
                    .addComponent(txtSoDienThoai, 0, 1, Short.MAX_VALUE)
                    .addComponent(cboNhomMau, 0, 1, Short.MAX_VALUE)
                    .addComponent(txtDiaChi, 0, 1, Short.MAX_VALUE))
                .addGap(16, 16, 16)
                .addGroup(pnlThongTinBenhNhanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTienSuBenh)
                    .addComponent(scrTienSuBenh, 0, 0, Short.MAX_VALUE)
                    .addComponent(lblDiUng)
                    .addComponent(scrDiUng, 0, 0, Short.MAX_VALUE)))
        );
        pnlThongTinBenhNhanLayout.setVerticalGroup(
            pnlThongTinBenhNhanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlAnhBenhNhan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGroup(pnlThongTinBenhNhanLayout.createSequentialGroup()
                .addGroup(pnlThongTinBenhNhanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblMaBenhNhan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtMaBenhNhan, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblCCCD, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtCCCD, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(pnlThongTinBenhNhanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblHoTen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtHoTen, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblSoDienThoai, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtSoDienThoai, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(pnlThongTinBenhNhanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNgaySinh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNgaySinh, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblNhomMau)
                    .addComponent(cboNhomMau, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(pnlThongTinBenhNhanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblGioiTinh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(rdoNam)
                    .addComponent(rdoNu)
                    .addComponent(lblDiaChi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtDiaChi, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
            .addGroup(pnlThongTinBenhNhanLayout.createSequentialGroup()
                .addComponent(lblTienSuBenh)
                .addGap(4, 4, 4)
                .addComponent(scrTienSuBenh, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(lblDiUng)
                .addGap(4, 4, 4)
                .addComponent(scrDiUng, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pnlThanhTacVu.setBackground(new java.awt.Color(255, 255, 255));
        pnlThanhTacVu.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(8, 12, 8, 12)));

        lblTimKiem.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblTimKiem.setForeground(new java.awt.Color(36, 52, 71));
        lblTimKiem.setText("Tìm kiếm:");

        txtTimKiem.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtTimKiem.setForeground(new java.awt.Color(36, 52, 71));
        txtTimKiem.setToolTipText("Nhập mã BN, họ tên hoặc số CCCD");
        txtTimKiem.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtTimKiem.setPreferredSize(new java.awt.Dimension(175, 30));

        cboLocNhomMau.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cboLocNhomMau.setForeground(new java.awt.Color(36, 52, 71));
        cboLocNhomMau.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tất cả nhóm máu", "Nhóm máu O", "Nhóm máu A", "Nhóm máu B", "Nhóm máu AB" }));
        cboLocNhomMau.setPreferredSize(new java.awt.Dimension(135, 30));

        btnTimKiem.setBackground(new java.awt.Color(23, 107, 103));
        btnTimKiem.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnTimKiem.setForeground(new java.awt.Color(255, 255, 255));
        btnTimKiem.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/search.png"))); // NOI18N
        btnTimKiem.setText("Tìm");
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

        btnSua.setBackground(new java.awt.Color(52, 120, 184));
        btnSua.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnSua.setForeground(new java.awt.Color(255, 255, 255));
        btnSua.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/edit.png"))); // NOI18N
        btnSua.setText("Sửa");
        btnSua.setBorder(javax.swing.BorderFactory.createEmptyBorder(6, 12, 6, 12));
        btnSua.setFocusPainted(false);
        btnSua.setIconTextGap(6);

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

        javax.swing.GroupLayout pnlThanhTacVuLayout = new javax.swing.GroupLayout(pnlThanhTacVu);
        pnlThanhTacVu.setLayout(pnlThanhTacVuLayout);
        pnlThanhTacVuLayout.setHorizontalGroup(
            pnlThanhTacVuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlThanhTacVuLayout.createSequentialGroup()
                .addComponent(lblTimKiem)
                .addGap(6, 6, 6)
                .addComponent(txtTimKiem, 0, 57, Short.MAX_VALUE)
                .addGap(8, 8, 8)
                .addComponent(cboLocNhomMau, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(btnTimKiem)
                .addGap(0, 57, Short.MAX_VALUE)
                .addComponent(btnThem)
                .addGap(6, 6, 6)
                .addComponent(btnSua)
                .addGap(6, 6, 6)
                .addComponent(btnXoa)
                .addGap(6, 6, 6)
                .addComponent(btnLamMoi)
                .addGap(309, 309, 309))
        );
        pnlThanhTacVuLayout.setVerticalGroup(
            pnlThanhTacVuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
            .addComponent(lblTimKiem)
            .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(cboLocNhomMau, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(btnTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(btnThem, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(btnSua, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(btnXoa, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(btnLamMoi, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pnlDanhSachBenhNhan.setBackground(new java.awt.Color(255, 255, 255));
        pnlDanhSachBenhNhan.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), "Danh sách hồ sơ bệnh nhân", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 13), new java.awt.Color(23, 107, 103)), javax.swing.BorderFactory.createEmptyBorder(6, 10, 10, 10))); // NOI18N
        pnlDanhSachBenhNhan.setLayout(new java.awt.BorderLayout());

        scrBenhNhan.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)));

        tblBenhNhan.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        tblBenhNhan.setForeground(new java.awt.Color(36, 52, 71));
        tblBenhNhan.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"BN001", "Nguyễn Văn Hải", "14/05/1986", "Nam", "001086014528", "0912458736", "O", "128 Giải Phóng, Đống Đa, Hà Nội", "Kháng sinh Penicillin"},
                {"BN002", "Trần Thị Mai Anh", "23/09/1992", "Nữ", "001192023841", "0987612340", "A", "45 Nguyễn Chí Thanh, Ba Đình, Hà Nội", "Không"},
                {"BN003", "Lê Quang Vinh", "08/11/1975", "Nam", "036075008914", "0934512890", "B", "19 Trần Phú, Hà Đông, Hà Nội", "Hải sản có vỏ"},
                {"BN004", "Phạm Hoàng Yến", "17/02/2018", "Nữ", "001318004512", "0978234119", "A", "KĐT Linh Đàm, Hoàng Mai, Hà Nội", "Không"},
                {"BN005", "Vũ Đình Trọng", "30/06/1968", "Nam", "034068011209", "0904129873", "AB", "82 Cầu Giấy, Cầu Giấy, Hà Nội", "Aspirin liều cao"},
                {"BN006", "Đặng Thu Thảo", "12/12/1999", "Nữ", "001199018723", "0965781230", "O", "210 Minh Khai, Hai Bà Trưng, Hà Nội", "Phấn hoa"},
                {"BN007", "Hoàng Minh Đức", "05/04/1983", "Nam", "038083009451", "0918734520", "B", "56 Láng Hạ, Đống Đa, Hà Nội", "Không"}
            },
            new String [] {
                "Mã BN", "Họ và tên", "Ngày sinh", "Giới tính", "Số CCCD", "Số điện thoại", "Nhóm máu", "Địa chỉ", "Dị ứng ghi nhận"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblBenhNhan.setFillsViewportHeight(true);
        tblBenhNhan.setGridColor(new java.awt.Color(213, 223, 229));
        tblBenhNhan.setRowHeight(28);
        tblBenhNhan.setSelectionBackground(new java.awt.Color(220, 239, 235));
        tblBenhNhan.setSelectionForeground(new java.awt.Color(36, 52, 71));
        scrBenhNhan.setViewportView(tblBenhNhan);

        pnlDanhSachBenhNhan.add(scrBenhNhan);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlThongTinBenhNhan, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(pnlThanhTacVu, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(pnlDanhSachBenhNhan, 0, 1063, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlThongTinBenhNhan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(pnlThanhTacVu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(pnlDanhSachBenhNhan, 0, 424, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup btgGioiTinh;
    private javax.swing.JButton btnLamMoi;
    private javax.swing.JButton btnSua;
    private javax.swing.JButton btnThem;
    private javax.swing.JButton btnTimKiem;
    private javax.swing.JButton btnXoa;
    private javax.swing.JComboBox<String> cboLocNhomMau;
    private javax.swing.JComboBox<String> cboNhomMau;
    private javax.swing.JLabel lblAnhDaiDien;
    private javax.swing.JLabel lblCCCD;
    private javax.swing.JLabel lblDiUng;
    private javax.swing.JLabel lblDiaChi;
    private javax.swing.JLabel lblGioiTinh;
    private javax.swing.JLabel lblHoTen;
    private javax.swing.JLabel lblMaBenhNhan;
    private javax.swing.JLabel lblNgaySinh;
    private javax.swing.JLabel lblNhomMau;
    private javax.swing.JLabel lblSoDienThoai;
    private javax.swing.JLabel lblTienSuBenh;
    private javax.swing.JLabel lblTimKiem;
    private javax.swing.JPanel pnlAnhBenhNhan;
    private javax.swing.JPanel pnlDanhSachBenhNhan;
    private javax.swing.JPanel pnlThanhTacVu;
    private javax.swing.JPanel pnlThongTinBenhNhan;
    private javax.swing.JRadioButton rdoNam;
    private javax.swing.JRadioButton rdoNu;
    private javax.swing.JScrollPane scrBenhNhan;
    private javax.swing.JScrollPane scrDiUng;
    private javax.swing.JScrollPane scrTienSuBenh;
    private javax.swing.JTable tblBenhNhan;
    private javax.swing.JTextField txtCCCD;
    private javax.swing.JTextArea txtDiUng;
    private javax.swing.JTextField txtDiaChi;
    private javax.swing.JTextField txtHoTen;
    private javax.swing.JTextField txtMaBenhNhan;
    private javax.swing.JTextField txtNgaySinh;
    private javax.swing.JTextField txtSoDienThoai;
    private javax.swing.JTextArea txtTienSuBenh;
    private javax.swing.JTextField txtTimKiem;
    // End of variables declaration//GEN-END:variables
}
