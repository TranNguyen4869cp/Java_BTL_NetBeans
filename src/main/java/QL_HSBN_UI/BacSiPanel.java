package QL_HSBN_UI;

public class BacSiPanel extends javax.swing.JPanel {

    public BacSiPanel() {
        initComponents();
        UITheme.styleInputs(this);
        UITheme.styleTable(tblBacSi);
        UITheme.applyStatusRenderer(tblBacSi, 6);
        UITheme.setColumnWidths(tblBacSi, 58, 155, 62, 125, 125, 95, 105);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btgGioiTinhBacSi = new javax.swing.ButtonGroup();
        pnlDanhSachBacSi = new javax.swing.JPanel();
        lblTimKiem = new javax.swing.JLabel();
        txtTimKiem = new javax.swing.JTextField();
        cboLocKhoa = new javax.swing.JComboBox<>();
        cboLocTrangThai = new javax.swing.JComboBox<>();
        btnTimKiem = new javax.swing.JButton();
        scrBacSi = new javax.swing.JScrollPane();
        tblBacSi = new javax.swing.JTable();
        pnlHoSoBacSi = new javax.swing.JPanel();
        lblAnhBacSi = new javax.swing.JLabel();
        lblMaBacSi = new javax.swing.JLabel();
        txtMaBacSi = new javax.swing.JTextField();
        lblHoTen = new javax.swing.JLabel();
        txtHoTen = new javax.swing.JTextField();
        lblNgaySinh = new javax.swing.JLabel();
        txtNgaySinh = new javax.swing.JTextField();
        lblGioiTinh = new javax.swing.JLabel();
        rdoNam = new javax.swing.JRadioButton();
        rdoNu = new javax.swing.JRadioButton();
        lblSoDienThoai = new javax.swing.JLabel();
        txtSoDienThoai = new javax.swing.JTextField();
        lblEmail = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        lblChuyenMon = new javax.swing.JLabel();
        txtChuyenMon = new javax.swing.JTextField();
        lblKhoa = new javax.swing.JLabel();
        cboKhoa = new javax.swing.JComboBox<>();
        lblTrangThai = new javax.swing.JLabel();
        cboTrangThai = new javax.swing.JComboBox<>();
        btnThem = new javax.swing.JButton();
        btnCapNhat = new javax.swing.JButton();
        btnXoa = new javax.swing.JButton();
        btnLamMoi = new javax.swing.JButton();

        setBackground(new java.awt.Color(244, 246, 248));
        setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 12, 10, 12));

        pnlDanhSachBacSi.setBackground(new java.awt.Color(255, 255, 255));
        pnlDanhSachBacSi.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), "Danh sách đội ngũ bác sĩ ", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 13), new java.awt.Color(23, 107, 103)), javax.swing.BorderFactory.createEmptyBorder(10, 12, 12, 12))); // NOI18N

        lblTimKiem.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblTimKiem.setForeground(new java.awt.Color(36, 52, 71));
        lblTimKiem.setText("Tìm:");

        txtTimKiem.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtTimKiem.setForeground(new java.awt.Color(36, 52, 71));
        txtTimKiem.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtTimKiem.setPreferredSize(new java.awt.Dimension(140, 30));

        cboLocKhoa.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cboLocKhoa.setForeground(new java.awt.Color(36, 52, 71));
        cboLocKhoa.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tất cả khoa", "Khoa Tim mạch", "Khoa Nội tổng hợp", "Khoa Ngoại tổng quát", "Khoa Nhi", "Khoa Xét nghiệm" }));
        cboLocKhoa.setPreferredSize(new java.awt.Dimension(155, 30));

        cboLocTrangThai.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cboLocTrangThai.setForeground(new java.awt.Color(36, 52, 71));
        cboLocTrangThai.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tất cả trạng thái", "Đang làm việc", "Tạm nghỉ phép", "Ngừng công tác" }));
        cboLocTrangThai.setPreferredSize(new java.awt.Dimension(145, 30));

        btnTimKiem.setBackground(new java.awt.Color(23, 107, 103));
        btnTimKiem.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnTimKiem.setForeground(new java.awt.Color(255, 255, 255));
        btnTimKiem.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/search.png"))); // NOI18N
        btnTimKiem.setText("Lọc");
        btnTimKiem.setBorder(javax.swing.BorderFactory.createEmptyBorder(6, 12, 6, 12));
        btnTimKiem.setFocusPainted(false);
        btnTimKiem.setIconTextGap(6);

        scrBacSi.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)));

        tblBacSi.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        tblBacSi.setForeground(new java.awt.Color(36, 52, 71));
        tblBacSi.setFillsViewportHeight(true);
        tblBacSi.setGridColor(new java.awt.Color(213, 223, 229));
        tblBacSi.setRowHeight(28);
        tblBacSi.setSelectionBackground(new java.awt.Color(220, 239, 235));
        tblBacSi.setSelectionForeground(new java.awt.Color(36, 52, 71));
        tblBacSi.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"BS001", "BS.CKII Trần Quốc Tuấn", "Nam", "Nội tim mạch", "Khoa Tim mạch", "0903118245", "Đang làm việc"},
                {"BS002", "BS.CKII Lê Hoàng Nam", "Nam", "Nội tổng quát", "Khoa Nội tổng hợp", "0912340987", "Đang làm việc"},
                {"BS003", "TS.BS Phạm Thu Hương", "Nữ", "Nhi hô hấp", "Khoa Nhi", "0988712345", "Đang làm việc"},
                {"BS004", "ThS.BS Vũ Minh Đức", "Nam", "Ngoại tiêu hóa", "Khoa Ngoại tổng quát", "0945678123", "Đang làm việc"},
                {"BS005", "BS.CKI Nguyễn Lan Phương", "Nữ", "Huyết học - Sinh hóa", "Khoa Xét nghiệm", "0977654321", "Đang làm việc"},
                {"BS006", "ThS.BS Ngô Thanh Tùng", "Nam", "Tai Mũi Họng", "Khoa Tai Mũi Họng", "0936123789", "Tạm nghỉ phép"},
                {"BS007", "BS. Đỗ Quang Huy", "Nam", "Nội tiết - Đái tháo đường", "Khoa Nội tổng hợp", "0915678901", "Ngừng công tác"}
            },
            new String [] {
                "Mã BS", "Họ và tên bác sĩ", "Giới tính", "Chuyên môn", "Khoa công tác", "Số điện thoại", "Trạng thái"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrBacSi.setViewportView(tblBacSi);

        javax.swing.GroupLayout pnlDanhSachBacSiLayout = new javax.swing.GroupLayout(pnlDanhSachBacSi);
        pnlDanhSachBacSi.setLayout(pnlDanhSachBacSiLayout);
        pnlDanhSachBacSiLayout.setHorizontalGroup(
            pnlDanhSachBacSiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDanhSachBacSiLayout.createSequentialGroup()
                .addComponent(lblTimKiem)
                .addGap(6, 6, 6)
                .addComponent(txtTimKiem, 0, 246, Short.MAX_VALUE)
                .addGap(8, 8, 8)
                .addComponent(cboLocKhoa, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(cboLocTrangThai, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(btnTimKiem))
            .addComponent(scrBacSi, 0, 0, Short.MAX_VALUE)
        );
        pnlDanhSachBacSiLayout.setVerticalGroup(
            pnlDanhSachBacSiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDanhSachBacSiLayout.createSequentialGroup()
                .addGroup(pnlDanhSachBacSiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTimKiem)
                    .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cboLocKhoa, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cboLocTrangThai, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addComponent(scrBacSi, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pnlHoSoBacSi.setBackground(new java.awt.Color(255, 255, 255));
        pnlHoSoBacSi.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), "Hồ sơ chi tiết bác sĩ ", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 13), new java.awt.Color(23, 107, 103)), javax.swing.BorderFactory.createEmptyBorder(10, 14, 12, 14))); // NOI18N

        lblAnhBacSi.setBackground(new java.awt.Color(237, 243, 242));
        lblAnhBacSi.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblAnhBacSi.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/avatar_doctor.png"))); // NOI18N
        lblAnhBacSi.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)));
        lblAnhBacSi.setOpaque(true);
        lblAnhBacSi.setPreferredSize(new java.awt.Dimension(96, 108));

        lblMaBacSi.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblMaBacSi.setForeground(new java.awt.Color(36, 52, 71));
        lblMaBacSi.setText("<html><nobr>Mã bác sĩ <font color='#D9534F'>*</font></nobr></html>");

        txtMaBacSi.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtMaBacSi.setForeground(new java.awt.Color(36, 52, 71));
        txtMaBacSi.setText("BS001");
        txtMaBacSi.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtMaBacSi.setPreferredSize(new java.awt.Dimension(160, 30));

        lblHoTen.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblHoTen.setForeground(new java.awt.Color(36, 52, 71));
        lblHoTen.setText("<html><nobr>Họ và tên bác sĩ <font color='#D9534F'>*</font></nobr></html>");

        txtHoTen.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtHoTen.setForeground(new java.awt.Color(36, 52, 71));
        txtHoTen.setText("BS.CKII Trần Quốc Tuấn");
        txtHoTen.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtHoTen.setPreferredSize(new java.awt.Dimension(160, 30));

        lblNgaySinh.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblNgaySinh.setForeground(new java.awt.Color(36, 52, 71));
        lblNgaySinh.setText("<html><nobr>Ngày sinh <font color='#D9534F'>*</font></nobr></html>");

        txtNgaySinh.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtNgaySinh.setForeground(new java.awt.Color(36, 52, 71));
        txtNgaySinh.setText("22/08/1979");
        txtNgaySinh.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtNgaySinh.setPreferredSize(new java.awt.Dimension(160, 30));

        lblGioiTinh.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblGioiTinh.setForeground(new java.awt.Color(36, 52, 71));
        lblGioiTinh.setText("<html><nobr>Giới tính <font color='#D9534F'>*</font></nobr></html>");

        rdoNam.setBackground(new java.awt.Color(255, 255, 255));
        btgGioiTinhBacSi.add(rdoNam);
        rdoNam.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        rdoNam.setForeground(new java.awt.Color(36, 52, 71));
        rdoNam.setSelected(true);
        rdoNam.setText("Nam");

        rdoNu.setBackground(new java.awt.Color(255, 255, 255));
        btgGioiTinhBacSi.add(rdoNu);
        rdoNu.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        rdoNu.setForeground(new java.awt.Color(36, 52, 71));
        rdoNu.setText("Nữ");

        lblSoDienThoai.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblSoDienThoai.setForeground(new java.awt.Color(36, 52, 71));
        lblSoDienThoai.setText("<html><nobr>Số điện thoại <font color='#D9534F'>*</font></nobr></html>");

        txtSoDienThoai.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtSoDienThoai.setForeground(new java.awt.Color(36, 52, 71));
        txtSoDienThoai.setText("0903118245");
        txtSoDienThoai.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtSoDienThoai.setPreferredSize(new java.awt.Dimension(160, 30));

        lblEmail.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblEmail.setForeground(new java.awt.Color(36, 52, 71));
        lblEmail.setText("Email công vụ");

        txtEmail.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtEmail.setForeground(new java.awt.Color(36, 52, 71));
        txtEmail.setText("tuantq.bs@medicare.vn");
        txtEmail.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtEmail.setPreferredSize(new java.awt.Dimension(160, 30));

        lblChuyenMon.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblChuyenMon.setForeground(new java.awt.Color(36, 52, 71));
        lblChuyenMon.setText("<html><nobr>Chuyên môn <font color='#D9534F'>*</font></nobr></html>");

        txtChuyenMon.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtChuyenMon.setForeground(new java.awt.Color(36, 52, 71));
        txtChuyenMon.setText("Nội tim mạch - Can thiệp mạch");
        txtChuyenMon.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtChuyenMon.setPreferredSize(new java.awt.Dimension(160, 30));

        lblKhoa.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblKhoa.setForeground(new java.awt.Color(36, 52, 71));
        lblKhoa.setText("<html><nobr>Chuyên khoa <font color='#D9534F'>*</font></nobr></html>");

        cboKhoa.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cboKhoa.setForeground(new java.awt.Color(36, 52, 71));
        cboKhoa.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Khoa Tim mạch", "Khoa Nội tổng hợp", "Khoa Ngoại tổng quát", "Khoa Nhi", "Khoa Xét nghiệm", "Khoa Tai Mũi Họng" }));
        cboKhoa.setPreferredSize(new java.awt.Dimension(160, 30));

        lblTrangThai.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblTrangThai.setForeground(new java.awt.Color(36, 52, 71));
        lblTrangThai.setText("Trạng thái làm việc");

        cboTrangThai.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cboTrangThai.setForeground(new java.awt.Color(36, 52, 71));
        cboTrangThai.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Đang làm việc", "Tạm nghỉ phép", "Ngừng công tác" }));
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

        javax.swing.GroupLayout pnlHoSoBacSiLayout = new javax.swing.GroupLayout(pnlHoSoBacSi);
        pnlHoSoBacSi.setLayout(pnlHoSoBacSiLayout);
        pnlHoSoBacSiLayout.setHorizontalGroup(
            pnlHoSoBacSiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlHoSoBacSiLayout.createSequentialGroup()
                .addComponent(lblAnhBacSi, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addGroup(pnlHoSoBacSiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblMaBacSi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtMaBacSi, 0, 100, Short.MAX_VALUE)
                    .addComponent(lblHoTen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtHoTen, 0, 100, Short.MAX_VALUE)
                    .addGroup(pnlHoSoBacSiLayout.createSequentialGroup()
                        .addGroup(pnlHoSoBacSiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblNgaySinh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtNgaySinh, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(12, 12, 12)
                        .addGroup(pnlHoSoBacSiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblGioiTinh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(pnlHoSoBacSiLayout.createSequentialGroup()
                                .addComponent(rdoNam)
                                .addGap(10, 10, 10)
                                .addComponent(rdoNu))))))
            .addGroup(pnlHoSoBacSiLayout.createSequentialGroup()
                .addGroup(pnlHoSoBacSiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblSoDienThoai, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtSoDienThoai, 0, 160, Short.MAX_VALUE))
                .addGap(10, 10, 10)
                .addGroup(pnlHoSoBacSiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblEmail)
                    .addComponent(txtEmail, 0, 200, Short.MAX_VALUE)))
            .addComponent(lblChuyenMon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(txtChuyenMon, 0, 100, Short.MAX_VALUE)
            .addGroup(pnlHoSoBacSiLayout.createSequentialGroup()
                .addGroup(pnlHoSoBacSiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblKhoa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cboKhoa, 0, 190, Short.MAX_VALUE))
                .addGap(10, 10, 10)
                .addGroup(pnlHoSoBacSiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTrangThai)
                    .addComponent(cboTrangThai, 0, 160, Short.MAX_VALUE)))
            .addGroup(pnlHoSoBacSiLayout.createSequentialGroup()
                .addComponent(btnThem, 0, 90, Short.MAX_VALUE)
                .addGap(6, 6, 6)
                .addComponent(btnCapNhat, 0, 105, Short.MAX_VALUE)
                .addGap(6, 6, 6)
                .addComponent(btnXoa, 0, 85, Short.MAX_VALUE)
                .addGap(6, 6, 6)
                .addComponent(btnLamMoi, 0, 104, Short.MAX_VALUE))
        );
        pnlHoSoBacSiLayout.setVerticalGroup(
            pnlHoSoBacSiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlHoSoBacSiLayout.createSequentialGroup()
                .addGroup(pnlHoSoBacSiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblAnhBacSi, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(pnlHoSoBacSiLayout.createSequentialGroup()
                        .addComponent(lblMaBacSi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(3, 3, 3)
                        .addComponent(txtMaBacSi, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(6, 6, 6)
                        .addComponent(lblHoTen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(3, 3, 3)
                        .addComponent(txtHoTen, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(6, 6, 6)
                        .addGroup(pnlHoSoBacSiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblNgaySinh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblGioiTinh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(3, 3, 3)
                        .addGroup(pnlHoSoBacSiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtNgaySinh, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(rdoNam)
                            .addComponent(rdoNu))))
                .addGap(12, 12, 12)
                .addGroup(pnlHoSoBacSiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblSoDienThoai, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblEmail))
                .addGap(4, 4, 4)
                .addGroup(pnlHoSoBacSiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtSoDienThoai, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addComponent(lblChuyenMon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(4, 4, 4)
                .addComponent(txtChuyenMon, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addGroup(pnlHoSoBacSiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblKhoa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTrangThai))
                .addGap(4, 4, 4)
                .addGroup(pnlHoSoBacSiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cboKhoa, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cboTrangThai, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 223, Short.MAX_VALUE)
                .addGroup(pnlHoSoBacSiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnThem, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCapNhat, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnXoa, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnLamMoi, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlDanhSachBacSi, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(12, 12, 12)
                .addComponent(pnlHoSoBacSi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlHoSoBacSi, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(pnlDanhSachBacSi, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pnlDanhSachBacSi.getAccessibleContext().setAccessibleName("Danh sách đội ngũ bác sĩ");
        pnlDanhSachBacSi.getAccessibleContext().setAccessibleDescription("");
        pnlHoSoBacSi.getAccessibleContext().setAccessibleDescription("");
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup btgGioiTinhBacSi;
    private javax.swing.JButton btnCapNhat;
    private javax.swing.JButton btnLamMoi;
    private javax.swing.JButton btnThem;
    private javax.swing.JButton btnTimKiem;
    private javax.swing.JButton btnXoa;
    private javax.swing.JComboBox<String> cboKhoa;
    private javax.swing.JComboBox<String> cboLocKhoa;
    private javax.swing.JComboBox<String> cboLocTrangThai;
    private javax.swing.JComboBox<String> cboTrangThai;
    private javax.swing.JLabel lblAnhBacSi;
    private javax.swing.JLabel lblChuyenMon;
    private javax.swing.JLabel lblEmail;
    private javax.swing.JLabel lblGioiTinh;
    private javax.swing.JLabel lblHoTen;
    private javax.swing.JLabel lblKhoa;
    private javax.swing.JLabel lblMaBacSi;
    private javax.swing.JLabel lblNgaySinh;
    private javax.swing.JLabel lblSoDienThoai;
    private javax.swing.JLabel lblTimKiem;
    private javax.swing.JLabel lblTrangThai;
    private javax.swing.JPanel pnlDanhSachBacSi;
    private javax.swing.JPanel pnlHoSoBacSi;
    private javax.swing.JRadioButton rdoNam;
    private javax.swing.JRadioButton rdoNu;
    private javax.swing.JScrollPane scrBacSi;
    private javax.swing.JTable tblBacSi;
    private javax.swing.JTextField txtChuyenMon;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtHoTen;
    private javax.swing.JTextField txtMaBacSi;
    private javax.swing.JTextField txtNgaySinh;
    private javax.swing.JTextField txtSoDienThoai;
    private javax.swing.JTextField txtTimKiem;
    // End of variables declaration//GEN-END:variables
}
