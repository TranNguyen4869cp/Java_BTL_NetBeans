package QL_HSBN_UI;

import QL_HSBN_Dao.PhieuKhamDao;
import QL_HSBN_Model.PhieuKham;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 * Giao dien PhieuKhamPanel - He thong Quan ly Ho so Benh nhan MediCare.
 * Tuong thich 100% voi Apache NetBeans GUI Builder (Matisse).
 */
public class PhieuKhamPanel extends javax.swing.JPanel {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/uuuu")
            .withResolverStyle(ResolverStyle.STRICT);
    private final PhieuKhamDao phieuKhamDao = new PhieuKhamDao();
    private final Map<String, String[]> benhNhanBannerMap = new HashMap<>();

    public PhieuKhamPanel() {
        initComponents();
        UITheme.styleInputs(this);
        UITheme.styleTable(tblPhieuKham);
        UITheme.applyStatusRenderer(tblPhieuKham, 9);
        UITheme.setColumnWidths(tblPhieuKham, 78, 76, 135, 135, 88, 110, 95, 72, 195, 95);
        initLogic();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlThongTinBenhNhanNgang = new javax.swing.JPanel();
        lblBannerMaBN = new javax.swing.JLabel();
        txtBannerMaBN = new javax.swing.JTextField();
        lblBannerHoTen = new javax.swing.JLabel();
        txtBannerHoTen = new javax.swing.JTextField();
        lblBannerNgaySinh = new javax.swing.JLabel();
        txtBannerNgaySinh = new javax.swing.JTextField();
        lblBannerLuuY = new javax.swing.JLabel();
        txtBannerLuuY = new javax.swing.JTextField();
        pnlNhomThongTinPhieu = new javax.swing.JPanel();
        lblMaPhieuKham = new javax.swing.JLabel();
        txtMaPhieuKham = new javax.swing.JTextField();
        lblBenhNhan = new javax.swing.JLabel();
        cboBenhNhan = new javax.swing.JComboBox<>();
        lblBacSi = new javax.swing.JLabel();
        cboBacSi = new javax.swing.JComboBox<>();
        lblLichHen = new javax.swing.JLabel();
        cboLichHen = new javax.swing.JComboBox<>();
        lblNgayKham = new javax.swing.JLabel();
        txtNgayKham = new javax.swing.JTextField();
        lblTrangThai = new javax.swing.JLabel();
        cboTrangThai = new javax.swing.JComboBox<>();
        pnlNhomChiSoSinhHieu = new javax.swing.JPanel();
        lblChieuCao = new javax.swing.JLabel();
        txtChieuCao = new javax.swing.JTextField();
        lblCanNang = new javax.swing.JLabel();
        txtCanNang = new javax.swing.JTextField();
        lblHuyetAp = new javax.swing.JLabel();
        txtHuyetAp = new javax.swing.JTextField();
        lblNhietDo = new javax.swing.JLabel();
        txtNhietDo = new javax.swing.JTextField();
        lblTrieuChung = new javax.swing.JLabel();
        scrTrieuChung = new javax.swing.JScrollPane();
        txtTrieuChung = new javax.swing.JTextArea();
        pnlTacVuPhieuKham = new javax.swing.JPanel();
        lblTimKiem = new javax.swing.JLabel();
        txtTimKiem = new javax.swing.JTextField();
        cboLocTrangThai = new javax.swing.JComboBox<>();
        btnTimKiem = new javax.swing.JButton();
        btnThem = new javax.swing.JButton();
        btnCapNhat = new javax.swing.JButton();
        btnXoa = new javax.swing.JButton();
        btnLamMoi = new javax.swing.JButton();
        pnlDanhSachPhieuKham = new javax.swing.JPanel();
        scrPhieuKham = new javax.swing.JScrollPane();
        tblPhieuKham = new javax.swing.JTable();

        setBackground(new java.awt.Color(244, 246, 248));
        setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 12, 10, 12));

        pnlThongTinBenhNhanNgang.setBackground(new java.awt.Color(237, 243, 242));
        pnlThongTinBenhNhanNgang.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(8, 12, 8, 12)));

        lblBannerMaBN.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblBannerMaBN.setForeground(new java.awt.Color(36, 52, 71));
        lblBannerMaBN.setText("Mã BN:");

        txtBannerMaBN.setEditable(false);
        txtBannerMaBN.setBackground(new java.awt.Color(244, 246, 248));
        txtBannerMaBN.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtBannerMaBN.setForeground(new java.awt.Color(36, 52, 71));
        txtBannerMaBN.setText("BN001");
        txtBannerMaBN.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtBannerMaBN.setPreferredSize(new java.awt.Dimension(85, 30));

        lblBannerHoTen.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblBannerHoTen.setForeground(new java.awt.Color(36, 52, 71));
        lblBannerHoTen.setText("Họ tên BN:");

        txtBannerHoTen.setEditable(false);
        txtBannerHoTen.setBackground(new java.awt.Color(244, 246, 248));
        txtBannerHoTen.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtBannerHoTen.setForeground(new java.awt.Color(36, 52, 71));
        txtBannerHoTen.setText("Nguyễn Văn Hải");
        txtBannerHoTen.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtBannerHoTen.setPreferredSize(new java.awt.Dimension(175, 30));

        lblBannerNgaySinh.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblBannerNgaySinh.setForeground(new java.awt.Color(36, 52, 71));
        lblBannerNgaySinh.setText("NS / Giới tính:");

        txtBannerNgaySinh.setEditable(false);
        txtBannerNgaySinh.setBackground(new java.awt.Color(244, 246, 248));
        txtBannerNgaySinh.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtBannerNgaySinh.setForeground(new java.awt.Color(36, 52, 71));
        txtBannerNgaySinh.setText("14/05/1986 - Nam");
        txtBannerNgaySinh.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtBannerNgaySinh.setPreferredSize(new java.awt.Dimension(140, 30));

        lblBannerLuuY.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblBannerLuuY.setForeground(new java.awt.Color(23, 107, 103));
        lblBannerLuuY.setText("Thẻ BHYT / Dị ứng:");

        txtBannerLuuY.setEditable(false);
        txtBannerLuuY.setBackground(new java.awt.Color(244, 246, 248));
        txtBannerLuuY.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtBannerLuuY.setForeground(new java.awt.Color(36, 52, 71));
        txtBannerLuuY.setText("BHYT 80% (Còn hạn)  |  Cảnh báo: Dị ứng Penicillin");
        txtBannerLuuY.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtBannerLuuY.setPreferredSize(new java.awt.Dimension(320, 30));

        javax.swing.GroupLayout pnlThongTinBenhNhanNgangLayout = new javax.swing.GroupLayout(pnlThongTinBenhNhanNgang);
        pnlThongTinBenhNhanNgang.setLayout(pnlThongTinBenhNhanNgangLayout);
        pnlThongTinBenhNhanNgangLayout.setHorizontalGroup(
            pnlThongTinBenhNhanNgangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlThongTinBenhNhanNgangLayout.createSequentialGroup()
                .addComponent(lblBannerMaBN)
                .addGap(6, 6, 6)
                .addComponent(txtBannerMaBN, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(lblBannerHoTen)
                .addGap(6, 6, 6)
                .addComponent(txtBannerHoTen, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(lblBannerNgaySinh)
                .addGap(6, 6, 6)
                .addComponent(txtBannerNgaySinh, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(lblBannerLuuY)
                .addGap(6, 6, 6)
                .addComponent(txtBannerLuuY, 0, 321, Short.MAX_VALUE))
        );
        pnlThongTinBenhNhanNgangLayout.setVerticalGroup(
            pnlThongTinBenhNhanNgangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
            .addComponent(lblBannerMaBN)
            .addComponent(txtBannerMaBN, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(lblBannerHoTen)
            .addComponent(txtBannerHoTen, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(lblBannerNgaySinh)
            .addComponent(txtBannerNgaySinh, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(lblBannerLuuY)
            .addComponent(txtBannerLuuY, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pnlNhomThongTinPhieu.setBackground(new java.awt.Color(255, 255, 255));
        pnlNhomThongTinPhieu.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), "Nhóm 1: Thông tin tiếp nhận phiếu khám", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 13), new java.awt.Color(23, 107, 103)), javax.swing.BorderFactory.createEmptyBorder(8, 12, 10, 12))); // NOI18N

        lblMaPhieuKham.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblMaPhieuKham.setForeground(new java.awt.Color(36, 52, 71));
        lblMaPhieuKham.setText("<html><nobr>Mã phiếu khám <font color='#D9534F'>*</font></nobr></html>");

        txtMaPhieuKham.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtMaPhieuKham.setForeground(new java.awt.Color(36, 52, 71));
        txtMaPhieuKham.setText("PK261201");
        txtMaPhieuKham.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtMaPhieuKham.setPreferredSize(new java.awt.Dimension(160, 30));

        lblBenhNhan.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblBenhNhan.setForeground(new java.awt.Color(36, 52, 71));
        lblBenhNhan.setText("<html><nobr>Bệnh nhân <font color='#D9534F'>*</font></nobr></html>");

        cboBenhNhan.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cboBenhNhan.setForeground(new java.awt.Color(36, 52, 71));
        cboBenhNhan.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "BN001 - Nguyễn Văn Hải", "BN002 - Trần Thị Mai Anh", "BN003 - Lê Quang Vinh", "BN004 - Phạm Hoàng Yến", "BN005 - Vũ Đình Trọng" }));
        cboBenhNhan.setPreferredSize(new java.awt.Dimension(160, 30));

        lblBacSi.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblBacSi.setForeground(new java.awt.Color(36, 52, 71));
        lblBacSi.setText("<html><nobr>Bác sĩ khám <font color='#D9534F'>*</font></nobr></html>");

        cboBacSi.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cboBacSi.setForeground(new java.awt.Color(36, 52, 71));
        cboBacSi.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "BS001 - BS.CKII Trần Quốc Tuấn (Tim mạch)", "BS002 - BS.CKII Lê Hoàng Nam (Nội TH)", "BS003 - TS.BS Phạm Thu Hương (Nhi)", "BS004 - ThS.BS Vũ Minh Đức (Ngoại TQ)" }));
        cboBacSi.setPreferredSize(new java.awt.Dimension(160, 30));

        lblLichHen.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblLichHen.setForeground(new java.awt.Color(36, 52, 71));
        lblLichHen.setText("Mã lịch hẹn");

        cboLichHen.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cboLichHen.setForeground(new java.awt.Color(36, 52, 71));
        cboLichHen.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "LH261201 - 07:30 (18/12/2026)", "Tiếp nhận trực tiếp (Không hẹn)", "LH261202 - 08:00 (18/12/2026)" }));
        cboLichHen.setPreferredSize(new java.awt.Dimension(160, 30));

        lblNgayKham.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblNgayKham.setForeground(new java.awt.Color(36, 52, 71));
        lblNgayKham.setText("<html><nobr>Ngày khám <font color='#D9534F'>*</font></nobr></html>");

        txtNgayKham.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtNgayKham.setForeground(new java.awt.Color(36, 52, 71));
        txtNgayKham.setText("18/12/2026");
        txtNgayKham.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtNgayKham.setPreferredSize(new java.awt.Dimension(160, 30));

        lblTrangThai.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblTrangThai.setForeground(new java.awt.Color(36, 52, 71));
        lblTrangThai.setText("Trạng thái");

        cboTrangThai.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cboTrangThai.setForeground(new java.awt.Color(36, 52, 71));
        cboTrangThai.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Đang khám", "Chờ khám", "Hoàn thành" }));
        cboTrangThai.setPreferredSize(new java.awt.Dimension(160, 30));

        javax.swing.GroupLayout pnlNhomThongTinPhieuLayout = new javax.swing.GroupLayout(pnlNhomThongTinPhieu);
        pnlNhomThongTinPhieu.setLayout(pnlNhomThongTinPhieuLayout);
        pnlNhomThongTinPhieuLayout.setHorizontalGroup(
            pnlNhomThongTinPhieuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlNhomThongTinPhieuLayout.createSequentialGroup()
                .addGroup(pnlNhomThongTinPhieuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblMaPhieuKham, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblBacSi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblNgayKham, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(pnlNhomThongTinPhieuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtMaPhieuKham, 0, 201, Short.MAX_VALUE)
                    .addComponent(cboBacSi, 0, 201, Short.MAX_VALUE)
                    .addComponent(txtNgayKham, 0, 201, Short.MAX_VALUE))
                .addGap(14, 14, 14)
                .addGroup(pnlNhomThongTinPhieuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblBenhNhan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblLichHen)
                    .addComponent(lblTrangThai))
                .addGap(8, 8, 8)
                .addGroup(pnlNhomThongTinPhieuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(cboBenhNhan, 0, 196, Short.MAX_VALUE)
                    .addComponent(cboLichHen, 0, 196, Short.MAX_VALUE)
                    .addComponent(cboTrangThai, 0, 196, Short.MAX_VALUE)))
        );
        pnlNhomThongTinPhieuLayout.setVerticalGroup(
            pnlNhomThongTinPhieuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlNhomThongTinPhieuLayout.createSequentialGroup()
                .addGroup(pnlNhomThongTinPhieuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblMaPhieuKham, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtMaPhieuKham, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblBenhNhan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cboBenhNhan, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(pnlNhomThongTinPhieuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblBacSi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cboBacSi, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblLichHen)
                    .addComponent(cboLichHen, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(pnlNhomThongTinPhieuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNgayKham, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNgayKham, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTrangThai)
                    .addComponent(cboTrangThai, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );

        pnlNhomChiSoSinhHieu.setBackground(new java.awt.Color(255, 255, 255));
        pnlNhomChiSoSinhHieu.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), "Nhóm 2: Chỉ số sinh hiệu & triệu chứng", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 13), new java.awt.Color(23, 107, 103)), javax.swing.BorderFactory.createEmptyBorder(8, 12, 10, 12))); // NOI18N

        lblChieuCao.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblChieuCao.setForeground(new java.awt.Color(36, 52, 71));
        lblChieuCao.setText("Chiều cao (cm)");

        txtChieuCao.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtChieuCao.setForeground(new java.awt.Color(36, 52, 71));
        txtChieuCao.setText("170");
        txtChieuCao.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtChieuCao.setPreferredSize(new java.awt.Dimension(70, 30));

        lblCanNang.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblCanNang.setForeground(new java.awt.Color(36, 52, 71));
        lblCanNang.setText("Cân nặng (kg)");

        txtCanNang.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtCanNang.setForeground(new java.awt.Color(36, 52, 71));
        txtCanNang.setText("68.5");
        txtCanNang.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtCanNang.setPreferredSize(new java.awt.Dimension(70, 30));

        lblHuyetAp.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblHuyetAp.setForeground(new java.awt.Color(36, 52, 71));
        lblHuyetAp.setText("<html><nobr>Huyết áp <font color='#D9534F'>*</font></nobr></html>");

        txtHuyetAp.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtHuyetAp.setForeground(new java.awt.Color(36, 52, 71));
        txtHuyetAp.setText("145/90 mmHg");
        txtHuyetAp.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtHuyetAp.setPreferredSize(new java.awt.Dimension(95, 30));

        lblNhietDo.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblNhietDo.setForeground(new java.awt.Color(36, 52, 71));
        lblNhietDo.setText("<html><nobr>Nhiệt độ <font color='#D9534F'>*</font></nobr></html>");

        txtNhietDo.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtNhietDo.setForeground(new java.awt.Color(36, 52, 71));
        txtNhietDo.setText("36.8 °C");
        txtNhietDo.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtNhietDo.setPreferredSize(new java.awt.Dimension(75, 30));

        lblTrieuChung.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblTrieuChung.setForeground(new java.awt.Color(36, 52, 71));
        lblTrieuChung.setText("<html><nobr>Triệu chứng <font color='#D9534F'>*</font></nobr></html>");

        scrTrieuChung.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)));

        txtTrieuChung.setColumns(18);
        txtTrieuChung.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtTrieuChung.setForeground(new java.awt.Color(36, 52, 71));
        txtTrieuChung.setLineWrap(true);
        txtTrieuChung.setRows(2);
        txtTrieuChung.setText("Đau đầu vùng chẩm buổi sáng, hồi hộp nhẹ khi gắng sức, huyết áp đo tại phòng tiếp nhận 145/90 mmHg.");
        txtTrieuChung.setWrapStyleWord(true);
        txtTrieuChung.setBorder(javax.swing.BorderFactory.createEmptyBorder(4, 6, 4, 6));
        scrTrieuChung.setViewportView(txtTrieuChung);

        javax.swing.GroupLayout pnlNhomChiSoSinhHieuLayout = new javax.swing.GroupLayout(pnlNhomChiSoSinhHieu);
        pnlNhomChiSoSinhHieu.setLayout(pnlNhomChiSoSinhHieuLayout);
        pnlNhomChiSoSinhHieuLayout.setHorizontalGroup(
            pnlNhomChiSoSinhHieuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlNhomChiSoSinhHieuLayout.createSequentialGroup()
                .addGroup(pnlNhomChiSoSinhHieuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblChieuCao)
                    .addComponent(lblHuyetAp, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(pnlNhomChiSoSinhHieuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtChieuCao, 0, 131, Short.MAX_VALUE)
                    .addComponent(txtHuyetAp, 0, 131, Short.MAX_VALUE))
                .addGap(16, 16, 16)
                .addGroup(pnlNhomChiSoSinhHieuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblCanNang)
                    .addComponent(lblNhietDo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(pnlNhomChiSoSinhHieuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtCanNang, 0, 132, Short.MAX_VALUE)
                    .addComponent(txtNhietDo, 0, 132, Short.MAX_VALUE)))
            .addGroup(pnlNhomChiSoSinhHieuLayout.createSequentialGroup()
                .addComponent(lblTrieuChung, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(scrTrieuChung, 0, 366, Short.MAX_VALUE))
        );
        pnlNhomChiSoSinhHieuLayout.setVerticalGroup(
            pnlNhomChiSoSinhHieuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlNhomChiSoSinhHieuLayout.createSequentialGroup()
                .addGroup(pnlNhomChiSoSinhHieuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblChieuCao)
                    .addComponent(txtChieuCao, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblCanNang)
                    .addComponent(txtCanNang, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(pnlNhomChiSoSinhHieuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblHuyetAp, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtHuyetAp, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblNhietDo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNhietDo, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(pnlNhomChiSoSinhHieuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTrieuChung, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(scrTrieuChung, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );

        pnlTacVuPhieuKham.setBackground(new java.awt.Color(255, 255, 255));
        pnlTacVuPhieuKham.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(8, 12, 8, 12)));

        lblTimKiem.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblTimKiem.setForeground(new java.awt.Color(36, 52, 71));
        lblTimKiem.setText("Tìm phiếu:");

        txtTimKiem.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtTimKiem.setForeground(new java.awt.Color(36, 52, 71));
        txtTimKiem.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtTimKiem.setPreferredSize(new java.awt.Dimension(180, 30));

        cboLocTrangThai.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cboLocTrangThai.setForeground(new java.awt.Color(36, 52, 71));
        cboLocTrangThai.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tất cả trạng thái", "Chờ khám", "Đang khám", "Hoàn thành" }));
        cboLocTrangThai.setPreferredSize(new java.awt.Dimension(155, 30));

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

        javax.swing.GroupLayout pnlTacVuPhieuKhamLayout = new javax.swing.GroupLayout(pnlTacVuPhieuKham);
        pnlTacVuPhieuKham.setLayout(pnlTacVuPhieuKhamLayout);
        pnlTacVuPhieuKhamLayout.setHorizontalGroup(
            pnlTacVuPhieuKhamLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTacVuPhieuKhamLayout.createSequentialGroup()
                .addComponent(lblTimKiem)
                .addGap(6, 6, 6)
                .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(cboLocTrangThai, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(btnTimKiem)
                .addGap(0, 106, Short.MAX_VALUE)
                .addComponent(btnThem)
                .addGap(6, 6, 6)
                .addComponent(btnCapNhat)
                .addGap(6, 6, 6)
                .addComponent(btnXoa)
                .addGap(6, 6, 6)
                .addComponent(btnLamMoi)
                .addGap(142, 142, 142))
        );
        pnlTacVuPhieuKhamLayout.setVerticalGroup(
            pnlTacVuPhieuKhamLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
            .addComponent(lblTimKiem)
            .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(cboLocTrangThai, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(btnTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(btnThem, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(btnCapNhat, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(btnXoa, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(btnLamMoi, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pnlDanhSachPhieuKham.setBackground(new java.awt.Color(255, 255, 255));
        pnlDanhSachPhieuKham.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), "Danh sách phiếu khám bệnh trong ngày", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 13), new java.awt.Color(23, 107, 103)), javax.swing.BorderFactory.createEmptyBorder(6, 10, 10, 10))); // NOI18N
        pnlDanhSachPhieuKham.setLayout(new java.awt.BorderLayout());

        scrPhieuKham.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)));

        tblPhieuKham.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        tblPhieuKham.setForeground(new java.awt.Color(36, 52, 71));
        tblPhieuKham.setFillsViewportHeight(true);
        tblPhieuKham.setGridColor(new java.awt.Color(213, 223, 229));
        tblPhieuKham.setRowHeight(28);
        tblPhieuKham.setSelectionBackground(new java.awt.Color(220, 239, 235));
        tblPhieuKham.setSelectionForeground(new java.awt.Color(36, 52, 71));
        tblPhieuKham.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"PK261201", "LH261201", "Nguyễn Văn Hải", "BS. Trần Quốc Tuấn", "18/12/2026", "170cm / 68.5kg", "145/90 mmHg", "36.8 °C", "Đau đầu vùng chẩm, hồi hộp nhẹ", "Đang khám"},
                {"PK261202", "LH261202", "Trần Thị Mai Anh", "BS. Lê Hoàng Nam", "18/12/2026", "160cm / 52.0kg", "115/75 mmHg", "36.6 °C", "Đau thượng vị, ợ hơi ợ chua", "Đang khám"},
                {"PK261203", "LH261203", "Lê Quang Vinh", "BS. Lê Hoàng Nam", "18/12/2026", "168cm / 72.0kg", "130/80 mmHg", "36.7 °C", "Khát nước nhiều, mệt mỏi", "Hoàn thành"},
                {"PK261204", "LH261204", "Phạm Hoàng Yến", "BS. Phạm Thu Hương", "18/12/2026", "122cm / 24.0kg", "100/65 mmHg", "38.2 °C", "Ho khan, sốt nhẹ 2 ngày", "Chờ khám"},
                {"PK261205", "Trực tiếp", "Vũ Đình Trọng", "BS. Trần Quốc Tuấn", "18/12/2026", "166cm / 65.0kg", "150/95 mmHg", "36.9 °C", "Tức ngực trái khi leo cầu thang", "Chờ khám"},
                {"PK261206", "LH261207", "Hoàng Minh Đức", "BS. Vũ Minh Đức", "18/12/2026", "173cm / 70.5kg", "120/80 mmHg", "36.7 °C", "Đau tức hạ sườn phải sau ăn", "Hoàn thành"}
            },
            new String [] {
                "Mã phiếu", "Lịch hẹn", "Bệnh nhân", "Bác sĩ khám", "Ngày khám", "Cao/Nặng", "Huyết áp", "Nhiệt độ", "Triệu chứng chính", "Trạng thái"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrPhieuKham.setViewportView(tblPhieuKham);

        pnlDanhSachPhieuKham.add(scrPhieuKham);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlThongTinBenhNhanNgang, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlNhomThongTinPhieu, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(10, 10, 10)
                .addComponent(pnlNhomChiSoSinhHieu, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addComponent(pnlTacVuPhieuKham, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(pnlDanhSachPhieuKham, 0, 1124, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlThongTinBenhNhanNgang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlNhomThongTinPhieu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pnlNhomChiSoSinhHieu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addComponent(pnlTacVuPhieuKham, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(pnlDanhSachPhieuKham, 0, 350, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void initLogic() {
        initBannerData();
        loadTable(phieuKhamDao.getAll());
        if (tblPhieuKham.getRowCount() > 0) {
            tblPhieuKham.setRowSelectionInterval(0, 0);
            fillFormFromSelectedRow();
        } else {
            updatePatientBanner();
        }

        tblPhieuKham.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                fillFormFromSelectedRow();
            }
        });

        cboBenhNhan.addActionListener(e -> updatePatientBanner());

        btnTimKiem.addActionListener(e -> applyFilter());
        cboLocTrangThai.addActionListener(e -> applyFilter());
        txtTimKiem.addActionListener(e -> applyFilter());

        btnThem.addActionListener(e -> handleThem());
        btnCapNhat.addActionListener(e -> handleCapNhat());
        btnXoa.addActionListener(e -> handleXoa());
        btnLamMoi.addActionListener(e -> handleLamMoi());
    }

    private void initBannerData() {
        benhNhanBannerMap.put("BN001", new String[]{"BN001", "Nguyễn Văn Hải", "14/05/1986 - Nam", "BHYT 80% (Còn hạn)  |  Cảnh báo: Dị ứng Penicillin"});
        benhNhanBannerMap.put("BN002", new String[]{"BN002", "Trần Thị Mai Anh", "22/09/1992 - Nữ", "BHYT 80% (Còn hạn)  |  Chưa ghi nhận dị ứng"});
        benhNhanBannerMap.put("BN003", new String[]{"BN003", "Lê Quang Vinh", "08/11/1978 - Nam", "BHYT 100% (Còn hạn)  |  Tiền sử: Đái tháo đường type 2"});
        benhNhanBannerMap.put("BN004", new String[]{"BN004", "Phạm Hoàng Yến", "19/03/2018 - Nữ", "BHYT Trẻ em 100%  |  Chưa ghi nhận dị ứng"});
        benhNhanBannerMap.put("BN005", new String[]{"BN005", "Vũ Đình Trọng", "03/07/1969 - Nam", "BHYT 80% (Còn hạn)  |  Cảnh báo: Tăng huyết áp"});
        benhNhanBannerMap.put("BN007", new String[]{"BN007", "Hoàng Minh Đức", "12/01/1984 - Nam", "Khám dịch vụ  |  Chưa ghi nhận dị ứng"});
    }

    private void updatePatientBanner() {
        String selected = String.valueOf(cboBenhNhan.getSelectedItem());
        String maBN = parseCodePrefix(selected);
        String[] info = benhNhanBannerMap.get(maBN);
        if (info != null) {
            txtBannerMaBN.setText(info[0]);
            txtBannerHoTen.setText(info[1]);
            txtBannerNgaySinh.setText(info[2]);
            txtBannerLuuY.setText(info[3]);
        } else {
            txtBannerMaBN.setText(maBN);
            txtBannerHoTen.setText(parseNameAfterCode(selected));
            txtBannerNgaySinh.setText("Chưa cập nhật");
            txtBannerLuuY.setText("Chưa có thông tin BHYT / dị ứng");
        }
    }

    private void loadTable(List<PhieuKham> danhSach) {
        DefaultTableModel model = (DefaultTableModel) tblPhieuKham.getModel();
        model.setRowCount(0);
        for (PhieuKham pk : danhSach) {
            model.addRow(new Object[]{
                pk.getMaPhieuKham(),
                pk.getMaLichHen(),
                pk.getTenBenhNhan(),
                pk.getTenBacSi(),
                pk.getNgayKham(),
                pk.getCaoNangDisplay(),
                pk.getHuyetAp(),
                pk.getNhietDo(),
                pk.getTrieuChung(),
                pk.getTrangThai()
            });
        }
    }

    private void applyFilter() {
        String tuKhoa = txtTimKiem.getText().trim();
        String trangThai = String.valueOf(cboLocTrangThai.getSelectedItem());
        loadTable(phieuKhamDao.filter(tuKhoa, trangThai));
    }

    private void fillFormFromSelectedRow() {
        int row = tblPhieuKham.getSelectedRow();
        if (row < 0) {
            return;
        }
        String maPK = String.valueOf(tblPhieuKham.getValueAt(row, 0));
        PhieuKham pk = phieuKhamDao.findById(maPK);
        if (pk == null) {
            return;
        }
        txtMaPhieuKham.setText(pk.getMaPhieuKham());
        selectComboItemContaining(cboBenhNhan, pk.getMaBenhNhan(), pk.getTenBenhNhan());
        selectComboItemContaining(cboBacSi, pk.getMaBacSi(), extractCoreName(pk.getTenBacSi()));
        if ("Trực tiếp".equalsIgnoreCase(pk.getMaLichHen())) {
            selectComboItemContaining(cboLichHen, "Trực tiếp", "Tiếp nhận trực tiếp");
        } else {
            selectComboItemContaining(cboLichHen, pk.getMaLichHen(), pk.getMaLichHen());
        }
        txtNgayKham.setText(pk.getNgayKham());
        cboTrangThai.setSelectedItem(pk.getTrangThai());

        String cao = (pk.getChieuCao() == (long) pk.getChieuCao())
                ? String.valueOf((long) pk.getChieuCao())
                : String.valueOf(pk.getChieuCao());
        txtChieuCao.setText(cao);
        txtCanNang.setText(String.valueOf(pk.getCanNang()));
        txtHuyetAp.setText(pk.getHuyetAp());
        txtNhietDo.setText(pk.getNhietDo());
        txtTrieuChung.setText(pk.getTrieuChung());

        updatePatientBanner();
    }

    private void handleThem() {
        PhieuKham pk = readForm();
        if (pk == null) {
            return;
        }
        if (phieuKhamDao.findById(pk.getMaPhieuKham()) != null) {
            showError("Mã phiếu khám \"" + pk.getMaPhieuKham() + "\" đã tồn tại.");
            txtMaPhieuKham.requestFocus();
            return;
        }
        if (phieuKhamDao.insert(pk)) {
            applyFilter();
            selectRowByMa(pk.getMaPhieuKham());
            JOptionPane.showMessageDialog(this, "Thêm phiếu khám thành công!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void handleCapNhat() {
        PhieuKham pk = readForm();
        if (pk == null) {
            return;
        }
        if (phieuKhamDao.findById(pk.getMaPhieuKham()) == null) {
            showError("Không tìm thấy mã phiếu khám \"" + pk.getMaPhieuKham() + "\" để cập nhật.");
            return;
        }
        if (phieuKhamDao.update(pk)) {
            applyFilter();
            selectRowByMa(pk.getMaPhieuKham());
            JOptionPane.showMessageDialog(this, "Cập nhật phiếu khám thành công!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void handleXoa() {
        String maPK = getSelectedOrFormMaPK();
        if (maPK == null || maPK.isEmpty()) {
            showError("Vui lòng chọn phiếu khám cần xóa.");
            return;
        }
        if (phieuKhamDao.findById(maPK) == null) {
            showError("Không tìm thấy phiếu khám \"" + maPK + "\".");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this,
                "Bạn có chắc chắn muốn xóa phiếu khám " + maPK + "?",
                "Xác nhận xóa", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (confirm == JOptionPane.YES_OPTION && phieuKhamDao.delete(maPK)) {
            handleLamMoi();
            JOptionPane.showMessageDialog(this, "Đã xóa phiếu khám " + maPK + ".", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void handleLamMoi() {
        txtTimKiem.setText("");
        cboLocTrangThai.setSelectedIndex(0);

        txtMaPhieuKham.setText(phieuKhamDao.generateNextId());
        if (cboBenhNhan.getItemCount() > 0) {
            cboBenhNhan.setSelectedIndex(0);
        }
        if (cboBacSi.getItemCount() > 0) {
            cboBacSi.setSelectedIndex(0);
        }
        if (cboLichHen.getItemCount() > 0) {
            cboLichHen.setSelectedIndex(0);
        }
        txtNgayKham.setText("18/12/2026");
        cboTrangThai.setSelectedItem("Chờ khám");
        txtChieuCao.setText("");
        txtCanNang.setText("");
        txtHuyetAp.setText("");
        txtNhietDo.setText("");
        txtTrieuChung.setText("");

        updatePatientBanner();
        applyFilter();
        tblPhieuKham.clearSelection();
    }

    private PhieuKham readForm() {
        String maPK = txtMaPhieuKham.getText().trim();
        if (maPK.isEmpty()) {
            showError("Vui lòng nhập mã phiếu khám.");
            txtMaPhieuKham.requestFocus();
            return null;
        }

        String ngayKham = txtNgayKham.getText().trim();
        if (!isValidDate(ngayKham)) {
            showError("Ngày khám phải đúng định dạng dd/MM/yyyy (ví dụ: 18/12/2026).");
            txtNgayKham.requestFocus();
            return null;
        }

        double chieuCao = 0;
        if (!txtChieuCao.getText().trim().isEmpty()) {
            try {
                chieuCao = Double.parseDouble(txtChieuCao.getText().trim());
                if (chieuCao <= 0) {
                    showError("Chiều cao phải lớn hơn 0.");
                    txtChieuCao.requestFocus();
                    return null;
                }
            } catch (NumberFormatException e) {
                showError("Chiều cao phải là số hợp lệ.");
                txtChieuCao.requestFocus();
                return null;
            }
        }

        double canNang = 0;
        if (!txtCanNang.getText().trim().isEmpty()) {
            try {
                canNang = Double.parseDouble(txtCanNang.getText().trim());
                if (canNang <= 0) {
                    showError("Cân nặng phải lớn hơn 0.");
                    txtCanNang.requestFocus();
                    return null;
                }
            } catch (NumberFormatException e) {
                showError("Cân nặng phải là số hợp lệ.");
                txtCanNang.requestFocus();
                return null;
            }
        }

        String huyetAp = txtHuyetAp.getText().trim();
        if (huyetAp.isEmpty()) {
            showError("Vui lòng nhập chỉ số huyết áp.");
            txtHuyetAp.requestFocus();
            return null;
        }

        String nhietDo = txtNhietDo.getText().trim();
        if (nhietDo.isEmpty()) {
            showError("Vui lòng nhập nhiệt độ cơ thể.");
            txtNhietDo.requestFocus();
            return null;
        }

        String trieuChung = txtTrieuChung.getText().trim();
        if (trieuChung.isEmpty()) {
            showError("Vui lòng nhập triệu chứng ban đầu.");
            txtTrieuChung.requestFocus();
            return null;
        }

        String bnItem = String.valueOf(cboBenhNhan.getSelectedItem());
        String maBN = parseCodePrefix(bnItem);
        String tenBN = parseNameAfterCode(bnItem);

        String bsItem = String.valueOf(cboBacSi.getSelectedItem());
        String maBS = parseCodePrefix(bsItem);
        String tenBS = formatShortDoctorName(bsItem);

        String lhItem = String.valueOf(cboLichHen.getSelectedItem());
        String maLH = lhItem.toLowerCase().contains("trực tiếp") ? "Trực tiếp" : parseCodePrefix(lhItem);

        String trangThai = String.valueOf(cboTrangThai.getSelectedItem());

        return new PhieuKham(maPK, maLH, maBN, tenBN, maBS, tenBS, ngayKham,
                chieuCao, canNang, huyetAp, nhietDo, trieuChung, trangThai);
    }

    private String getSelectedOrFormMaPK() {
        int row = tblPhieuKham.getSelectedRow();
        if (row >= 0) {
            return String.valueOf(tblPhieuKham.getValueAt(row, 0));
        }
        return txtMaPhieuKham.getText().trim();
    }

    private void selectRowByMa(String maPK) {
        for (int i = 0; i < tblPhieuKham.getRowCount(); i++) {
            if (maPK.equalsIgnoreCase(String.valueOf(tblPhieuKham.getValueAt(i, 0)))) {
                tblPhieuKham.setRowSelectionInterval(i, i);
                fillFormFromSelectedRow();
                return;
            }
        }
    }

    private void selectComboItemContaining(javax.swing.JComboBox<String> combo, String code, String fallbackName) {
        for (int i = 0; i < combo.getItemCount(); i++) {
            String item = combo.getItemAt(i);
            if ((code != null && !code.isEmpty() && item.contains(code))
                    || (fallbackName != null && !fallbackName.isEmpty() && item.toLowerCase().contains(fallbackName.toLowerCase()))) {
                combo.setSelectedIndex(i);
                return;
            }
        }
    }

    private String parseCodePrefix(String item) {
        if (item == null) {
            return "";
        }
        int idx = item.indexOf(" - ");
        return idx > 0 ? item.substring(0, idx).trim() : "";
    }

    private String parseNameAfterCode(String item) {
        if (item == null) {
            return "";
        }
        int idx = item.indexOf(" - ");
        return idx > 0 ? item.substring(idx + 3).trim() : item.trim();
    }

    private String formatShortDoctorName(String item) {
        if (item == null) {
            return "";
        }
        int idx = item.indexOf(" - ");
        String after = idx > 0 ? item.substring(idx + 3) : item;
        String core = extractCoreName(after);
        return core.startsWith("BS.") ? core : "BS. " + core;
    }

    private String extractCoreName(String text) {
        if (text == null) {
            return "";
        }
        String cleaned = text.replace("BS.CKII", "")
                .replace("TS.BS", "")
                .replace("ThS.BS", "")
                .replace("BS.", "");
        int paren = cleaned.indexOf('(');
        if (paren > 0) {
            cleaned = cleaned.substring(0, paren);
        }
        return cleaned.trim();
    }

    private boolean isValidDate(String dateStr) {
        try {
            LocalDate.parse(dateStr, DATE_FORMATTER);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Lỗi nhập liệu", JOptionPane.ERROR_MESSAGE);
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCapNhat;
    private javax.swing.JButton btnLamMoi;
    private javax.swing.JButton btnThem;
    private javax.swing.JButton btnTimKiem;
    private javax.swing.JButton btnXoa;
    private javax.swing.JComboBox<String> cboBacSi;
    private javax.swing.JComboBox<String> cboBenhNhan;
    private javax.swing.JComboBox<String> cboLichHen;
    private javax.swing.JComboBox<String> cboLocTrangThai;
    private javax.swing.JComboBox<String> cboTrangThai;
    private javax.swing.JLabel lblBacSi;
    private javax.swing.JLabel lblBannerHoTen;
    private javax.swing.JLabel lblBannerLuuY;
    private javax.swing.JLabel lblBannerMaBN;
    private javax.swing.JLabel lblBannerNgaySinh;
    private javax.swing.JLabel lblBenhNhan;
    private javax.swing.JLabel lblCanNang;
    private javax.swing.JLabel lblChieuCao;
    private javax.swing.JLabel lblHuyetAp;
    private javax.swing.JLabel lblLichHen;
    private javax.swing.JLabel lblMaPhieuKham;
    private javax.swing.JLabel lblNgayKham;
    private javax.swing.JLabel lblNhietDo;
    private javax.swing.JLabel lblTimKiem;
    private javax.swing.JLabel lblTrangThai;
    private javax.swing.JLabel lblTrieuChung;
    private javax.swing.JPanel pnlDanhSachPhieuKham;
    private javax.swing.JPanel pnlNhomChiSoSinhHieu;
    private javax.swing.JPanel pnlNhomThongTinPhieu;
    private javax.swing.JPanel pnlTacVuPhieuKham;
    private javax.swing.JPanel pnlThongTinBenhNhanNgang;
    private javax.swing.JScrollPane scrPhieuKham;
    private javax.swing.JScrollPane scrTrieuChung;
    private javax.swing.JTable tblPhieuKham;
    private javax.swing.JTextField txtBannerHoTen;
    private javax.swing.JTextField txtBannerLuuY;
    private javax.swing.JTextField txtBannerMaBN;
    private javax.swing.JTextField txtBannerNgaySinh;
    private javax.swing.JTextField txtCanNang;
    private javax.swing.JTextField txtChieuCao;
    private javax.swing.JTextField txtHuyetAp;
    private javax.swing.JTextField txtMaPhieuKham;
    private javax.swing.JTextField txtNgayKham;
    private javax.swing.JTextField txtNhietDo;
    private javax.swing.JTextField txtTimKiem;
    private javax.swing.JTextArea txtTrieuChung;
    // End of variables declaration//GEN-END:variables
}
