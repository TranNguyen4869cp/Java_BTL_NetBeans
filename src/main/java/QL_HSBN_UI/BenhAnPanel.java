package QL_HSBN_UI;


public class BenhAnPanel extends javax.swing.JPanel {

    public BenhAnPanel() {
        initComponents();
        UITheme.styleInputs(this);
        UITheme.styleTable(tblDanhSachBenhAn);
        UITheme.setColumnWidths(tblDanhSachBenhAn, 68, 68, 112, 82, 135);
        UITheme.styleTable(tblTabXetNghiem);
        UITheme.applyStatusRenderer(tblTabXetNghiem, 6);
        UITheme.styleTable(tblTabDonThuoc);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlDanhSachBenhAn = new javax.swing.JPanel();
        txtTimKiem = new javax.swing.JTextField();
        cboLocBenhAn = new javax.swing.JComboBox<>();
        btnTimKiem = new javax.swing.JButton();
        scrDanhSachBenhAn = new javax.swing.JScrollPane();
        tblDanhSachBenhAn = new javax.swing.JTable();
        pnlChiTietBenhAn = new javax.swing.JPanel();
        tabChiTietBenhAn = new javax.swing.JTabbedPane();
        pnlTabThongTinBenhAn = new javax.swing.JPanel();
        lblMaBenhAn = new javax.swing.JLabel();
        txtMaBenhAn = new javax.swing.JTextField();
        lblMaPhieuKham = new javax.swing.JLabel();
        cboMaPhieuKham = new javax.swing.JComboBox<>();
        lblNgayTaiKham = new javax.swing.JLabel();
        txtNgayTaiKham = new javax.swing.JTextField();
        lblChanDoan = new javax.swing.JLabel();
        scrChanDoan = new javax.swing.JScrollPane();
        txtChanDoan = new javax.swing.JTextArea();
        lblKetLuan = new javax.swing.JLabel();
        scrKetLuan = new javax.swing.JScrollPane();
        txtKetLuan = new javax.swing.JTextArea();
        lblPhuongPhapDieuTri = new javax.swing.JLabel();
        scrPhuongPhapDieuTri = new javax.swing.JScrollPane();
        txtPhuongPhapDieuTri = new javax.swing.JTextArea();
        lblLoiDan = new javax.swing.JLabel();
        scrLoiDan = new javax.swing.JScrollPane();
        txtLoiDan = new javax.swing.JTextArea();
        lblGhiChu = new javax.swing.JLabel();
        scrGhiChu = new javax.swing.JScrollPane();
        txtGhiChu = new javax.swing.JTextArea();
        pnlTabKetQuaXetNghiem = new javax.swing.JPanel();
        lblThongTinTabXN = new javax.swing.JLabel();
        scrTabXetNghiem = new javax.swing.JScrollPane();
        tblTabXetNghiem = new javax.swing.JTable();
        pnlTabDonThuoc = new javax.swing.JPanel();
        lblThongTinTabDT = new javax.swing.JLabel();
        scrTabDonThuoc = new javax.swing.JScrollPane();
        tblTabDonThuoc = new javax.swing.JTable();
        btnThem = new javax.swing.JButton();
        btnCapNhat = new javax.swing.JButton();
        btnXoa = new javax.swing.JButton();
        btnLamMoi = new javax.swing.JButton();

        setBackground(new java.awt.Color(244, 246, 248));
        setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 12, 10, 12));

        pnlDanhSachBenhAn.setBackground(new java.awt.Color(255, 255, 255));
        pnlDanhSachBenhAn.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), "Danh sách hồ sơ bệnh án", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 13), new java.awt.Color(23, 107, 103)), javax.swing.BorderFactory.createEmptyBorder(10, 10, 12, 10))); // NOI18N

        txtTimKiem.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtTimKiem.setForeground(new java.awt.Color(36, 52, 71));
        txtTimKiem.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtTimKiem.setPreferredSize(new java.awt.Dimension(155, 30));

        cboLocBenhAn.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cboLocBenhAn.setForeground(new java.awt.Color(36, 52, 71));
        cboLocBenhAn.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tất cả hồ sơ", "Hẹn tái khám", "Hoàn thành" }));
        cboLocBenhAn.setPreferredSize(new java.awt.Dimension(125, 30));

        btnTimKiem.setBackground(new java.awt.Color(23, 107, 103));
        btnTimKiem.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnTimKiem.setForeground(new java.awt.Color(255, 255, 255));
        btnTimKiem.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/search.png"))); // NOI18N
        btnTimKiem.setText("Tìm");
        btnTimKiem.setBorder(javax.swing.BorderFactory.createEmptyBorder(6, 12, 6, 12));
        btnTimKiem.setFocusPainted(false);
        btnTimKiem.setIconTextGap(6);

        scrDanhSachBenhAn.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)));

        tblDanhSachBenhAn.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        tblDanhSachBenhAn.setForeground(new java.awt.Color(36, 52, 71));
        tblDanhSachBenhAn.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"BA261201", "PK261201", "Nguyễn Văn Hải", "18/12/2026", "Tăng huyết áp độ 1 (I10)"},
                {"BA261202", "PK261202", "Trần Thị Mai Anh", "18/12/2026", "Viêm dạ dày trào ngược (K21)"},
                {"BA261203", "PK261203", "Lê Quang Vinh", "18/12/2026", "Đái tháo đường type 2 (E11)"},
                {"BA261204", "PK261189", "Phạm Hoàng Yến", "15/12/2026", "Viêm phế quản cấp (J20)"},
                {"BA261205", "PK261175", "Vũ Đình Trọng", "12/12/2026", "Thiếu máu cơ tim cục bộ (I25)"},
                {"BA261206", "PK261162", "Hoàng Minh Đức", "10/12/2026", "Sỏi túi mật không biến chứng (K80)"},
                {"BA261207", "PK261140", "Đặng Thu Thảo", "05/12/2026", "Viêm mũi xoang dị ứng (J30)"}
            },
            new String [] {
                "Mã BA", "Mã PK", "Bệnh nhân", "Ngày lập", "Chẩn đoán chính"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblDanhSachBenhAn.setFillsViewportHeight(true);
        tblDanhSachBenhAn.setGridColor(new java.awt.Color(213, 223, 229));
        tblDanhSachBenhAn.setRowHeight(28);
        tblDanhSachBenhAn.setSelectionBackground(new java.awt.Color(220, 239, 235));
        tblDanhSachBenhAn.setSelectionForeground(new java.awt.Color(36, 52, 71));
        scrDanhSachBenhAn.setViewportView(tblDanhSachBenhAn);

        javax.swing.GroupLayout pnlDanhSachBenhAnLayout = new javax.swing.GroupLayout(pnlDanhSachBenhAn);
        pnlDanhSachBenhAn.setLayout(pnlDanhSachBenhAnLayout);
        pnlDanhSachBenhAnLayout.setHorizontalGroup(
            pnlDanhSachBenhAnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDanhSachBenhAnLayout.createSequentialGroup()
                .addComponent(txtTimKiem, 0, 189, Short.MAX_VALUE)
                .addGap(6, 6, 6)
                .addComponent(cboLocBenhAn, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(btnTimKiem))
            .addComponent(scrDanhSachBenhAn, 0, 100, Short.MAX_VALUE)
        );
        pnlDanhSachBenhAnLayout.setVerticalGroup(
            pnlDanhSachBenhAnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDanhSachBenhAnLayout.createSequentialGroup()
                .addGroup(pnlDanhSachBenhAnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cboLocBenhAn, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addComponent(scrDanhSachBenhAn, 0, 588, Short.MAX_VALUE))
        );

        pnlChiTietBenhAn.setBackground(new java.awt.Color(255, 255, 255));
        pnlChiTietBenhAn.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), "Hồ sơ bệnh án điện tử chi tiết", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 13), new java.awt.Color(23, 107, 103)), javax.swing.BorderFactory.createEmptyBorder(8, 12, 12, 12))); // NOI18N

        tabChiTietBenhAn.setBackground(new java.awt.Color(255, 255, 255));
        tabChiTietBenhAn.setForeground(new java.awt.Color(36, 52, 71));
        tabChiTietBenhAn.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N

        pnlTabThongTinBenhAn.setBackground(new java.awt.Color(255, 255, 255));
        pnlTabThongTinBenhAn.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 12, 10, 12));

        lblMaBenhAn.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblMaBenhAn.setForeground(new java.awt.Color(36, 52, 71));
        lblMaBenhAn.setText("<html><nobr>Mã bệnh án <font color='#D9534F'>*</font></nobr></html>");

        txtMaBenhAn.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtMaBenhAn.setForeground(new java.awt.Color(36, 52, 71));
        txtMaBenhAn.setText("BA261201");
        txtMaBenhAn.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtMaBenhAn.setPreferredSize(new java.awt.Dimension(160, 30));

        lblMaPhieuKham.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblMaPhieuKham.setForeground(new java.awt.Color(36, 52, 71));
        lblMaPhieuKham.setText("<html><nobr>Mã phiếu khám <font color='#D9534F'>*</font></nobr></html>");

        cboMaPhieuKham.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cboMaPhieuKham.setForeground(new java.awt.Color(36, 52, 71));
        cboMaPhieuKham.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "PK261201 - Nguyễn Văn Hải (18/12/2026)", "PK261202 - Trần Thị Mai Anh (18/12/2026)", "PK261203 - Lê Quang Vinh (18/12/2026)" }));
        cboMaPhieuKham.setPreferredSize(new java.awt.Dimension(160, 30));

        lblNgayTaiKham.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblNgayTaiKham.setForeground(new java.awt.Color(36, 52, 71));
        lblNgayTaiKham.setText("Ngày tái khám");

        txtNgayTaiKham.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtNgayTaiKham.setForeground(new java.awt.Color(36, 52, 71));
        txtNgayTaiKham.setText("18/01/2027");
        txtNgayTaiKham.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtNgayTaiKham.setPreferredSize(new java.awt.Dimension(160, 30));

        lblChanDoan.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblChanDoan.setForeground(new java.awt.Color(36, 52, 71));
        lblChanDoan.setText("<html><nobr>Chẩn đoán xác định <font color='#D9534F'>*</font></nobr></html>");

        scrChanDoan.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)));

        txtChanDoan.setColumns(18);
        txtChanDoan.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtChanDoan.setForeground(new java.awt.Color(36, 52, 71));
        txtChanDoan.setLineWrap(true);
        txtChanDoan.setRows(2);
        txtChanDoan.setText("I10 - Tăng huyết áp vô căn giai đoạn 1; Rối loạn chuyển hóa lipoprotein nhẹ.");
        txtChanDoan.setWrapStyleWord(true);
        txtChanDoan.setBorder(javax.swing.BorderFactory.createEmptyBorder(4, 6, 4, 6));
        scrChanDoan.setViewportView(txtChanDoan);

        lblKetLuan.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblKetLuan.setForeground(new java.awt.Color(36, 52, 71));
        lblKetLuan.setText("<html><nobr>Kết luận lâm sàng <font color='#D9534F'>*</font></nobr></html>");

        scrKetLuan.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)));

        txtKetLuan.setColumns(18);
        txtKetLuan.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtKetLuan.setForeground(new java.awt.Color(36, 52, 71));
        txtKetLuan.setLineWrap(true);
        txtKetLuan.setRows(2);
        txtKetLuan.setText("Huyết áp tâm thu tăng (145/90 mmHg), nhịp tim đều 78 lần/phút, chưa có tổn thương cơ quan đích.");
        txtKetLuan.setWrapStyleWord(true);
        txtKetLuan.setBorder(javax.swing.BorderFactory.createEmptyBorder(4, 6, 4, 6));
        scrKetLuan.setViewportView(txtKetLuan);

        lblPhuongPhapDieuTri.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblPhuongPhapDieuTri.setForeground(new java.awt.Color(36, 52, 71));
        lblPhuongPhapDieuTri.setText("<html><nobr>Phương pháp điều trị <font color='#D9534F'>*</font></nobr></html>");

        scrPhuongPhapDieuTri.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)));

        txtPhuongPhapDieuTri.setColumns(18);
        txtPhuongPhapDieuTri.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtPhuongPhapDieuTri.setForeground(new java.awt.Color(36, 52, 71));
        txtPhuongPhapDieuTri.setLineWrap(true);
        txtPhuongPhapDieuTri.setRows(2);
        txtPhuongPhapDieuTri.setText("Điều trị nội khoa ngoại trú: kiểm soát huyết áp bằng Amlodipin 5mg phối hợp Losartan 50mg.");
        txtPhuongPhapDieuTri.setWrapStyleWord(true);
        txtPhuongPhapDieuTri.setBorder(javax.swing.BorderFactory.createEmptyBorder(4, 6, 4, 6));
        scrPhuongPhapDieuTri.setViewportView(txtPhuongPhapDieuTri);

        lblLoiDan.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblLoiDan.setForeground(new java.awt.Color(36, 52, 71));
        lblLoiDan.setText("Lời dặn của bác sĩ");

        scrLoiDan.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)));

        txtLoiDan.setColumns(18);
        txtLoiDan.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtLoiDan.setForeground(new java.awt.Color(36, 52, 71));
        txtLoiDan.setLineWrap(true);
        txtLoiDan.setRows(2);
        txtLoiDan.setText("Ăn nhạt (< 5g muối/ngày), hạn chế rượu bia, tập thể dục nhẹ 30 phút mỗi ngày, đo HA sáng - tối.");
        txtLoiDan.setWrapStyleWord(true);
        txtLoiDan.setBorder(javax.swing.BorderFactory.createEmptyBorder(4, 6, 4, 6));
        scrLoiDan.setViewportView(txtLoiDan);

        lblGhiChu.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblGhiChu.setForeground(new java.awt.Color(36, 52, 71));
        lblGhiChu.setText("Ghi chú hồ sơ");

        scrGhiChu.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)));

        txtGhiChu.setColumns(18);
        txtGhiChu.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtGhiChu.setForeground(new java.awt.Color(36, 52, 71));
        txtGhiChu.setLineWrap(true);
        txtGhiChu.setRows(2);
        txtGhiChu.setText("Bệnh nhân có tiền sử dị ứng kháng sinh nhóm Penicillin.");
        txtGhiChu.setWrapStyleWord(true);
        txtGhiChu.setBorder(javax.swing.BorderFactory.createEmptyBorder(4, 6, 4, 6));
        scrGhiChu.setViewportView(txtGhiChu);

        javax.swing.GroupLayout pnlTabThongTinBenhAnLayout = new javax.swing.GroupLayout(pnlTabThongTinBenhAn);
        pnlTabThongTinBenhAn.setLayout(pnlTabThongTinBenhAnLayout);
        pnlTabThongTinBenhAnLayout.setHorizontalGroup(
            pnlTabThongTinBenhAnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTabThongTinBenhAnLayout.createSequentialGroup()
                .addComponent(lblMaBenhAn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(txtMaBenhAn, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(lblMaPhieuKham, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(cboMaPhieuKham, 0, 1, Short.MAX_VALUE)
                .addGap(12, 12, 12)
                .addComponent(lblNgayTaiKham)
                .addGap(6, 6, 6)
                .addComponent(txtNgayTaiKham, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(pnlTabThongTinBenhAnLayout.createSequentialGroup()
                .addGroup(pnlTabThongTinBenhAnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblChanDoan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblKetLuan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblPhuongPhapDieuTri, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblLoiDan)
                    .addComponent(lblGhiChu))
                .addGap(10, 10, 10)
                .addGroup(pnlTabThongTinBenhAnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(scrChanDoan, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(scrKetLuan, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(scrPhuongPhapDieuTri, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(scrLoiDan, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(scrGhiChu, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        pnlTabThongTinBenhAnLayout.setVerticalGroup(
            pnlTabThongTinBenhAnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTabThongTinBenhAnLayout.createSequentialGroup()
                .addGroup(pnlTabThongTinBenhAnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblMaBenhAn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtMaBenhAn, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblMaPhieuKham, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cboMaPhieuKham, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblNgayTaiKham)
                    .addComponent(txtNgayTaiKham, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(pnlTabThongTinBenhAnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblChanDoan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(scrChanDoan, 0, 0, Short.MAX_VALUE))
                .addGap(8, 8, 8)
                .addGroup(pnlTabThongTinBenhAnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblKetLuan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(scrKetLuan, 0, 0, Short.MAX_VALUE))
                .addGap(8, 8, 8)
                .addGroup(pnlTabThongTinBenhAnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblPhuongPhapDieuTri, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(scrPhuongPhapDieuTri, 0, 0, Short.MAX_VALUE))
                .addGap(8, 8, 8)
                .addGroup(pnlTabThongTinBenhAnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblLoiDan)
                    .addComponent(scrLoiDan, 0, 0, Short.MAX_VALUE))
                .addGap(8, 8, 8)
                .addGroup(pnlTabThongTinBenhAnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblGhiChu)
                    .addComponent(scrGhiChu, 0, 0, Short.MAX_VALUE)))
        );

        tabChiTietBenhAn.addTab("Thông tin bệnh án", pnlTabThongTinBenhAn);

        pnlTabKetQuaXetNghiem.setBackground(new java.awt.Color(255, 255, 255));
        pnlTabKetQuaXetNghiem.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 12, 10, 12));

        lblThongTinTabXN.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblThongTinTabXN.setForeground(new java.awt.Color(23, 107, 103));
        lblThongTinTabXN.setText("Tổng hợp kết quả cận lâm sàng thuộc bệnh án BA261201 - Bệnh nhân: Nguyễn Văn Hải");

        scrTabXetNghiem.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)));

        tblTabXetNghiem.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        tblTabXetNghiem.setForeground(new java.awt.Color(36, 52, 71));
        tblTabXetNghiem.setFillsViewportHeight(true);
        tblTabXetNghiem.setGridColor(new java.awt.Color(213, 223, 229));
        tblTabXetNghiem.setRowHeight(28);
        tblTabXetNghiem.setSelectionBackground(new java.awt.Color(220, 239, 235));
        tblTabXetNghiem.setSelectionForeground(new java.awt.Color(36, 52, 71));
        tblTabXetNghiem.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"XN261201", "Cholesterol toàn phần", "18/12/2026", "5.8", "mmol/L", "3.9 - 5.2", "Cảnh báo tăng nhẹ"},
                {"XN261202", "Định lượng Creatinin máu", "18/12/2026", "88", "µmol/L", "62 - 106", "Bình thường"},
                {"XN261203", "Định lượng Glucose máu đói", "18/12/2026", "5.4", "mmol/L", "3.9 - 6.4", "Bình thường"},
                {"XN261204", "Điện tâm đồ 12 chuyển đạo", "18/12/2026", "Nhịp xoang 78 ck/p", "ck/phút", "60 - 100", "Bình thường"}
            },
            new String [] {
                "Mã XN", "Tên xét nghiệm", "Ngày thực hiện", "Kết quả", "Đơn vị", "Tham chiếu", "Đánh giá"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrTabXetNghiem.setViewportView(tblTabXetNghiem);

        javax.swing.GroupLayout pnlTabKetQuaXetNghiemLayout = new javax.swing.GroupLayout(pnlTabKetQuaXetNghiem);
        pnlTabKetQuaXetNghiem.setLayout(pnlTabKetQuaXetNghiemLayout);
        pnlTabKetQuaXetNghiemLayout.setHorizontalGroup(
            pnlTabKetQuaXetNghiemLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblThongTinTabXN)
            .addComponent(scrTabXetNghiem, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        pnlTabKetQuaXetNghiemLayout.setVerticalGroup(
            pnlTabKetQuaXetNghiemLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTabKetQuaXetNghiemLayout.createSequentialGroup()
                .addComponent(lblThongTinTabXN)
                .addGap(8, 8, 8)
                .addComponent(scrTabXetNghiem, 0, 0, Short.MAX_VALUE))
        );

        tabChiTietBenhAn.addTab("Kết quả xét nghiệm", pnlTabKetQuaXetNghiem);

        pnlTabDonThuoc.setBackground(new java.awt.Color(255, 255, 255));
        pnlTabDonThuoc.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 12, 10, 12));

        lblThongTinTabDT.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblThongTinTabDT.setForeground(new java.awt.Color(23, 107, 103));
        lblThongTinTabDT.setText("Đơn thuốc điều trị ngoại trú DT261201 thuộc bệnh án BA261201 (30 ngày)");

        scrTabDonThuoc.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)));

        tblTabDonThuoc.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        tblTabDonThuoc.setForeground(new java.awt.Color(36, 52, 71));
        tblTabDonThuoc.setFillsViewportHeight(true);
        tblTabDonThuoc.setGridColor(new java.awt.Color(213, 223, 229));
        tblTabDonThuoc.setRowHeight(28);
        tblTabDonThuoc.setSelectionBackground(new java.awt.Color(220, 239, 235));
        tblTabDonThuoc.setSelectionForeground(new java.awt.Color(36, 52, 71));
        tblTabDonThuoc.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"TH001", "Amlodipin Stada 5mg", "Viên", "30", "Ngày 1 viên buổi sáng", "Uống sau ăn sáng", "30"},
                {"TH002", "Losartan 50mg", "Viên", "30", "Ngày 1 viên buổi sáng", "Uống sau ăn sáng", "30"},
                {"TH004", "Atorvastatin 10mg", "Viên", "30", "Ngày 1 viên buổi tối", "Uống sau ăn tối", "30"}
            },
            new String [] {
                "Mã thuốc", "Tên thuốc & Hàm lượng", "ĐVT", "Số lượng", "Liều dùng", "Cách sử dụng", "Số ngày"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrTabDonThuoc.setViewportView(tblTabDonThuoc);

        javax.swing.GroupLayout pnlTabDonThuocLayout = new javax.swing.GroupLayout(pnlTabDonThuoc);
        pnlTabDonThuoc.setLayout(pnlTabDonThuocLayout);
        pnlTabDonThuocLayout.setHorizontalGroup(
            pnlTabDonThuocLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblThongTinTabDT)
            .addComponent(scrTabDonThuoc, 0, 674, Short.MAX_VALUE)
        );
        pnlTabDonThuocLayout.setVerticalGroup(
            pnlTabDonThuocLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTabDonThuocLayout.createSequentialGroup()
                .addComponent(lblThongTinTabDT)
                .addGap(8, 8, 8)
                .addComponent(scrTabDonThuoc, 0, 0, Short.MAX_VALUE))
        );

        tabChiTietBenhAn.addTab("Đơn thuốc", pnlTabDonThuoc);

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

        javax.swing.GroupLayout pnlChiTietBenhAnLayout = new javax.swing.GroupLayout(pnlChiTietBenhAn);
        pnlChiTietBenhAn.setLayout(pnlChiTietBenhAnLayout);
        pnlChiTietBenhAnLayout.setHorizontalGroup(
            pnlChiTietBenhAnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabChiTietBenhAn, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(pnlChiTietBenhAnLayout.createSequentialGroup()
                .addComponent(btnThem)
                .addGap(8, 8, 8)
                .addComponent(btnCapNhat)
                .addGap(8, 8, 8)
                .addComponent(btnXoa)
                .addGap(8, 8, 8)
                .addComponent(btnLamMoi)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        pnlChiTietBenhAnLayout.setVerticalGroup(
            pnlChiTietBenhAnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlChiTietBenhAnLayout.createSequentialGroup()
                .addComponent(tabChiTietBenhAn, 0, 588, Short.MAX_VALUE)
                .addGap(10, 10, 10)
                .addGroup(pnlChiTietBenhAnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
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
                .addComponent(pnlDanhSachBenhAn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(pnlChiTietBenhAn, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlDanhSachBenhAn, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(pnlChiTietBenhAn, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCapNhat;
    private javax.swing.JButton btnLamMoi;
    private javax.swing.JButton btnThem;
    private javax.swing.JButton btnTimKiem;
    private javax.swing.JButton btnXoa;
    private javax.swing.JComboBox<String> cboLocBenhAn;
    private javax.swing.JComboBox<String> cboMaPhieuKham;
    private javax.swing.JLabel lblChanDoan;
    private javax.swing.JLabel lblGhiChu;
    private javax.swing.JLabel lblKetLuan;
    private javax.swing.JLabel lblLoiDan;
    private javax.swing.JLabel lblMaBenhAn;
    private javax.swing.JLabel lblMaPhieuKham;
    private javax.swing.JLabel lblNgayTaiKham;
    private javax.swing.JLabel lblPhuongPhapDieuTri;
    private javax.swing.JLabel lblThongTinTabDT;
    private javax.swing.JLabel lblThongTinTabXN;
    private javax.swing.JPanel pnlChiTietBenhAn;
    private javax.swing.JPanel pnlDanhSachBenhAn;
    private javax.swing.JPanel pnlTabDonThuoc;
    private javax.swing.JPanel pnlTabKetQuaXetNghiem;
    private javax.swing.JPanel pnlTabThongTinBenhAn;
    private javax.swing.JScrollPane scrChanDoan;
    private javax.swing.JScrollPane scrDanhSachBenhAn;
    private javax.swing.JScrollPane scrGhiChu;
    private javax.swing.JScrollPane scrKetLuan;
    private javax.swing.JScrollPane scrLoiDan;
    private javax.swing.JScrollPane scrPhuongPhapDieuTri;
    private javax.swing.JScrollPane scrTabDonThuoc;
    private javax.swing.JScrollPane scrTabXetNghiem;
    private javax.swing.JTabbedPane tabChiTietBenhAn;
    private javax.swing.JTable tblDanhSachBenhAn;
    private javax.swing.JTable tblTabDonThuoc;
    private javax.swing.JTable tblTabXetNghiem;
    private javax.swing.JTextArea txtChanDoan;
    private javax.swing.JTextArea txtGhiChu;
    private javax.swing.JTextArea txtKetLuan;
    private javax.swing.JTextArea txtLoiDan;
    private javax.swing.JTextField txtMaBenhAn;
    private javax.swing.JTextField txtNgayTaiKham;
    private javax.swing.JTextArea txtPhuongPhapDieuTri;
    private javax.swing.JTextField txtTimKiem;
    // End of variables declaration//GEN-END:variables
}
