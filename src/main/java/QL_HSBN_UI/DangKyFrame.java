package QL_HSBN_UI;

public class DangKyFrame extends javax.swing.JFrame {

    public DangKyFrame() {
        initComponents();
        UITheme.flattenButtons(this);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlThuongHieu = new javax.swing.JPanel();
        lblLogo = new javax.swing.JLabel();
        lblMinhHoa = new javax.swing.JLabel();
        lblTenHeThong = new javax.swing.JLabel();
        lblPhienBan = new javax.swing.JLabel();
        pnlDangKy = new javax.swing.JPanel();
        lblTieuDe = new javax.swing.JLabel();
        lblMoTa = new javax.swing.JLabel();
        lblHoTen = new javax.swing.JLabel();
        txtHoTen = new javax.swing.JTextField();
        lblTenDangNhap = new javax.swing.JLabel();
        txtTenDangNhap = new javax.swing.JTextField();
        lblMatKhau = new javax.swing.JLabel();
        txtMatKhau = new javax.swing.JPasswordField();
        lblXacNhanMatKhau = new javax.swing.JLabel();
        txtXacNhanMatKhau = new javax.swing.JPasswordField();
        chkHienMatKhau = new javax.swing.JCheckBox();
        btnDangKy = new javax.swing.JButton();
        pnlChuyenForm = new javax.swing.JPanel();
        lblCauHoi = new javax.swing.JLabel();
        btnDangNhap = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("MediCare - Đăng ký");
        setResizable(false);

        pnlThuongHieu.setBackground(new java.awt.Color(23, 107, 103));
        pnlThuongHieu.setPreferredSize(new java.awt.Dimension(348, 554));

        lblLogo.setFont(new java.awt.Font("Segoe UI", 1, 25)); // NOI18N
        lblLogo.setForeground(new java.awt.Color(255, 255, 255));
        lblLogo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblLogo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/logo_medicare.png"))); // NOI18N
        lblLogo.setText("MediCare");
        lblLogo.setIconTextGap(10);

        lblMinhHoa.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblMinhHoa.setForeground(new java.awt.Color(36, 52, 71));
        lblMinhHoa.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblMinhHoa.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/medicare_hospital.png"))); // NOI18N

        lblTenHeThong.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblTenHeThong.setForeground(new java.awt.Color(255, 255, 255));
        lblTenHeThong.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTenHeThong.setText("Quản lý hồ sơ bệnh nhân");

        lblPhienBan.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblPhienBan.setForeground(new java.awt.Color(191, 227, 218));
        lblPhienBan.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblPhienBan.setText("MediCare Desktop  •  v1.0.0");

        javax.swing.GroupLayout pnlThuongHieuLayout = new javax.swing.GroupLayout(pnlThuongHieu);
        pnlThuongHieu.setLayout(pnlThuongHieuLayout);
        pnlThuongHieuLayout.setHorizontalGroup(
            pnlThuongHieuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlThuongHieuLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(pnlThuongHieuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblLogo, 0, 316, Short.MAX_VALUE)
                    .addComponent(lblMinhHoa, 0, 316, Short.MAX_VALUE)
                    .addComponent(lblTenHeThong, 0, 316, Short.MAX_VALUE)
                    .addComponent(lblPhienBan, 0, 316, Short.MAX_VALUE))
                .addGap(16, 16, 16))
        );
        pnlThuongHieuLayout.setVerticalGroup(
            pnlThuongHieuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlThuongHieuLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(lblLogo, 40, 40, 40)
                .addGap(69, 69, 69)
                .addComponent(lblMinhHoa, 216, 216, 216)
                .addGap(7, 7, 7)
                .addComponent(lblTenHeThong, 34, 34, 34)
                .addGap(102, 102, 102)
                .addComponent(lblPhienBan, 22, 22, 22)
                .addGap(34, 34, 34))
        );

        getContentPane().add(pnlThuongHieu, java.awt.BorderLayout.WEST);

        pnlDangKy.setBackground(new java.awt.Color(255, 255, 255));
        pnlDangKy.setPreferredSize(new java.awt.Dimension(460, 554));

        lblTieuDe.setFont(new java.awt.Font("Segoe UI", 1, 27)); // NOI18N
        lblTieuDe.setForeground(new java.awt.Color(23, 107, 103));
        lblTieuDe.setText("Đăng ký");

        lblMoTa.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblMoTa.setForeground(new java.awt.Color(82, 101, 122));
        lblMoTa.setText("Nhập thông tin để tạo tài khoản MediCare.");

        lblHoTen.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblHoTen.setForeground(new java.awt.Color(36, 52, 71));
        lblHoTen.setText("Họ và tên");

        txtHoTen.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtHoTen.setForeground(new java.awt.Color(36, 52, 71));
        txtHoTen.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 10, 4, 10)));
        txtHoTen.setSelectionColor(new java.awt.Color(23, 107, 103));

        lblTenDangNhap.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblTenDangNhap.setForeground(new java.awt.Color(36, 52, 71));
        lblTenDangNhap.setText("Tên đăng nhập");

        txtTenDangNhap.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtTenDangNhap.setForeground(new java.awt.Color(36, 52, 71));
        txtTenDangNhap.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 10, 4, 10)));
        txtTenDangNhap.setSelectionColor(new java.awt.Color(23, 107, 103));

        lblMatKhau.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblMatKhau.setForeground(new java.awt.Color(36, 52, 71));
        lblMatKhau.setText("Mật khẩu");

        txtMatKhau.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtMatKhau.setForeground(new java.awt.Color(36, 52, 71));
        txtMatKhau.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 10, 4, 10)));
        txtMatKhau.setSelectionColor(new java.awt.Color(23, 107, 103));

        lblXacNhanMatKhau.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblXacNhanMatKhau.setForeground(new java.awt.Color(36, 52, 71));
        lblXacNhanMatKhau.setText("Xác nhận mật khẩu");

        txtXacNhanMatKhau.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtXacNhanMatKhau.setForeground(new java.awt.Color(36, 52, 71));
        txtXacNhanMatKhau.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 10, 4, 10)));
        txtXacNhanMatKhau.setSelectionColor(new java.awt.Color(23, 107, 103));

        chkHienMatKhau.setBackground(new java.awt.Color(255, 255, 255));
        chkHienMatKhau.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        chkHienMatKhau.setForeground(new java.awt.Color(36, 52, 71));
        chkHienMatKhau.setText("Hiện mật khẩu");
        chkHienMatKhau.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));
        chkHienMatKhau.setIconTextGap(7);

        btnDangKy.setBackground(new java.awt.Color(33, 140, 116));
        btnDangKy.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        btnDangKy.setForeground(new java.awt.Color(255, 255, 255));
        btnDangKy.setText("Đăng ký");
        btnDangKy.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));

        pnlChuyenForm.setBackground(new java.awt.Color(255, 255, 255));
        pnlChuyenForm.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 7, 4));

        lblCauHoi.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblCauHoi.setForeground(new java.awt.Color(82, 101, 122));
        lblCauHoi.setText("Đã có tài khoản?");
        pnlChuyenForm.add(lblCauHoi);

        btnDangNhap.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnDangNhap.setForeground(new java.awt.Color(23, 107, 103));
        btnDangNhap.setText("Đăng nhập");
        btnDangNhap.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));
        pnlChuyenForm.add(btnDangNhap);

        javax.swing.GroupLayout pnlDangKyLayout = new javax.swing.GroupLayout(pnlDangKy);
        pnlDangKy.setLayout(pnlDangKyLayout);
        pnlDangKyLayout.setHorizontalGroup(
            pnlDangKyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDangKyLayout.createSequentialGroup()
                .addGap(52, 52, 52)
                .addGroup(pnlDangKyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTieuDe, 0, 0, Short.MAX_VALUE)
                    .addComponent(lblMoTa, 0, 688, Short.MAX_VALUE)
                    .addComponent(lblHoTen, 0, 0, Short.MAX_VALUE)
                    .addComponent(txtHoTen, 0, 0, Short.MAX_VALUE)
                    .addComponent(lblTenDangNhap, 0, 0, Short.MAX_VALUE)
                    .addComponent(txtTenDangNhap, 0, 0, Short.MAX_VALUE)
                    .addComponent(lblMatKhau, 0, 0, Short.MAX_VALUE)
                    .addComponent(txtMatKhau, 0, 0, Short.MAX_VALUE)
                    .addComponent(lblXacNhanMatKhau, 0, 0, Short.MAX_VALUE)
                    .addComponent(txtXacNhanMatKhau, 0, 0, Short.MAX_VALUE)
                    .addComponent(chkHienMatKhau, 0, 0, Short.MAX_VALUE)
                    .addComponent(btnDangKy, 0, 0, Short.MAX_VALUE)
                    .addComponent(pnlChuyenForm, 0, 0, Short.MAX_VALUE))
                .addGap(52, 52, 52))
        );
        pnlDangKyLayout.setVerticalGroup(
            pnlDangKyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDangKyLayout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(lblTieuDe, 39, 39, 39)
                .addGap(3, 3, 3)
                .addComponent(lblMoTa, 23, 23, 23)
                .addGap(18, 18, 18)
                .addComponent(lblHoTen, 21, 21, 21)
                .addGap(5, 5, 5)
                .addComponent(txtHoTen, 36, 36, 36)
                .addGap(10, 10, 10)
                .addComponent(lblTenDangNhap, 21, 21, 21)
                .addGap(5, 5, 5)
                .addComponent(txtTenDangNhap, 36, 36, 36)
                .addGap(10, 10, 10)
                .addComponent(lblMatKhau, 21, 21, 21)
                .addGap(5, 5, 5)
                .addComponent(txtMatKhau, 36, 36, 36)
                .addGap(10, 10, 10)
                .addComponent(lblXacNhanMatKhau, 21, 21, 21)
                .addGap(5, 5, 5)
                .addComponent(txtXacNhanMatKhau, 36, 36, 36)
                .addGap(10, 10, 10)
                .addComponent(chkHienMatKhau, 24, 24, 24)
                .addGap(28, 28, 28)
                .addComponent(btnDangKy, 41, 41, 41)
                .addGap(13, 13, 13)
                .addComponent(pnlChuyenForm, 28, 28, 28)
                .addGap(21, 21, 21))
        );

        getContentPane().add(pnlDangKy, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    public static void main(String[] args) {
        UITheme.setupLookAndFeel();
        java.awt.EventQueue.invokeLater(() -> new DangKyFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDangKy;
    private javax.swing.JButton btnDangNhap;
    private javax.swing.JCheckBox chkHienMatKhau;
    private javax.swing.JLabel lblCauHoi;
    private javax.swing.JLabel lblHoTen;
    private javax.swing.JLabel lblLogo;
    private javax.swing.JLabel lblMatKhau;
    private javax.swing.JLabel lblMinhHoa;
    private javax.swing.JLabel lblMoTa;
    private javax.swing.JLabel lblPhienBan;
    private javax.swing.JLabel lblTenDangNhap;
    private javax.swing.JLabel lblTenHeThong;
    private javax.swing.JLabel lblTieuDe;
    private javax.swing.JLabel lblXacNhanMatKhau;
    private javax.swing.JPanel pnlChuyenForm;
    private javax.swing.JPanel pnlDangKy;
    private javax.swing.JPanel pnlThuongHieu;
    private javax.swing.JTextField txtHoTen;
    private javax.swing.JPasswordField txtMatKhau;
    private javax.swing.JTextField txtTenDangNhap;
    private javax.swing.JPasswordField txtXacNhanMatKhau;
    // End of variables declaration//GEN-END:variables
}
