package QL_HSBN_UI;

/**
 * Giao dien TrangChuPanel - He thong Quan ly Ho so Benh nhan MediCare.
 * Tuong thich 100% voi Apache NetBeans GUI Builder (Matisse).
 */
public class TrangChuPanel extends javax.swing.JPanel {

    public TrangChuPanel() {
        initComponents();
        UITheme.styleInputs(this);
        UITheme.styleTable(tblHangDoiHomNay);
        UITheme.applyStatusRenderer(tblHangDoiHomNay, 6);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlGioiThieu = new javax.swing.JPanel();
        lblChaoMung = new javax.swing.JLabel();
        lblMoTa = new javax.swing.JLabel();
        pnlHangDoiKham = new javax.swing.JPanel();
        scrHangDoiHomNay = new javax.swing.JScrollPane();
        tblHangDoiHomNay = new javax.swing.JTable();

        setBackground(new java.awt.Color(244, 246, 248));
        setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 12, 12, 12));

        pnlGioiThieu.setBackground(new java.awt.Color(255, 255, 255));
        pnlGioiThieu.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(12, 16, 12, 16)));

        lblChaoMung.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblChaoMung.setForeground(new java.awt.Color(23, 107, 103));
        lblChaoMung.setText("BÀN LÀM VIỆC TIẾP ĐÓN & QUẢN LÝ HỒ SƠ BỆNH NHÂN MEDICARE");

        lblMoTa.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblMoTa.setForeground(new java.awt.Color(82, 101, 122));
        lblMoTa.setText("Khoa Khám bệnh Đa khoa  |  Chọn phân hệ bên trái để thao tác nghiệp vụ.");

        javax.swing.GroupLayout pnlGioiThieuLayout = new javax.swing.GroupLayout(pnlGioiThieu);
        pnlGioiThieu.setLayout(pnlGioiThieuLayout);
        pnlGioiThieuLayout.setHorizontalGroup(
            pnlGioiThieuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblChaoMung)
            .addComponent(lblMoTa)
        );
        pnlGioiThieuLayout.setVerticalGroup(
            pnlGioiThieuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlGioiThieuLayout.createSequentialGroup()
                .addComponent(lblChaoMung)
                .addGap(4, 4, 4)
                .addComponent(lblMoTa))
        );

        pnlHangDoiKham.setBackground(new java.awt.Color(255, 255, 255));
        pnlHangDoiKham.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), "Danh sách tiếp nhận khám trong ngày", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 13), new java.awt.Color(23, 107, 103)), javax.swing.BorderFactory.createEmptyBorder(10, 12, 10, 12))); // NOI18N
        pnlHangDoiKham.setLayout(new java.awt.BorderLayout());

        scrHangDoiHomNay.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)));

        tblHangDoiHomNay.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        tblHangDoiHomNay.setForeground(new java.awt.Color(36, 52, 71));
        tblHangDoiHomNay.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"07:30", "PK261201", "BN001", "Nguyễn Văn Hải", "P.201 - Khoa Tim mạch", "BS.CKII Trần Quốc Tuấn", "Hoàn thành"},
                {"08:00", "PK261202", "BN002", "Trần Thị Mai Anh", "P.102 - Khoa Nội tổng hợp", "BS.CKII Lê Hoàng Nam", "Đang khám"},
                {"08:30", "PK261203", "BN003", "Lê Quang Vinh", "P.102 - Khoa Nội tổng hợp", "BS.CKII Lê Hoàng Nam", "Đang khám"},
                {"09:00", "PK261204", "BN004", "Phạm Hoàng Yến", "P.305 - Khoa Nhi", "TS.BS Phạm Thu Hương", "Chờ khám"},
                {"09:30", "PK261205", "BN005", "Vũ Đình Trọng", "P.201 - Khoa Tim mạch", "BS.CKII Trần Quốc Tuấn", "Chờ khám"},
                {"10:00", "PK261206", "BN006", "Đặng Thu Thảo", "P.104 - Khoa Tai Mũi Họng", "ThS.BS Ngô Thanh Tùng", "Đã xác nhận"}
            },
            new String [] {
                "Giờ hẹn", "Mã phiếu", "Mã BN", "Họ và tên bệnh nhân", "Phòng khám / Khoa", "Bác sĩ phụ trách", "Trạng thái tiếp nhận"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblHangDoiHomNay.setFillsViewportHeight(true);
        tblHangDoiHomNay.setGridColor(new java.awt.Color(213, 223, 229));
        tblHangDoiHomNay.setRowHeight(28);
        tblHangDoiHomNay.setSelectionBackground(new java.awt.Color(220, 239, 235));
        tblHangDoiHomNay.setSelectionForeground(new java.awt.Color(36, 52, 71));
        scrHangDoiHomNay.setViewportView(tblHangDoiHomNay);

        pnlHangDoiKham.add(scrHangDoiHomNay);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlGioiThieu, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(pnlHangDoiKham, 0, 1123, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlGioiThieu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(pnlHangDoiKham, 0, 588, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lblChaoMung;
    private javax.swing.JLabel lblMoTa;
    private javax.swing.JPanel pnlGioiThieu;
    private javax.swing.JPanel pnlHangDoiKham;
    private javax.swing.JScrollPane scrHangDoiHomNay;
    private javax.swing.JTable tblHangDoiHomNay;
    // End of variables declaration//GEN-END:variables
}
