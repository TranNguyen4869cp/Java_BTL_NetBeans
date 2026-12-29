package QL_HSBN_UI;

/**
 * Giao dien MainFrame - He thong Quan ly Ho so Benh nhan MediCare.
 * Tuong thich 100% voi Apache NetBeans GUI Builder (Matisse).
 */
public class MainFrame extends javax.swing.JFrame {

    public MainFrame() {
        initComponents();
        UITheme.flattenButtons(this);
        setSize(1366, 768);
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlThanhDieuHuong = new javax.swing.JPanel();
        pnlThuongHieu = new javax.swing.JPanel();
        lblLogo = new javax.swing.JLabel();
        lblPhuDeLogo = new javax.swing.JLabel();
        pnlBocMenu = new javax.swing.JPanel();
        pnlNeoMenuTren = new javax.swing.JPanel();
        pnlDanhMucDieuHuong = new javax.swing.JPanel();
        btnNavTrangChu = new javax.swing.JButton();
        btnNavBenhNhan = new javax.swing.JButton();
        btnNavBaoHiem = new javax.swing.JButton();
        btnNavBacSi = new javax.swing.JButton();
        btnNavKhoa = new javax.swing.JButton();
        btnNavLichHen = new javax.swing.JButton();
        btnNavPhieuKham = new javax.swing.JButton();
        btnNavBenhAn = new javax.swing.JButton();
        btnNavXetNghiem = new javax.swing.JButton();
        btnNavThuoc = new javax.swing.JButton();
        btnNavDonThuoc = new javax.swing.JButton();
        pnlChanDieuHuong = new javax.swing.JPanel();
        btnDangXuat = new javax.swing.JButton();
        pnlKhungBenPhai = new javax.swing.JPanel();
        pnlThanhTieuDe = new javax.swing.JPanel();
        lblTieuDeChucNang = new javax.swing.JLabel();
        lblNgayHienTai = new javax.swing.JLabel();
        sepHeader = new javax.swing.JSeparator();
        lblNguoiDung = new javax.swing.JLabel();
        pnlNoiDungChinh = new javax.swing.JPanel();
        pnlFormBenhNhan = new QL_HSBN_UI.BenhNhanPanel();
        pnlFormTrangChu = new QL_HSBN_UI.TrangChuPanel();
        pnlFormBaoHiem = new QL_HSBN_UI.BaoHiemPanel();
        pnlFormBacSi = new QL_HSBN_UI.BacSiPanel();
        pnlFormKhoa = new QL_HSBN_UI.KhoaPanel();
        pnlFormLichHen = new QL_HSBN_UI.LichHenPanel();
        pnlFormPhieuKham = new QL_HSBN_UI.PhieuKhamPanel();
        pnlFormBenhAn = new QL_HSBN_UI.BenhAnPanel();
        pnlFormXetNghiem = new QL_HSBN_UI.XetNghiemPanel();
        pnlFormThuoc = new QL_HSBN_UI.ThuocPanel();
        pnlFormDonThuoc = new QL_HSBN_UI.DonThuocPanel();
        pnlThanhTrangThai = new javax.swing.JPanel();
        lblTrangThaiCSDL = new javax.swing.JLabel();
        lblTongSoBanGhi = new javax.swing.JLabel();
        lblPhienBan = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("MediCare - Hệ Thống Quản Lý Hồ Sơ Bệnh Nhân");
        setMinimumSize(new java.awt.Dimension(1366, 768));

        pnlThanhDieuHuong.setBackground(new java.awt.Color(23, 107, 103));
        pnlThanhDieuHuong.setPreferredSize(new java.awt.Dimension(210, 768));
        pnlThanhDieuHuong.setLayout(new java.awt.BorderLayout());

        pnlThuongHieu.setBackground(new java.awt.Color(23, 107, 103));
        pnlThuongHieu.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(42, 133, 128)), javax.swing.BorderFactory.createEmptyBorder(14, 16, 12, 16)));

        lblLogo.setFont(new java.awt.Font("Segoe UI", 1, 21)); // NOI18N
        lblLogo.setForeground(new java.awt.Color(255, 255, 255));
        lblLogo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/logo_medicare.png"))); // NOI18N
        lblLogo.setText("MediCare");
        lblLogo.setIconTextGap(10);

        lblPhuDeLogo.setForeground(new java.awt.Color(220, 239, 235));
        lblPhuDeLogo.setText("Quản lý hồ sơ bệnh nhân");

        javax.swing.GroupLayout pnlThuongHieuLayout = new javax.swing.GroupLayout(pnlThuongHieu);
        pnlThuongHieu.setLayout(pnlThuongHieuLayout);
        pnlThuongHieuLayout.setHorizontalGroup(
            pnlThuongHieuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblLogo)
            .addComponent(lblPhuDeLogo)
        );
        pnlThuongHieuLayout.setVerticalGroup(
            pnlThuongHieuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlThuongHieuLayout.createSequentialGroup()
                .addComponent(lblLogo)
                .addGap(2, 2, 2)
                .addComponent(lblPhuDeLogo))
        );

        pnlThanhDieuHuong.add(pnlThuongHieu, java.awt.BorderLayout.NORTH);

        pnlBocMenu.setBackground(new java.awt.Color(23, 107, 103));
        pnlBocMenu.setLayout(new java.awt.BorderLayout());

        pnlNeoMenuTren.setBackground(new java.awt.Color(23, 107, 103));
        pnlNeoMenuTren.setLayout(new java.awt.BorderLayout());

        pnlDanhMucDieuHuong.setBackground(new java.awt.Color(23, 107, 103));
        pnlDanhMucDieuHuong.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 8, 10, 8));
        pnlDanhMucDieuHuong.setLayout(new java.awt.GridLayout(11, 1, 0, 4));

        btnNavTrangChu.setBackground(new java.awt.Color(23, 107, 103));
        btnNavTrangChu.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        btnNavTrangChu.setForeground(new java.awt.Color(255, 255, 255));
        btnNavTrangChu.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/nav_home.png"))); // NOI18N
        btnNavTrangChu.setText("Trang chủ");
        btnNavTrangChu.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 16, 8, 12));
        btnNavTrangChu.setFocusPainted(false);
        btnNavTrangChu.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnNavTrangChu.setIconTextGap(10);
        btnNavTrangChu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNavTrangChuActionPerformed(evt);
            }
        });
        pnlDanhMucDieuHuong.add(btnNavTrangChu);

        btnNavBenhNhan.setBackground(new java.awt.Color(220, 239, 235));
        btnNavBenhNhan.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnNavBenhNhan.setForeground(new java.awt.Color(23, 107, 103));
        btnNavBenhNhan.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnNavBenhNhan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/nav_patient_active.png"))); // NOI18N
        btnNavBenhNhan.setIconTextGap(10);
        btnNavBenhNhan.setText("Quản lý bệnh nhân");
        btnNavBenhNhan.setFocusPainted(false);
        btnNavBenhNhan.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 16, 8, 12));
        btnNavBenhNhan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNavBenhNhanActionPerformed(evt);
            }
        });
        pnlDanhMucDieuHuong.add(btnNavBenhNhan);

        btnNavBaoHiem.setBackground(new java.awt.Color(23, 107, 103));
        btnNavBaoHiem.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        btnNavBaoHiem.setForeground(new java.awt.Color(255, 255, 255));
        btnNavBaoHiem.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/nav_insurance.png"))); // NOI18N
        btnNavBaoHiem.setText("Bảo hiểm y tế");
        btnNavBaoHiem.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 16, 8, 12));
        btnNavBaoHiem.setFocusPainted(false);
        btnNavBaoHiem.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnNavBaoHiem.setIconTextGap(10);
        btnNavBaoHiem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNavBaoHiemActionPerformed(evt);
            }
        });
        pnlDanhMucDieuHuong.add(btnNavBaoHiem);

        btnNavBacSi.setBackground(new java.awt.Color(23, 107, 103));
        btnNavBacSi.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        btnNavBacSi.setForeground(new java.awt.Color(255, 255, 255));
        btnNavBacSi.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnNavBacSi.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/nav_doctor.png"))); // NOI18N
        btnNavBacSi.setIconTextGap(10);
        btnNavBacSi.setText("Quản lý bác sĩ");
        btnNavBacSi.setFocusPainted(false);
        btnNavBacSi.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 16, 8, 12));
        btnNavBacSi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNavBacSiActionPerformed(evt);
            }
        });
        pnlDanhMucDieuHuong.add(btnNavBacSi);

        btnNavKhoa.setBackground(new java.awt.Color(23, 107, 103));
        btnNavKhoa.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        btnNavKhoa.setForeground(new java.awt.Color(255, 255, 255));
        btnNavKhoa.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnNavKhoa.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/nav_dept.png"))); // NOI18N
        btnNavKhoa.setIconTextGap(10);
        btnNavKhoa.setText("Quản lý khoa");
        btnNavKhoa.setFocusPainted(false);
        btnNavKhoa.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 16, 8, 12));
        btnNavKhoa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNavKhoaActionPerformed(evt);
            }
        });
        pnlDanhMucDieuHuong.add(btnNavKhoa);

        btnNavLichHen.setBackground(new java.awt.Color(23, 107, 103));
        btnNavLichHen.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        btnNavLichHen.setForeground(new java.awt.Color(255, 255, 255));
        btnNavLichHen.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnNavLichHen.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/nav_calendar.png"))); // NOI18N
        btnNavLichHen.setIconTextGap(10);
        btnNavLichHen.setText("Lịch hẹn");
        btnNavLichHen.setFocusPainted(false);
        btnNavLichHen.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 16, 8, 12));
        btnNavLichHen.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNavLichHenActionPerformed(evt);
            }
        });
        pnlDanhMucDieuHuong.add(btnNavLichHen);

        btnNavPhieuKham.setBackground(new java.awt.Color(23, 107, 103));
        btnNavPhieuKham.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        btnNavPhieuKham.setForeground(new java.awt.Color(255, 255, 255));
        btnNavPhieuKham.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnNavPhieuKham.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/nav_exam.png"))); // NOI18N
        btnNavPhieuKham.setIconTextGap(10);
        btnNavPhieuKham.setText("Phiếu khám bệnh");
        btnNavPhieuKham.setFocusPainted(false);
        btnNavPhieuKham.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 16, 8, 12));
        btnNavPhieuKham.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNavPhieuKhamActionPerformed(evt);
            }
        });
        pnlDanhMucDieuHuong.add(btnNavPhieuKham);

        btnNavBenhAn.setBackground(new java.awt.Color(23, 107, 103));
        btnNavBenhAn.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        btnNavBenhAn.setForeground(new java.awt.Color(255, 255, 255));
        btnNavBenhAn.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnNavBenhAn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/nav_record.png"))); // NOI18N
        btnNavBenhAn.setIconTextGap(10);
        btnNavBenhAn.setText("Hồ sơ bệnh án");
        btnNavBenhAn.setFocusPainted(false);
        btnNavBenhAn.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 16, 8, 12));
        btnNavBenhAn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNavBenhAnActionPerformed(evt);
            }
        });
        pnlDanhMucDieuHuong.add(btnNavBenhAn);

        btnNavXetNghiem.setBackground(new java.awt.Color(23, 107, 103));
        btnNavXetNghiem.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        btnNavXetNghiem.setForeground(new java.awt.Color(255, 255, 255));
        btnNavXetNghiem.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/nav_lab.png"))); // NOI18N
        btnNavXetNghiem.setText("Kết quả xét nghiệm");
        btnNavXetNghiem.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 16, 8, 12));
        btnNavXetNghiem.setFocusPainted(false);
        btnNavXetNghiem.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnNavXetNghiem.setIconTextGap(10);
        btnNavXetNghiem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNavXetNghiemActionPerformed(evt);
            }
        });
        pnlDanhMucDieuHuong.add(btnNavXetNghiem);

        btnNavThuoc.setBackground(new java.awt.Color(23, 107, 103));
        btnNavThuoc.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        btnNavThuoc.setForeground(new java.awt.Color(255, 255, 255));
        btnNavThuoc.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnNavThuoc.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/nav_medicine.png"))); // NOI18N
        btnNavThuoc.setIconTextGap(10);
        btnNavThuoc.setText("Quản lý thuốc");
        btnNavThuoc.setFocusPainted(false);
        btnNavThuoc.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 16, 8, 12));
        btnNavThuoc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNavThuocActionPerformed(evt);
            }
        });
        pnlDanhMucDieuHuong.add(btnNavThuoc);

        btnNavDonThuoc.setBackground(new java.awt.Color(23, 107, 103));
        btnNavDonThuoc.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        btnNavDonThuoc.setForeground(new java.awt.Color(255, 255, 255));
        btnNavDonThuoc.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnNavDonThuoc.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/nav_prescription.png"))); // NOI18N
        btnNavDonThuoc.setIconTextGap(10);
        btnNavDonThuoc.setText("Đơn thuốc");
        btnNavDonThuoc.setFocusPainted(false);
        btnNavDonThuoc.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 16, 8, 12));
        btnNavDonThuoc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNavDonThuocActionPerformed(evt);
            }
        });
        pnlDanhMucDieuHuong.add(btnNavDonThuoc);

        pnlNeoMenuTren.add(pnlDanhMucDieuHuong);

        pnlBocMenu.add(pnlNeoMenuTren, java.awt.BorderLayout.NORTH);

        pnlThanhDieuHuong.add(pnlBocMenu, java.awt.BorderLayout.CENTER);

        pnlChanDieuHuong.setBackground(new java.awt.Color(23, 107, 103));
        pnlChanDieuHuong.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createMatteBorder(1, 0, 0, 0, new java.awt.Color(42, 133, 128)), javax.swing.BorderFactory.createEmptyBorder(8, 8, 12, 8)));
        pnlChanDieuHuong.setLayout(new java.awt.BorderLayout());

        btnDangXuat.setBackground(new java.awt.Color(18, 86, 83));
        btnDangXuat.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnDangXuat.setForeground(new java.awt.Color(255, 255, 255));
        btnDangXuat.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnDangXuat.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/nav_logout.png"))); // NOI18N
        btnDangXuat.setIconTextGap(10);
        btnDangXuat.setText("Đăng xuất");
        btnDangXuat.setFocusPainted(false);
        btnDangXuat.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 16, 10, 12));
        pnlChanDieuHuong.add(btnDangXuat);

        pnlThanhDieuHuong.add(pnlChanDieuHuong, java.awt.BorderLayout.SOUTH);

        getContentPane().add(pnlThanhDieuHuong, java.awt.BorderLayout.WEST);

        pnlKhungBenPhai.setBackground(new java.awt.Color(244, 246, 248));
        pnlKhungBenPhai.setLayout(new java.awt.BorderLayout());

        pnlThanhTieuDe.setBackground(new java.awt.Color(255, 255, 255));
        pnlThanhTieuDe.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(10, 18, 10, 18)));
        pnlThanhTieuDe.setPreferredSize(new java.awt.Dimension(1156, 54));

        lblTieuDeChucNang.setFont(new java.awt.Font("Segoe UI", 1, 21)); // NOI18N
        lblTieuDeChucNang.setForeground(new java.awt.Color(36, 52, 71));
        lblTieuDeChucNang.setText("QUẢN LÝ HỒ SƠ BỆNH NHÂN");

        lblNgayHienTai.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblNgayHienTai.setForeground(new java.awt.Color(36, 52, 71));
        lblNgayHienTai.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/calendar_header.png"))); // NOI18N
        lblNgayHienTai.setText("Ngày: 18/12/2026");
        lblNgayHienTai.setIconTextGap(6);

        sepHeader.setForeground(new java.awt.Color(213, 223, 229));
        sepHeader.setOrientation(javax.swing.SwingConstants.VERTICAL);

        lblNguoiDung.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblNguoiDung.setForeground(new java.awt.Color(23, 107, 103));
        lblNguoiDung.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/user_header.png"))); // NOI18N
        lblNguoiDung.setText("BS. Nguyễn Minh Quân  |  Bác sĩ điều trị");
        lblNguoiDung.setIconTextGap(6);

        javax.swing.GroupLayout pnlThanhTieuDeLayout = new javax.swing.GroupLayout(pnlThanhTieuDe);
        pnlThanhTieuDe.setLayout(pnlThanhTieuDeLayout);
        pnlThanhTieuDeLayout.setHorizontalGroup(
            pnlThanhTieuDeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlThanhTieuDeLayout.createSequentialGroup()
                .addComponent(lblTieuDeChucNang)
                .addGap(0, 180, Short.MAX_VALUE)
                .addComponent(lblNgayHienTai)
                .addGap(14, 14, 14)
                .addComponent(sepHeader, javax.swing.GroupLayout.PREFERRED_SIZE, 2, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(lblNguoiDung))
        );
        pnlThanhTieuDeLayout.setVerticalGroup(
            pnlThanhTieuDeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
            .addComponent(lblTieuDeChucNang)
            .addComponent(lblNgayHienTai)
            .addComponent(sepHeader, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(lblNguoiDung)
        );

        pnlKhungBenPhai.add(pnlThanhTieuDe, java.awt.BorderLayout.NORTH);

        pnlNoiDungChinh.setBackground(new java.awt.Color(244, 246, 248));
        pnlNoiDungChinh.setLayout(new java.awt.CardLayout());
        pnlNoiDungChinh.add(pnlFormBenhNhan, "CARD_BENH_NHAN");
        pnlNoiDungChinh.add(pnlFormTrangChu, "CARD_TRANG_CHU");
        pnlNoiDungChinh.add(pnlFormBaoHiem, "CARD_BAO_HIEM");
        pnlNoiDungChinh.add(pnlFormBacSi, "CARD_BAC_SI");
        pnlNoiDungChinh.add(pnlFormKhoa, "CARD_KHOA");
        pnlNoiDungChinh.add(pnlFormLichHen, "CARD_LICH_HEN");
        pnlNoiDungChinh.add(pnlFormPhieuKham, "CARD_PHIEU_KHAM");
        pnlNoiDungChinh.add(pnlFormBenhAn, "CARD_BENH_AN");
        pnlNoiDungChinh.add(pnlFormXetNghiem, "CARD_XET_NGHIEM");
        pnlNoiDungChinh.add(pnlFormThuoc, "CARD_THUOC");
        pnlNoiDungChinh.add(pnlFormDonThuoc, "CARD_DON_THUOC");

        pnlKhungBenPhai.add(pnlNoiDungChinh, java.awt.BorderLayout.CENTER);

        pnlThanhTrangThai.setBackground(new java.awt.Color(255, 255, 255));
        pnlThanhTrangThai.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createMatteBorder(1, 0, 0, 0, new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(5, 18, 5, 18)));
        pnlThanhTrangThai.setPreferredSize(new java.awt.Dimension(1156, 28));

        lblTrangThaiCSDL.setForeground(new java.awt.Color(36, 52, 71));
        lblTrangThaiCSDL.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/db_ok.png"))); // NOI18N
        lblTrangThaiCSDL.setText("Kết nối CSDL: Chế độ giao diện mẫu (Sẵn sàng)");
        lblTrangThaiCSDL.setIconTextGap(6);

        lblTongSoBanGhi.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblTongSoBanGhi.setForeground(new java.awt.Color(23, 107, 103));
        lblTongSoBanGhi.setText("Tổng số bản ghi: 7 bệnh nhân");

        lblPhienBan.setForeground(new java.awt.Color(82, 101, 122));
        lblPhienBan.setText("Phiên bản: MediCare Desktop v1.0.0");

        javax.swing.GroupLayout pnlThanhTrangThaiLayout = new javax.swing.GroupLayout(pnlThanhTrangThai);
        pnlThanhTrangThai.setLayout(pnlThanhTrangThaiLayout);
        pnlThanhTrangThaiLayout.setHorizontalGroup(
            pnlThanhTrangThaiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlThanhTrangThaiLayout.createSequentialGroup()
                .addComponent(lblTrangThaiCSDL)
                .addGap(0, 135, Short.MAX_VALUE)
                .addComponent(lblTongSoBanGhi)
                .addGap(0, 135, Short.MAX_VALUE)
                .addComponent(lblPhienBan))
        );
        pnlThanhTrangThaiLayout.setVerticalGroup(
            pnlThanhTrangThaiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
            .addComponent(lblTrangThaiCSDL)
            .addComponent(lblTongSoBanGhi)
            .addComponent(lblPhienBan)
        );

        pnlKhungBenPhai.add(pnlThanhTrangThai, java.awt.BorderLayout.SOUTH);

        getContentPane().add(pnlKhungBenPhai, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnNavTrangChuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNavTrangChuActionPerformed
        switchScreen("CARD_TRANG_CHU", "TRANG CHỦ TIẾP ĐÓN", "Tổng số bản ghi: 6 lượt tiếp nhận hôm nay", btnNavTrangChu, "nav_home");
    }//GEN-LAST:event_btnNavTrangChuActionPerformed

    private void btnNavBenhNhanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNavBenhNhanActionPerformed
        switchScreen("CARD_BENH_NHAN", "QUẢN LÝ HỒ SƠ BỆNH NHÂN", "Tổng số bản ghi: 7 bệnh nhân", btnNavBenhNhan, "nav_patient");
    }//GEN-LAST:event_btnNavBenhNhanActionPerformed

    private void btnNavBaoHiemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNavBaoHiemActionPerformed
        switchScreen("CARD_BAO_HIEM", "QUẢN LÝ THẺ BẢO HIỂM Y TẾ", "Tổng số bản ghi: 7 thẻ BHYT", btnNavBaoHiem, "nav_insurance");
    }//GEN-LAST:event_btnNavBaoHiemActionPerformed

    private void btnNavBacSiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNavBacSiActionPerformed
        switchScreen("CARD_BAC_SI", "QUẢN LÝ ĐỘI NGŨ BÁC SĨ", "Tổng số bản ghi: 7 bác sĩ", btnNavBacSi, "nav_doctor");
    }//GEN-LAST:event_btnNavBacSiActionPerformed

    private void btnNavKhoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNavKhoaActionPerformed
        switchScreen("CARD_KHOA", "QUẢN LÝ CHUYÊN KHOA", "Tổng số bản ghi: 6 chuyên khoa", btnNavKhoa, "nav_dept");
    }//GEN-LAST:event_btnNavKhoaActionPerformed

    private void btnNavLichHenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNavLichHenActionPerformed
        switchScreen("CARD_LICH_HEN", "QUẢN LÝ SỔ LỊCH HẸN KHÁM", "Tổng số bản ghi: 8 lịch hẹn trong ngày", btnNavLichHen, "nav_calendar");
    }//GEN-LAST:event_btnNavLichHenActionPerformed

    private void btnNavPhieuKhamActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNavPhieuKhamActionPerformed
        switchScreen("CARD_PHIEU_KHAM", "QUẢN LÝ PHIẾU KHÁM BỆNH", "Tổng số bản ghi: 6 phiếu khám", btnNavPhieuKham, "nav_exam");
    }//GEN-LAST:event_btnNavPhieuKhamActionPerformed

    private void btnNavBenhAnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNavBenhAnActionPerformed
        switchScreen("CARD_BENH_AN", "QUẢN LÝ HỒ SƠ BỆNH ÁN ĐIỆN TỬ", "Tổng số bản ghi: 7 hồ sơ bệnh án", btnNavBenhAn, "nav_record");
    }//GEN-LAST:event_btnNavBenhAnActionPerformed

    private void btnNavXetNghiemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNavXetNghiemActionPerformed
        switchScreen("CARD_XET_NGHIEM", "QUẢN LÝ KẾT QUẢ XÉT NGHIỆM", "Tổng số bản ghi: 8 kết quả xét nghiệm", btnNavXetNghiem, "nav_lab");
    }//GEN-LAST:event_btnNavXetNghiemActionPerformed

    private void btnNavThuocActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNavThuocActionPerformed
        switchScreen("CARD_THUOC", "QUẢN LÝ KHO DƯỢC PHẨM & THUỐC", "Tổng số bản ghi: 8 danh mục thuốc", btnNavThuoc, "nav_medicine");
    }//GEN-LAST:event_btnNavThuocActionPerformed

    private void btnNavDonThuocActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNavDonThuocActionPerformed
        switchScreen("CARD_DON_THUOC", "QUẢN LÝ KÊ ĐƠN THUỐC", "Tổng số bản ghi: 4 thuốc trong đơn hiện tại", btnNavDonThuoc, "nav_prescription");
    }//GEN-LAST:event_btnNavDonThuocActionPerformed

    public void switchScreen(String cardName, String title, String recordInfo, javax.swing.JButton activeBtn, String activeIconBase) {
        java.awt.CardLayout cl = (java.awt.CardLayout) pnlNoiDungChinh.getLayout();
        cl.show(pnlNoiDungChinh, cardName);
        lblTieuDeChucNang.setText(title);
        lblTongSoBanGhi.setText(recordInfo);

        javax.swing.JButton[] navButtons = {
            btnNavTrangChu, btnNavBenhNhan, btnNavBaoHiem, btnNavBacSi,
            btnNavKhoa, btnNavLichHen, btnNavPhieuKham, btnNavBenhAn,
            btnNavXetNghiem, btnNavThuoc, btnNavDonThuoc
        };
        String[] iconBases = {
            "nav_home", "nav_patient", "nav_insurance", "nav_doctor",
            "nav_dept", "nav_calendar", "nav_exam", "nav_record",
            "nav_lab", "nav_medicine", "nav_prescription"
        };

        for (int i = 0; i < navButtons.length; i++) {
            javax.swing.JButton b = navButtons[i];
            boolean isSel = (b == activeBtn);
            b.setBackground(isSel ? UITheme.SECONDARY_MINT : UITheme.PRIMARY_TEAL);
            b.setForeground(isSel ? UITheme.PRIMARY_TEAL : UITheme.BG_WHITE);
            b.setFont(new java.awt.Font("Segoe UI", isSel ? java.awt.Font.BOLD : java.awt.Font.PLAIN, 13));
            String iconPath = "/icons/" + iconBases[i] + (isSel ? "_active.png" : ".png");
            b.setIcon(new javax.swing.ImageIcon(getClass().getResource(iconPath)));
        }
    }

    public void showFormByIndex(int formNumber) {
        switch (formNumber) {
            case 0 -> btnNavTrangChu.doClick();
            case 1 -> btnNavBenhNhan.doClick();
            case 2 -> btnNavBaoHiem.doClick();
            case 3 -> btnNavBacSi.doClick();
            case 4 -> btnNavKhoa.doClick();
            case 5 -> btnNavLichHen.doClick();
            case 6 -> btnNavPhieuKham.doClick();
            case 7 -> btnNavBenhAn.doClick();
            case 8 -> btnNavXetNghiem.doClick();
            case 9 -> btnNavThuoc.doClick();
            case 10 -> btnNavDonThuoc.doClick();
        }
    }

    public static void main(String args[]) {
        UITheme.setupLookAndFeel();
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new MainFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDangXuat;
    private javax.swing.JButton btnNavBacSi;
    private javax.swing.JButton btnNavBaoHiem;
    private javax.swing.JButton btnNavBenhAn;
    private javax.swing.JButton btnNavBenhNhan;
    private javax.swing.JButton btnNavDonThuoc;
    private javax.swing.JButton btnNavKhoa;
    private javax.swing.JButton btnNavLichHen;
    private javax.swing.JButton btnNavPhieuKham;
    private javax.swing.JButton btnNavThuoc;
    private javax.swing.JButton btnNavTrangChu;
    private javax.swing.JButton btnNavXetNghiem;
    private javax.swing.JLabel lblLogo;
    private javax.swing.JLabel lblNgayHienTai;
    private javax.swing.JLabel lblNguoiDung;
    private javax.swing.JLabel lblPhienBan;
    private javax.swing.JLabel lblPhuDeLogo;
    private javax.swing.JLabel lblTieuDeChucNang;
    private javax.swing.JLabel lblTongSoBanGhi;
    private javax.swing.JLabel lblTrangThaiCSDL;
    private javax.swing.JPanel pnlBocMenu;
    private javax.swing.JPanel pnlChanDieuHuong;
    private javax.swing.JPanel pnlDanhMucDieuHuong;
    private QL_HSBN_UI.BacSiPanel pnlFormBacSi;
    private QL_HSBN_UI.BaoHiemPanel pnlFormBaoHiem;
    private QL_HSBN_UI.BenhAnPanel pnlFormBenhAn;
    private QL_HSBN_UI.BenhNhanPanel pnlFormBenhNhan;
    private QL_HSBN_UI.DonThuocPanel pnlFormDonThuoc;
    private QL_HSBN_UI.KhoaPanel pnlFormKhoa;
    private QL_HSBN_UI.LichHenPanel pnlFormLichHen;
    private QL_HSBN_UI.PhieuKhamPanel pnlFormPhieuKham;
    private QL_HSBN_UI.ThuocPanel pnlFormThuoc;
    private QL_HSBN_UI.TrangChuPanel pnlFormTrangChu;
    private QL_HSBN_UI.XetNghiemPanel pnlFormXetNghiem;
    private javax.swing.JPanel pnlKhungBenPhai;
    private javax.swing.JPanel pnlNeoMenuTren;
    private javax.swing.JPanel pnlNoiDungChinh;
    private javax.swing.JPanel pnlThanhDieuHuong;
    private javax.swing.JPanel pnlThanhTieuDe;
    private javax.swing.JPanel pnlThanhTrangThai;
    private javax.swing.JPanel pnlThuongHieu;
    private javax.swing.JSeparator sepHeader;
    // End of variables declaration//GEN-END:variables
}
