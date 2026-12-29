package QL_HSBN_UI;

public class KhoaPanel extends javax.swing.JPanel {

    public KhoaPanel() {
        initComponents();
        UITheme.styleInputs(this);
        UITheme.styleTable(tblKhoa);
        UITheme.applyStatusRenderer(tblKhoa, 5);
        UITheme.setColumnWidths(tblKhoa, 75, 155, 135, 105, 165, 100, 320);
        UITheme.styleTable(tblBacSiThuocKhoa);
        UITheme.applyStatusRenderer(tblBacSiThuocKhoa, 5);
        UITheme.setColumnWidths(tblBacSiThuocKhoa, 80, 185, 220, 120, 190, 120);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlThongTinKhoa = new javax.swing.JPanel();
        lblMaKhoa = new javax.swing.JLabel();
        txtMaKhoa = new javax.swing.JTextField();
        lblTenKhoa = new javax.swing.JLabel();
        txtTenKhoa = new javax.swing.JTextField();
        lblViTri = new javax.swing.JLabel();
        txtViTri = new javax.swing.JTextField();
        lblSoDienThoai = new javax.swing.JLabel();
        txtSoDienThoai = new javax.swing.JTextField();
        lblTruongKhoa = new javax.swing.JLabel();
        cboTruongKhoa = new javax.swing.JComboBox<>();
        lblTrangThai = new javax.swing.JLabel();
        cboTrangThai = new javax.swing.JComboBox<>();
        lblMoTa = new javax.swing.JLabel();
        txtMoTa = new javax.swing.JTextField();
        lblTimKiem = new javax.swing.JLabel();
        txtTimKiem = new javax.swing.JTextField();
        cboLocTrangThai = new javax.swing.JComboBox<>();
        btnTimKiem = new javax.swing.JButton();
        btnThem = new javax.swing.JButton();
        btnCapNhat = new javax.swing.JButton();
        btnXoa = new javax.swing.JButton();
        btnLamMoi = new javax.swing.JButton();
        pnlDanhSachKhoa = new javax.swing.JPanel();
        scrKhoa = new javax.swing.JScrollPane();
        tblKhoa = new javax.swing.JTable();
        pnlBacSiThuocKhoa = new javax.swing.JPanel();
        scrBacSiThuocKhoa = new javax.swing.JScrollPane();
        tblBacSiThuocKhoa = new javax.swing.JTable();

        setBackground(new java.awt.Color(244, 246, 248));
        setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 12, 10, 12));

        pnlThongTinKhoa.setBackground(new java.awt.Color(255, 255, 255));
        pnlThongTinKhoa.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), "Thông tin chuyên khoa & thanh tác vụ", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 13), new java.awt.Color(23, 107, 103)), javax.swing.BorderFactory.createEmptyBorder(8, 12, 8, 12))); // NOI18N

        lblMaKhoa.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblMaKhoa.setForeground(new java.awt.Color(36, 52, 71));
        lblMaKhoa.setText("<html><nobr>Mã khoa <font color='#D9534F'>*</font></nobr></html>");

        txtMaKhoa.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtMaKhoa.setForeground(new java.awt.Color(36, 52, 71));
        txtMaKhoa.setText("K01");
        txtMaKhoa.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtMaKhoa.setPreferredSize(new java.awt.Dimension(160, 30));

        lblTenKhoa.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblTenKhoa.setForeground(new java.awt.Color(36, 52, 71));
        lblTenKhoa.setText("<html><nobr>Tên khoa <font color='#D9534F'>*</font></nobr></html>");

        txtTenKhoa.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtTenKhoa.setForeground(new java.awt.Color(36, 52, 71));
        txtTenKhoa.setText("Khoa Nội tổng hợp");
        txtTenKhoa.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtTenKhoa.setPreferredSize(new java.awt.Dimension(160, 30));

        lblViTri.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblViTri.setForeground(new java.awt.Color(36, 52, 71));
        lblViTri.setText("<html><nobr>Vị trí <font color='#D9534F'>*</font></nobr></html>");

        txtViTri.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtViTri.setForeground(new java.awt.Color(36, 52, 71));
        txtViTri.setText("Tầng 2 - Khu nhà A");
        txtViTri.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtViTri.setPreferredSize(new java.awt.Dimension(160, 30));

        lblSoDienThoai.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblSoDienThoai.setForeground(new java.awt.Color(36, 52, 71));
        lblSoDienThoai.setText("Số điện thoại");

        txtSoDienThoai.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtSoDienThoai.setForeground(new java.awt.Color(36, 52, 71));
        txtSoDienThoai.setText("02438521101");
        txtSoDienThoai.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtSoDienThoai.setPreferredSize(new java.awt.Dimension(160, 30));

        lblTruongKhoa.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblTruongKhoa.setForeground(new java.awt.Color(36, 52, 71));
        lblTruongKhoa.setText("Trưởng khoa");

        cboTruongKhoa.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cboTruongKhoa.setForeground(new java.awt.Color(36, 52, 71));
        cboTruongKhoa.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "BS.CKII Lê Hoàng Nam", "BS.CKII Trần Quốc Tuấn", "TS.BS Phạm Thu Hương", "ThS.BS Vũ Minh Đức" }));
        cboTruongKhoa.setPreferredSize(new java.awt.Dimension(160, 30));

        lblTrangThai.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblTrangThai.setForeground(new java.awt.Color(36, 52, 71));
        lblTrangThai.setText("Trạng thái");

        cboTrangThai.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cboTrangThai.setForeground(new java.awt.Color(36, 52, 71));
        cboTrangThai.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Hoạt động", "Tạm ngưng" }));
        cboTrangThai.setPreferredSize(new java.awt.Dimension(160, 30));

        lblMoTa.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblMoTa.setForeground(new java.awt.Color(36, 52, 71));
        lblMoTa.setText("Mô tả");

        txtMoTa.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtMoTa.setForeground(new java.awt.Color(36, 52, 71));
        txtMoTa.setText("Khám, chẩn đoán và điều trị nội khoa tổng quát, bệnh lý mạn tính");
        txtMoTa.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtMoTa.setPreferredSize(new java.awt.Dimension(160, 30));

        lblTimKiem.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblTimKiem.setForeground(new java.awt.Color(36, 52, 71));
        lblTimKiem.setText("Tìm khoa:");

        txtTimKiem.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtTimKiem.setForeground(new java.awt.Color(36, 52, 71));
        txtTimKiem.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtTimKiem.setPreferredSize(new java.awt.Dimension(180, 30));

        cboLocTrangThai.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cboLocTrangThai.setForeground(new java.awt.Color(36, 52, 71));
        cboLocTrangThai.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tất cả trạng thái", "Hoạt động", "Tạm ngưng" }));
        cboLocTrangThai.setPreferredSize(new java.awt.Dimension(150, 30));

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

        javax.swing.GroupLayout pnlThongTinKhoaLayout = new javax.swing.GroupLayout(pnlThongTinKhoa);
        pnlThongTinKhoa.setLayout(pnlThongTinKhoaLayout);
        pnlThongTinKhoaLayout.setHorizontalGroup(
            pnlThongTinKhoaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlThongTinKhoaLayout.createSequentialGroup()
                .addComponent(lblMaKhoa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(txtMaKhoa, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(lblTenKhoa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(txtTenKhoa, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(14, 14, 14)
                .addComponent(lblViTri, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(txtViTri, 0, 1, Short.MAX_VALUE)
                .addGap(14, 14, 14)
                .addComponent(lblSoDienThoai)
                .addGap(6, 6, 6)
                .addComponent(txtSoDienThoai, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(pnlThongTinKhoaLayout.createSequentialGroup()
                .addComponent(lblTruongKhoa)
                .addGap(6, 6, 6)
                .addComponent(cboTruongKhoa, javax.swing.GroupLayout.PREFERRED_SIZE, 215, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(lblTrangThai)
                .addGap(6, 6, 6)
                .addComponent(cboTrangThai, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(lblMoTa)
                .addGap(6, 6, 6)
                .addComponent(txtMoTa, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(pnlThongTinKhoaLayout.createSequentialGroup()
                .addComponent(lblTimKiem)
                .addGap(6, 6, 6)
                .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(cboLocTrangThai, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(btnTimKiem)
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(btnThem)
                .addGap(6, 6, 6)
                .addComponent(btnCapNhat)
                .addGap(6, 6, 6)
                .addComponent(btnXoa)
                .addGap(6, 6, 6)
                .addComponent(btnLamMoi))
        );
        pnlThongTinKhoaLayout.setVerticalGroup(
            pnlThongTinKhoaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlThongTinKhoaLayout.createSequentialGroup()
                .addGroup(pnlThongTinKhoaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblMaKhoa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtMaKhoa, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTenKhoa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtTenKhoa, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblViTri, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtViTri, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblSoDienThoai)
                    .addComponent(txtSoDienThoai, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(pnlThongTinKhoaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTruongKhoa)
                    .addComponent(cboTruongKhoa, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTrangThai)
                    .addComponent(cboTrangThai, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblMoTa)
                    .addComponent(txtMoTa, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(pnlThongTinKhoaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTimKiem)
                    .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cboLocTrangThai, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnThem, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCapNhat, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnXoa, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnLamMoi, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );

        pnlDanhSachKhoa.setBackground(new java.awt.Color(255, 255, 255));
        pnlDanhSachKhoa.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), "Danh sách chuyên khoa", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 13), new java.awt.Color(23, 107, 103)), javax.swing.BorderFactory.createEmptyBorder(6, 10, 8, 10))); // NOI18N
        pnlDanhSachKhoa.setLayout(new java.awt.BorderLayout());

        scrKhoa.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)));

        tblKhoa.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        tblKhoa.setForeground(new java.awt.Color(36, 52, 71));
        tblKhoa.setFillsViewportHeight(true);
        tblKhoa.setGridColor(new java.awt.Color(213, 223, 229));
        tblKhoa.setRowHeight(28);
        tblKhoa.setSelectionBackground(new java.awt.Color(220, 239, 235));
        tblKhoa.setSelectionForeground(new java.awt.Color(36, 52, 71));
        tblKhoa.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"K01", "Khoa Nội tổng hợp", "Tầng 2 - Khu nhà A", "02438521101", "BS.CKII Lê Hoàng Nam", "Hoạt động", "Khám và điều trị nội khoa tổng quát, bệnh mạn tính"},
                {"K02", "Khoa Tim mạch", "Tầng 3 - Khu nhà A", "02438521102", "BS.CKII Trần Quốc Tuấn", "Hoạt động", "Chẩn đoán, theo dõi tăng huyết áp, suy tim, mạch vành"},
                {"K03", "Khoa Nhi", "Tầng 1 - Khu nhà B", "02438521103", "TS.BS Phạm Thu Hương", "Hoạt động", "Khám và điều trị bệnh lý nhi khoa dưới 16 tuổi"},
                {"K04", "Khoa Ngoại tổng quát", "Tầng 4 - Khu nhà A", "02438521104", "ThS.BS Vũ Minh Đức", "Hoạt động", "Tiểu phẫu, phẫu thuật ngoại tiêu hóa - gan mật"},
                {"K05", "Khoa Xét nghiệm", "Tầng 1 - Khu nhà C", "02438521105", "BS.CKI Nguyễn Lan Phương", "Hoạt động", "Xét nghiệm huyết học, sinh hóa máu, vi sinh"},
                {"K06", "Khoa Đông y - PHCN", "Tầng 2 - Khu nhà B", "02438521106", "BS.CKI Trịnh Văn Hòa", "Tạm ngưng", "Đang bảo trì khu vật lý trị liệu"}
            },
            new String [] {
                "Mã khoa", "Tên khoa", "Vị trí", "Số điện thoại", "Trưởng khoa", "Trạng thái", "Mô tả chức năng"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrKhoa.setViewportView(tblKhoa);

        pnlDanhSachKhoa.add(scrKhoa);

        pnlBacSiThuocKhoa.setBackground(new java.awt.Color(255, 255, 255));
        pnlBacSiThuocKhoa.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), "Danh sách bác sĩ thuộc khoa đang chọn: K01 - Khoa Nội tổng hợp (4 bác sĩ)", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 13), new java.awt.Color(23, 107, 103)), javax.swing.BorderFactory.createEmptyBorder(6, 10, 8, 10))); // NOI18N
        pnlBacSiThuocKhoa.setLayout(new java.awt.BorderLayout());

        scrBacSiThuocKhoa.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)));

        tblBacSiThuocKhoa.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        tblBacSiThuocKhoa.setForeground(new java.awt.Color(36, 52, 71));
        tblBacSiThuocKhoa.setFillsViewportHeight(true);
        tblBacSiThuocKhoa.setGridColor(new java.awt.Color(213, 223, 229));
        tblBacSiThuocKhoa.setRowHeight(28);
        tblBacSiThuocKhoa.setSelectionBackground(new java.awt.Color(220, 239, 235));
        tblBacSiThuocKhoa.setSelectionForeground(new java.awt.Color(36, 52, 71));
        tblBacSiThuocKhoa.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"BS002", "BS.CKII Lê Hoàng Nam", "Trưởng khoa - Nội tổng quát", "0912340987", "namlh.bs@medicare.vn", "Đang làm việc"},
                {"BS008", "ThS.BS Nguyễn Thu Hà", "Nội tiêu hóa - Gan mật", "0983451209", "hant.bs@medicare.vn", "Đang làm việc"},
                {"BS009", "BS.CKI Phan Văn Khải", "Nội hô hấp", "0904887123", "khaipv.bs@medicare.vn", "Đang làm việc"},
                {"BS007", "BS. Đỗ Quang Huy", "Nội tiết - Đái tháo đường", "0915678901", "huydq.bs@medicare.vn", "Tạm nghỉ phép"}
            },
            new String [] {
                "Mã bác sĩ", "Họ và tên bác sĩ", "Chuyên môn", "Số điện thoại", "Email công vụ", "Trạng thái"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrBacSiThuocKhoa.setViewportView(tblBacSiThuocKhoa);

        pnlBacSiThuocKhoa.add(scrBacSiThuocKhoa);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlThongTinKhoa, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(pnlDanhSachKhoa, 0, 1132, Short.MAX_VALUE)
            .addComponent(pnlBacSiThuocKhoa, 0, 1132, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlThongTinKhoa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(pnlDanhSachKhoa, 0, 285, Short.MAX_VALUE)
                .addGap(8, 8, 8)
                .addComponent(pnlBacSiThuocKhoa, 0, 240, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCapNhat;
    private javax.swing.JButton btnLamMoi;
    private javax.swing.JButton btnThem;
    private javax.swing.JButton btnTimKiem;
    private javax.swing.JButton btnXoa;
    private javax.swing.JComboBox<String> cboLocTrangThai;
    private javax.swing.JComboBox<String> cboTrangThai;
    private javax.swing.JComboBox<String> cboTruongKhoa;
    private javax.swing.JLabel lblMaKhoa;
    private javax.swing.JLabel lblMoTa;
    private javax.swing.JLabel lblSoDienThoai;
    private javax.swing.JLabel lblTenKhoa;
    private javax.swing.JLabel lblTimKiem;
    private javax.swing.JLabel lblTrangThai;
    private javax.swing.JLabel lblTruongKhoa;
    private javax.swing.JLabel lblViTri;
    private javax.swing.JPanel pnlBacSiThuocKhoa;
    private javax.swing.JPanel pnlDanhSachKhoa;
    private javax.swing.JPanel pnlThongTinKhoa;
    private javax.swing.JScrollPane scrBacSiThuocKhoa;
    private javax.swing.JScrollPane scrKhoa;
    private javax.swing.JTable tblBacSiThuocKhoa;
    private javax.swing.JTable tblKhoa;
    private javax.swing.JTextField txtMaKhoa;
    private javax.swing.JTextField txtMoTa;
    private javax.swing.JTextField txtSoDienThoai;
    private javax.swing.JTextField txtTenKhoa;
    private javax.swing.JTextField txtTimKiem;
    private javax.swing.JTextField txtViTri;
    // End of variables declaration//GEN-END:variables
}
