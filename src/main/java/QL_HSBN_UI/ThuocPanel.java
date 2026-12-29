package QL_HSBN_UI;

/**
 * Giao dien ThuocPanel - He thong Quan ly Ho so Benh nhan MediCare.
 * Tuong thich 100% voi Apache NetBeans GUI Builder (Matisse).
 */
public class ThuocPanel extends javax.swing.JPanel {

    public ThuocPanel() {
        initComponents();
        UITheme.styleInputs(this);
        UITheme.styleTable(tblThuoc);
        UITheme.applyStatusRenderer(tblThuoc, 9);
        UITheme.setColumnWidths(tblThuoc, 72, 145, 135, 55, 80, 125, 92, 65, 98, 105);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlTimKiemThuoc = new javax.swing.JPanel();
        lblTimKiem = new javax.swing.JLabel();
        txtTimKiem = new javax.swing.JTextField();
        lblLocLoai = new javax.swing.JLabel();
        cboLocLoaiThuoc = new javax.swing.JComboBox<>();
        chkThuocSapHet = new javax.swing.JCheckBox();
        chkThuocHetHan = new javax.swing.JCheckBox();
        btnLocThuoc = new javax.swing.JButton();
        pnlDanhSachThuoc = new javax.swing.JPanel();
        scrThuoc = new javax.swing.JScrollPane();
        tblThuoc = new javax.swing.JTable();
        pnlThongTinThuoc = new javax.swing.JPanel();
        lblMaThuoc = new javax.swing.JLabel();
        txtMaThuoc = new javax.swing.JTextField();
        lblTenThuoc = new javax.swing.JLabel();
        txtTenThuoc = new javax.swing.JTextField();
        lblLoaiThuoc = new javax.swing.JLabel();
        cboLoaiThuoc = new javax.swing.JComboBox<>();
        lblDonViTinh = new javax.swing.JLabel();
        cboDonViTinh = new javax.swing.JComboBox<>();
        lblHamLuong = new javax.swing.JLabel();
        txtHamLuong = new javax.swing.JTextField();
        lblNhaSanXuat = new javax.swing.JLabel();
        txtNhaSanXuat = new javax.swing.JTextField();
        lblHanSuDung = new javax.swing.JLabel();
        txtHanSuDung = new javax.swing.JTextField();
        lblSoLuongTon = new javax.swing.JLabel();
        spnSoLuongTon = new javax.swing.JSpinner();
        lblDonGia = new javax.swing.JLabel();
        txtDonGia = new javax.swing.JTextField();
        btnThem = new javax.swing.JButton();
        btnCapNhat = new javax.swing.JButton();
        btnXoa = new javax.swing.JButton();
        btnLamMoi = new javax.swing.JButton();

        setBackground(new java.awt.Color(244, 246, 248));
        setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 12, 10, 12));

        pnlTimKiemThuoc.setBackground(new java.awt.Color(255, 255, 255));
        pnlTimKiemThuoc.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(8, 12, 8, 12)));

        lblTimKiem.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblTimKiem.setForeground(new java.awt.Color(36, 52, 71));
        lblTimKiem.setText("Tìm thuốc:");

        txtTimKiem.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtTimKiem.setForeground(new java.awt.Color(36, 52, 71));
        txtTimKiem.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtTimKiem.setPreferredSize(new java.awt.Dimension(190, 30));

        lblLocLoai.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblLocLoai.setForeground(new java.awt.Color(36, 52, 71));
        lblLocLoai.setText("Nhóm thuốc:");

        cboLocLoaiThuoc.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cboLocLoaiThuoc.setForeground(new java.awt.Color(36, 52, 71));
        cboLocLoaiThuoc.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tất cả loại thuốc", "Tim mạch - Huyết áp", "Kháng sinh", "Giảm đau - Hạ sốt", "Tiêu hóa - Dạ dày", "Đái tháo đường", "Vitamin & Khoáng chất" }));
        cboLocLoaiThuoc.setPreferredSize(new java.awt.Dimension(175, 30));

        chkThuocSapHet.setBackground(new java.awt.Color(255, 255, 255));
        chkThuocSapHet.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        chkThuocSapHet.setForeground(new java.awt.Color(36, 52, 71));
        chkThuocSapHet.setText("Thuốc sắp hết (< 50)");

        chkThuocHetHan.setBackground(new java.awt.Color(255, 255, 255));
        chkThuocHetHan.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        chkThuocHetHan.setForeground(new java.awt.Color(36, 52, 71));
        chkThuocHetHan.setText("Thuốc hết hạn");

        btnLocThuoc.setBackground(new java.awt.Color(23, 107, 103));
        btnLocThuoc.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnLocThuoc.setForeground(new java.awt.Color(255, 255, 255));
        btnLocThuoc.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/search.png"))); // NOI18N
        btnLocThuoc.setText("Lọc kho thuốc");
        btnLocThuoc.setBorder(javax.swing.BorderFactory.createEmptyBorder(6, 12, 6, 12));
        btnLocThuoc.setFocusPainted(false);
        btnLocThuoc.setIconTextGap(6);

        javax.swing.GroupLayout pnlTimKiemThuocLayout = new javax.swing.GroupLayout(pnlTimKiemThuoc);
        pnlTimKiemThuoc.setLayout(pnlTimKiemThuocLayout);
        pnlTimKiemThuocLayout.setHorizontalGroup(
            pnlTimKiemThuocLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTimKiemThuocLayout.createSequentialGroup()
                .addComponent(lblTimKiem)
                .addGap(6, 6, 6)
                .addComponent(txtTimKiem, 0, 1, Short.MAX_VALUE)
                .addGap(14, 14, 14)
                .addComponent(lblLocLoai)
                .addGap(6, 6, 6)
                .addComponent(cboLocLoaiThuoc, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16)
                .addComponent(chkThuocSapHet)
                .addGap(12, 12, 12)
                .addComponent(chkThuocHetHan)
                .addGap(14, 14, 14)
                .addComponent(btnLocThuoc))
        );
        pnlTimKiemThuocLayout.setVerticalGroup(
            pnlTimKiemThuocLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
            .addComponent(lblTimKiem)
            .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(lblLocLoai)
            .addComponent(cboLocLoaiThuoc, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(chkThuocSapHet)
            .addComponent(chkThuocHetHan)
            .addComponent(btnLocThuoc, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pnlDanhSachThuoc.setBackground(new java.awt.Color(255, 255, 255));
        pnlDanhSachThuoc.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), "Danh mục tồn kho dược phẩm & vật tư thuốc", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 13), new java.awt.Color(23, 107, 103)), javax.swing.BorderFactory.createEmptyBorder(6, 10, 8, 10))); // NOI18N
        pnlDanhSachThuoc.setLayout(new java.awt.BorderLayout());

        scrThuoc.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)));

        tblThuoc.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        tblThuoc.setForeground(new java.awt.Color(36, 52, 71));
        tblThuoc.setFillsViewportHeight(true);
        tblThuoc.setGridColor(new java.awt.Color(213, 223, 229));
        tblThuoc.setRowHeight(28);
        tblThuoc.setSelectionBackground(new java.awt.Color(220, 239, 235));
        tblThuoc.setSelectionForeground(new java.awt.Color(36, 52, 71));
        tblThuoc.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"TH001", "Amlodipin Stada", "Tim mạch - Huyết áp", "Viên", "5mg", "Stada Việt Nam", "15/09/2028", "450", "2.500", "Đủ tồn"},
                {"TH002", "Losartan Kali", "Tim mạch - Huyết áp", "Viên", "50mg", "Dược Hậu Giang", "20/11/2027", "380", "4.200", "Đủ tồn"},
                {"TH003", "Augmentin", "Kháng sinh", "Viên", "625mg", "GSK Anh Quốc", "10/06/2027", "32", "18.500", "Sắp hết tồn"},
                {"TH004", "Atorvastatin", "Tim mạch - Huyết áp", "Viên", "10mg", "Pymepharco", "30/08/2028", "520", "5.500", "Đủ tồn"},
                {"TH005", "Esomeprazol", "Tiêu hóa - Dạ dày", "Viên", "40mg", "AstraZeneca", "12/10/2026", "115", "14.000", "Hết hạn"},
                {"TH006", "Metformin Stella", "Đái tháo đường", "Viên", "850mg", "Stellapharm", "01/05/2028", "640", "2.200", "Đủ tồn"},
                {"TH007", "Efferalgan Codein", "Giảm đau - Hạ sốt", "Viên", "500mg", "UPSA Pháp", "18/03/2027", "24", "6.800", "Sắp hết tồn"},
                {"TH008", "Magnesi - Vitamin B6", "Vitamin & Khoáng chất", "Viên", "470mg/5mg", "Sanofi Việt Nam", "25/12/2028", "890", "1.800", "Đủ tồn"}
            },
            new String [] {
                "Mã thuốc", "Tên thuốc", "Loại thuốc", "ĐVT", "Hàm lượng", "Nhà sản xuất", "Hạn sử dụng", "SL tồn", "Đơn giá (VNĐ)", "Tình trạng kho"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrThuoc.setViewportView(tblThuoc);

        pnlDanhSachThuoc.add(scrThuoc, java.awt.BorderLayout.CENTER);

        pnlThongTinThuoc.setBackground(new java.awt.Color(255, 255, 255));
        pnlThongTinThuoc.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), "Thông tin chi tiết thuốc & cập nhật kho (3 cột)", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 13), new java.awt.Color(23, 107, 103)), javax.swing.BorderFactory.createEmptyBorder(8, 12, 8, 12))); // NOI18N

        lblMaThuoc.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblMaThuoc.setForeground(new java.awt.Color(36, 52, 71));
        lblMaThuoc.setText("<html><nobr>Mã thuốc <font color='#D9534F'>*</font></nobr></html>");

        txtMaThuoc.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtMaThuoc.setForeground(new java.awt.Color(36, 52, 71));
        txtMaThuoc.setText("TH001");
        txtMaThuoc.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtMaThuoc.setPreferredSize(new java.awt.Dimension(160, 30));

        lblTenThuoc.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblTenThuoc.setForeground(new java.awt.Color(36, 52, 71));
        lblTenThuoc.setText("<html><nobr>Tên thuốc <font color='#D9534F'>*</font></nobr></html>");

        txtTenThuoc.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtTenThuoc.setForeground(new java.awt.Color(36, 52, 71));
        txtTenThuoc.setText("Amlodipin Stada");
        txtTenThuoc.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtTenThuoc.setPreferredSize(new java.awt.Dimension(160, 30));

        lblLoaiThuoc.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblLoaiThuoc.setForeground(new java.awt.Color(36, 52, 71));
        lblLoaiThuoc.setText("<html><nobr>Loại thuốc <font color='#D9534F'>*</font></nobr></html>");

        cboLoaiThuoc.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cboLoaiThuoc.setForeground(new java.awt.Color(36, 52, 71));
        cboLoaiThuoc.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tim mạch - Huyết áp", "Kháng sinh", "Giảm đau - Hạ sốt", "Tiêu hóa - Dạ dày", "Đái tháo đường", "Vitamin & Khoáng chất" }));
        cboLoaiThuoc.setPreferredSize(new java.awt.Dimension(160, 30));

        lblDonViTinh.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblDonViTinh.setForeground(new java.awt.Color(36, 52, 71));
        lblDonViTinh.setText("<html><nobr>Đơn vị tính <font color='#D9534F'>*</font></nobr></html>");

        cboDonViTinh.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cboDonViTinh.setForeground(new java.awt.Color(36, 52, 71));
        cboDonViTinh.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Viên", "Vỉ", "Hộp", "Ống", "Chai", "Gói" }));
        cboDonViTinh.setPreferredSize(new java.awt.Dimension(160, 30));

        lblHamLuong.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblHamLuong.setForeground(new java.awt.Color(36, 52, 71));
        lblHamLuong.setText("Hàm lượng");

        txtHamLuong.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtHamLuong.setForeground(new java.awt.Color(36, 52, 71));
        txtHamLuong.setText("5mg");
        txtHamLuong.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtHamLuong.setPreferredSize(new java.awt.Dimension(160, 30));

        lblNhaSanXuat.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblNhaSanXuat.setForeground(new java.awt.Color(36, 52, 71));
        lblNhaSanXuat.setText("Nhà sản xuất");

        txtNhaSanXuat.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtNhaSanXuat.setForeground(new java.awt.Color(36, 52, 71));
        txtNhaSanXuat.setText("Stada Việt Nam");
        txtNhaSanXuat.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtNhaSanXuat.setPreferredSize(new java.awt.Dimension(160, 30));

        lblHanSuDung.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblHanSuDung.setForeground(new java.awt.Color(36, 52, 71));
        lblHanSuDung.setText("<html><nobr>Hạn sử dụng <font color='#D9534F'>*</font></nobr></html>");

        txtHanSuDung.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtHanSuDung.setForeground(new java.awt.Color(36, 52, 71));
        txtHanSuDung.setText("15/09/2028");
        txtHanSuDung.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtHanSuDung.setPreferredSize(new java.awt.Dimension(160, 30));

        lblSoLuongTon.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblSoLuongTon.setForeground(new java.awt.Color(36, 52, 71));
        lblSoLuongTon.setText("<html><nobr>Số lượng tồn <font color='#D9534F'>*</font></nobr></html>");

        spnSoLuongTon.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        spnSoLuongTon.setModel(new javax.swing.SpinnerNumberModel(450, 0, null, 1));
        spnSoLuongTon.setPreferredSize(new java.awt.Dimension(100, 30));

        lblDonGia.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblDonGia.setForeground(new java.awt.Color(36, 52, 71));
        lblDonGia.setText("<html><nobr>Đơn giá (VNĐ) <font color='#D9534F'>*</font></nobr></html>");

        txtDonGia.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtDonGia.setForeground(new java.awt.Color(36, 52, 71));
        txtDonGia.setText("2500");
        txtDonGia.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtDonGia.setPreferredSize(new java.awt.Dimension(160, 30));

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

        javax.swing.GroupLayout pnlThongTinThuocLayout = new javax.swing.GroupLayout(pnlThongTinThuoc);
        pnlThongTinThuoc.setLayout(pnlThongTinThuocLayout);
        pnlThongTinThuocLayout.setHorizontalGroup(
            pnlThongTinThuocLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlThongTinThuocLayout.createSequentialGroup()
                .addGroup(pnlThongTinThuocLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblMaThuoc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTenThuoc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblLoaiThuoc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(pnlThongTinThuocLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtMaThuoc, 0, 1, Short.MAX_VALUE)
                    .addComponent(txtTenThuoc, 0, 1, Short.MAX_VALUE)
                    .addComponent(cboLoaiThuoc, 0, 1, Short.MAX_VALUE))
                .addGap(20, 20, 20)
                .addGroup(pnlThongTinThuocLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblDonViTinh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblHamLuong)
                    .addComponent(lblNhaSanXuat))
                .addGap(8, 8, 8)
                .addGroup(pnlThongTinThuocLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(cboDonViTinh, 0, 1, Short.MAX_VALUE)
                    .addComponent(txtHamLuong, 0, 1, Short.MAX_VALUE)
                    .addComponent(txtNhaSanXuat, 0, 1, Short.MAX_VALUE))
                .addGap(20, 20, 20)
                .addGroup(pnlThongTinThuocLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblHanSuDung, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblSoLuongTon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblDonGia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(pnlThongTinThuocLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtHanSuDung, 0, 1, Short.MAX_VALUE)
                    .addComponent(spnSoLuongTon, 0, 1, Short.MAX_VALUE)
                    .addComponent(txtDonGia, 0, 1, Short.MAX_VALUE)))
            .addGroup(pnlThongTinThuocLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(btnThem)
                .addGap(8, 8, 8)
                .addComponent(btnCapNhat)
                .addGap(8, 8, 8)
                .addComponent(btnXoa)
                .addGap(8, 8, 8)
                .addComponent(btnLamMoi))
        );
        pnlThongTinThuocLayout.setVerticalGroup(
            pnlThongTinThuocLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlThongTinThuocLayout.createSequentialGroup()
                .addGroup(pnlThongTinThuocLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblMaThuoc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtMaThuoc, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblDonViTinh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cboDonViTinh, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblHanSuDung, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtHanSuDung, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(pnlThongTinThuocLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTenThuoc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtTenThuoc, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblHamLuong)
                    .addComponent(txtHamLuong, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblSoLuongTon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(spnSoLuongTon, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(pnlThongTinThuocLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblLoaiThuoc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cboLoaiThuoc, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblNhaSanXuat)
                    .addComponent(txtNhaSanXuat, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblDonGia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtDonGia, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(pnlThongTinThuocLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnThem, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCapNhat, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnXoa, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnLamMoi, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlTimKiemThuoc, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(pnlDanhSachThuoc, 0, 1157, Short.MAX_VALUE)
            .addComponent(pnlThongTinThuoc, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlTimKiemThuoc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(pnlDanhSachThuoc, 0, 387, Short.MAX_VALUE)
                .addGap(8, 8, 8)
                .addComponent(pnlThongTinThuoc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCapNhat;
    private javax.swing.JButton btnLamMoi;
    private javax.swing.JButton btnLocThuoc;
    private javax.swing.JButton btnThem;
    private javax.swing.JButton btnXoa;
    private javax.swing.JComboBox<String> cboDonViTinh;
    private javax.swing.JComboBox<String> cboLoaiThuoc;
    private javax.swing.JComboBox<String> cboLocLoaiThuoc;
    private javax.swing.JCheckBox chkThuocHetHan;
    private javax.swing.JCheckBox chkThuocSapHet;
    private javax.swing.JLabel lblDonGia;
    private javax.swing.JLabel lblDonViTinh;
    private javax.swing.JLabel lblHamLuong;
    private javax.swing.JLabel lblHanSuDung;
    private javax.swing.JLabel lblLoaiThuoc;
    private javax.swing.JLabel lblLocLoai;
    private javax.swing.JLabel lblMaThuoc;
    private javax.swing.JLabel lblNhaSanXuat;
    private javax.swing.JLabel lblSoLuongTon;
    private javax.swing.JLabel lblTenThuoc;
    private javax.swing.JLabel lblTimKiem;
    private javax.swing.JPanel pnlDanhSachThuoc;
    private javax.swing.JPanel pnlThongTinThuoc;
    private javax.swing.JPanel pnlTimKiemThuoc;
    private javax.swing.JScrollPane scrThuoc;
    private javax.swing.JSpinner spnSoLuongTon;
    private javax.swing.JTable tblThuoc;
    private javax.swing.JTextField txtDonGia;
    private javax.swing.JTextField txtHamLuong;
    private javax.swing.JTextField txtHanSuDung;
    private javax.swing.JTextField txtMaThuoc;
    private javax.swing.JTextField txtNhaSanXuat;
    private javax.swing.JTextField txtTenThuoc;
    private javax.swing.JTextField txtTimKiem;
    // End of variables declaration//GEN-END:variables
}
