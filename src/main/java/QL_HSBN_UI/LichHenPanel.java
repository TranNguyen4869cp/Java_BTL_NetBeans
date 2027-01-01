package QL_HSBN_UI;

import QL_HSBN_Dao.LichHenDao;
import QL_HSBN_Model.LichHen;
import java.awt.Window;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

/**
 * Giao dien LichHenPanel - He thong Quan ly Ho so Benh nhan MediCare.
 * Tuong thich 100% voi Apache NetBeans GUI Builder (Matisse).
 */
public class LichHenPanel extends javax.swing.JPanel {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/uuuu")
            .withResolverStyle(ResolverStyle.STRICT);
    private final LichHenDao lichHenDao = new LichHenDao();

    public LichHenPanel() {
        initComponents();
        UITheme.styleInputs(this);
        UITheme.styleTable(tblLichHen);
        UITheme.applyStatusRenderer(tblLichHen, 6);
        UITheme.setColumnWidths(tblLichHen, 76, 74, 145, 128, 88, 150, 122);
        initLogic();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlBoLocLichHen = new javax.swing.JPanel();
        lblChonNgay = new javax.swing.JLabel();
        txtNgayXemLich = new javax.swing.JTextField();
        lblLocBacSi = new javax.swing.JLabel();
        cboLocBacSi = new javax.swing.JComboBox<>();
        lblLocTrangThai = new javax.swing.JLabel();
        cboLocTrangThai = new javax.swing.JComboBox<>();
        lblTimKiem = new javax.swing.JLabel();
        txtTimKiem = new javax.swing.JTextField();
        btnXemLich = new javax.swing.JButton();
        pnlBangLichHen = new javax.swing.JPanel();
        scrLichHen = new javax.swing.JScrollPane();
        tblLichHen = new javax.swing.JTable();
        btnXacNhanLich = new javax.swing.JButton();
        btnChuyenSangKham = new javax.swing.JButton();
        btnHuyLich = new javax.swing.JButton();
        pnlThongTinDatLich = new javax.swing.JPanel();
        lblMaLichHen = new javax.swing.JLabel();
        txtMaLichHen = new javax.swing.JTextField();
        lblBenhNhan = new javax.swing.JLabel();
        cboBenhNhan = new javax.swing.JComboBox<>();
        lblBacSi = new javax.swing.JLabel();
        cboBacSi = new javax.swing.JComboBox<>();
        lblNgayKham = new javax.swing.JLabel();
        txtNgayKham = new javax.swing.JTextField();
        lblGioKham = new javax.swing.JLabel();
        cboGioKham = new javax.swing.JComboBox<>();
        lblTrangThai = new javax.swing.JLabel();
        cboTrangThai = new javax.swing.JComboBox<>();
        lblLyDoKham = new javax.swing.JLabel();
        scrLyDoKham = new javax.swing.JScrollPane();
        txtLyDoKham = new javax.swing.JTextArea();
        btnThem = new javax.swing.JButton();
        btnCapNhat = new javax.swing.JButton();
        btnXoa = new javax.swing.JButton();
        btnLamMoi = new javax.swing.JButton();

        setBackground(new java.awt.Color(244, 246, 248));
        setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 12, 10, 12));

        pnlBoLocLichHen.setBackground(new java.awt.Color(255, 255, 255));
        pnlBoLocLichHen.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(8, 12, 8, 12)));

        lblChonNgay.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblChonNgay.setForeground(new java.awt.Color(36, 52, 71));
        lblChonNgay.setText("Ngày làm việc:");

        txtNgayXemLich.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtNgayXemLich.setForeground(new java.awt.Color(36, 52, 71));
        txtNgayXemLich.setText("18/12/2026");
        txtNgayXemLich.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtNgayXemLich.setPreferredSize(new java.awt.Dimension(115, 30));

        lblLocBacSi.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblLocBacSi.setForeground(new java.awt.Color(36, 52, 71));
        lblLocBacSi.setText("Bác sĩ:");

        cboLocBacSi.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cboLocBacSi.setForeground(new java.awt.Color(36, 52, 71));
        cboLocBacSi.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tất cả bác sĩ", "BS.CKII Trần Quốc Tuấn (Tim mạch)", "BS.CKII Lê Hoàng Nam (Nội TH)", "TS.BS Phạm Thu Hương (Nhi)" }));
        cboLocBacSi.setPreferredSize(new java.awt.Dimension(230, 30));

        lblLocTrangThai.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblLocTrangThai.setForeground(new java.awt.Color(36, 52, 71));
        lblLocTrangThai.setText("Trạng thái:");

        cboLocTrangThai.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cboLocTrangThai.setForeground(new java.awt.Color(36, 52, 71));
        cboLocTrangThai.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tất cả trạng thái", "Đã xác nhận", "Chờ xác nhận", "Đã chuyển khám", "Đã hủy" }));
        cboLocTrangThai.setPreferredSize(new java.awt.Dimension(150, 30));

        lblTimKiem.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblTimKiem.setForeground(new java.awt.Color(36, 52, 71));
        lblTimKiem.setText("Tìm kiếm:");

        txtTimKiem.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtTimKiem.setForeground(new java.awt.Color(36, 52, 71));
        txtTimKiem.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtTimKiem.setPreferredSize(new java.awt.Dimension(150, 30));

        btnXemLich.setBackground(new java.awt.Color(23, 107, 103));
        btnXemLich.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnXemLich.setForeground(new java.awt.Color(255, 255, 255));
        btnXemLich.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/search.png"))); // NOI18N
        btnXemLich.setText("Xem sổ lịch");
        btnXemLich.setBorder(javax.swing.BorderFactory.createEmptyBorder(6, 12, 6, 12));
        btnXemLich.setFocusPainted(false);
        btnXemLich.setIconTextGap(6);

        javax.swing.GroupLayout pnlBoLocLichHenLayout = new javax.swing.GroupLayout(pnlBoLocLichHen);
        pnlBoLocLichHen.setLayout(pnlBoLocLichHenLayout);
        pnlBoLocLichHenLayout.setHorizontalGroup(
            pnlBoLocLichHenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlBoLocLichHenLayout.createSequentialGroup()
                .addComponent(lblChonNgay)
                .addGap(6, 6, 6)
                .addComponent(txtNgayXemLich, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(lblLocBacSi)
                .addGap(6, 6, 6)
                .addComponent(cboLocBacSi, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(lblLocTrangThai)
                .addGap(6, 6, 6)
                .addComponent(cboLocTrangThai, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(lblTimKiem)
                .addGap(6, 6, 6)
                .addComponent(txtTimKiem, 0, 241, Short.MAX_VALUE)
                .addGap(8, 8, 8)
                .addComponent(btnXemLich))
        );
        pnlBoLocLichHenLayout.setVerticalGroup(
            pnlBoLocLichHenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
            .addComponent(lblChonNgay)
            .addComponent(txtNgayXemLich, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(lblLocBacSi)
            .addComponent(cboLocBacSi, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(lblLocTrangThai)
            .addComponent(cboLocTrangThai, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(lblTimKiem)
            .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(btnXemLich, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pnlBangLichHen.setBackground(new java.awt.Color(255, 255, 255));
        pnlBangLichHen.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), "Sổ lịch hẹn khám theo khung giờ", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 13), new java.awt.Color(23, 107, 103)), javax.swing.BorderFactory.createEmptyBorder(8, 12, 10, 12))); // NOI18N

        scrLichHen.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)));

        tblLichHen.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        tblLichHen.setForeground(new java.awt.Color(36, 52, 71));
        tblLichHen.setFillsViewportHeight(true);
        tblLichHen.setGridColor(new java.awt.Color(213, 223, 229));
        tblLichHen.setRowHeight(28);
        tblLichHen.setSelectionBackground(new java.awt.Color(220, 239, 235));
        tblLichHen.setSelectionForeground(new java.awt.Color(36, 52, 71));
        tblLichHen.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"07:30", "LH261201", "Nguyễn Văn Hải (BN001)", "BS. Trần Quốc Tuấn", "18/12/2026", "Tái khám tăng huyết áp, đo điện tim", "Đã chuyển khám"},
                {"08:00", "LH261202", "Trần Thị Mai Anh (BN002)", "BS. Lê Hoàng Nam", "18/12/2026", "Đau thượng vị, ợ chua kéo dài", "Đã xác nhận"},
                {"08:30", "LH261203", "Lê Quang Vinh (BN003)", "BS. Lê Hoàng Nam", "18/12/2026", "Kiểm tra đường huyết định kỳ", "Đã xác nhận"},
                {"09:00", "LH261204", "Phạm Hoàng Yến (BN004)", "BS. Phạm Thu Hương", "18/12/2026", "Ho khan, sốt nhẹ 38.2 độ 2 ngày", "Chờ xác nhận"},
                {"09:30", "LH261205", "Vũ Đình Trọng (BN005)", "BS. Trần Quốc Tuấn", "18/12/2026", "Tức ngực nhẹ khi leo cầu thang", "Chờ xác nhận"},
                {"10:00", "LH261206", "Đặng Thu Thảo (BN006)", "BS. Ngô Thanh Tùng", "18/12/2026", "Viêm mũi dị ứng thời tiết", "Đã hủy"},
                {"14:00", "LH261207", "Hoàng Minh Đức (BN007)", "BS. Vũ Minh Đức", "18/12/2026", "Tư vấn sỏi túi mật 8mm", "Đã xác nhận"},
                {"15:00", "LH261208", "Bùi Thị Ngọc (BN008)", "BS. Lê Hoàng Nam", "18/12/2026", "Mất ngủ, đau đầu vùng thái dương", "Chờ xác nhận"}
            },
            new String [] {
                "Giờ khám", "Mã LH", "Bệnh nhân", "Bác sĩ phụ trách", "Ngày khám", "Lý do khám", "Trạng thái"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrLichHen.setViewportView(tblLichHen);

        btnXacNhanLich.setBackground(new java.awt.Color(33, 140, 116));
        btnXacNhanLich.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnXacNhanLich.setForeground(new java.awt.Color(255, 255, 255));
        btnXacNhanLich.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/check.png"))); // NOI18N
        btnXacNhanLich.setText("Xác nhận lịch");
        btnXacNhanLich.setBorder(javax.swing.BorderFactory.createEmptyBorder(6, 12, 6, 12));
        btnXacNhanLich.setFocusPainted(false);
        btnXacNhanLich.setIconTextGap(6);

        btnChuyenSangKham.setBackground(new java.awt.Color(23, 107, 103));
        btnChuyenSangKham.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnChuyenSangKham.setForeground(new java.awt.Color(255, 255, 255));
        btnChuyenSangKham.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/forward.png"))); // NOI18N
        btnChuyenSangKham.setText("Chuyển sang khám");
        btnChuyenSangKham.setBorder(javax.swing.BorderFactory.createEmptyBorder(6, 12, 6, 12));
        btnChuyenSangKham.setFocusPainted(false);
        btnChuyenSangKham.setIconTextGap(6);

        btnHuyLich.setBackground(new java.awt.Color(217, 83, 79));
        btnHuyLich.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnHuyLich.setForeground(new java.awt.Color(255, 255, 255));
        btnHuyLich.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/cancel.png"))); // NOI18N
        btnHuyLich.setText("Hủy lịch");
        btnHuyLich.setBorder(javax.swing.BorderFactory.createEmptyBorder(6, 12, 6, 12));
        btnHuyLich.setFocusPainted(false);
        btnHuyLich.setIconTextGap(6);

        javax.swing.GroupLayout pnlBangLichHenLayout = new javax.swing.GroupLayout(pnlBangLichHen);
        pnlBangLichHen.setLayout(pnlBangLichHenLayout);
        pnlBangLichHenLayout.setHorizontalGroup(
            pnlBangLichHenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(scrLichHen, 0, 0, Short.MAX_VALUE)
            .addGroup(pnlBangLichHenLayout.createSequentialGroup()
                .addComponent(btnXacNhanLich)
                .addGap(8, 8, 8)
                .addComponent(btnChuyenSangKham)
                .addGap(8, 8, 8)
                .addComponent(btnHuyLich)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        pnlBangLichHenLayout.setVerticalGroup(
            pnlBangLichHenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlBangLichHenLayout.createSequentialGroup()
                .addComponent(scrLichHen, 0, 568, Short.MAX_VALUE)
                .addGap(10, 10, 10)
                .addGroup(pnlBangLichHenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnXacNhanLich, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnChuyenSangKham, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnHuyLich, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );

        pnlThongTinDatLich.setBackground(new java.awt.Color(255, 255, 255));
        pnlThongTinDatLich.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), "Thông tin phiếu đặt lịch hẹn", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 13), new java.awt.Color(23, 107, 103)), javax.swing.BorderFactory.createEmptyBorder(10, 14, 10, 14))); // NOI18N

        lblMaLichHen.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblMaLichHen.setForeground(new java.awt.Color(36, 52, 71));
        lblMaLichHen.setText("<html><nobr>Mã lịch hẹn <font color='#D9534F'>*</font></nobr></html>");

        txtMaLichHen.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtMaLichHen.setForeground(new java.awt.Color(36, 52, 71));
        txtMaLichHen.setText("LH261202");
        txtMaLichHen.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtMaLichHen.setPreferredSize(new java.awt.Dimension(160, 30));

        lblBenhNhan.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblBenhNhan.setForeground(new java.awt.Color(36, 52, 71));
        lblBenhNhan.setText("<html><nobr>Bệnh nhân <font color='#D9534F'>*</font></nobr></html>");

        cboBenhNhan.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cboBenhNhan.setForeground(new java.awt.Color(36, 52, 71));
        cboBenhNhan.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "BN002 - Trần Thị Mai Anh (0987612340)", "BN001 - Nguyễn Văn Hải (0912458736)", "BN003 - Lê Quang Vinh (0934512890)", "BN004 - Phạm Hoàng Yến (0978234119)", "BN005 - Vũ Đình Trọng (0904129873)" }));
        cboBenhNhan.setPreferredSize(new java.awt.Dimension(160, 30));

        lblBacSi.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblBacSi.setForeground(new java.awt.Color(36, 52, 71));
        lblBacSi.setText("<html><nobr>Bác sĩ phụ trách <font color='#D9534F'>*</font></nobr></html>");

        cboBacSi.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cboBacSi.setForeground(new java.awt.Color(36, 52, 71));
        cboBacSi.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "BS002 - BS.CKII Lê Hoàng Nam (Nội TH)", "BS001 - BS.CKII Trần Quốc Tuấn (Tim mạch)", "BS003 - TS.BS Phạm Thu Hương (Nhi)", "BS004 - ThS.BS Vũ Minh Đức (Ngoại TQ)" }));
        cboBacSi.setPreferredSize(new java.awt.Dimension(160, 30));

        lblNgayKham.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblNgayKham.setForeground(new java.awt.Color(36, 52, 71));
        lblNgayKham.setText("<html><nobr>Ngày khám <font color='#D9534F'>*</font></nobr></html>");

        txtNgayKham.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtNgayKham.setForeground(new java.awt.Color(36, 52, 71));
        txtNgayKham.setText("18/12/2026");
        txtNgayKham.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtNgayKham.setPreferredSize(new java.awt.Dimension(160, 30));

        lblGioKham.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblGioKham.setForeground(new java.awt.Color(36, 52, 71));
        lblGioKham.setText("<html><nobr>Khung giờ khám <font color='#D9534F'>*</font></nobr></html>");

        cboGioKham.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cboGioKham.setForeground(new java.awt.Color(36, 52, 71));
        cboGioKham.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "08:00", "07:30", "08:30", "09:00", "09:30", "10:00", "10:30", "13:30", "14:00", "14:30", "15:00", "15:30" }));
        cboGioKham.setPreferredSize(new java.awt.Dimension(160, 30));

        lblTrangThai.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblTrangThai.setForeground(new java.awt.Color(36, 52, 71));
        lblTrangThai.setText("Trạng thái lịch hẹn");

        cboTrangThai.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cboTrangThai.setForeground(new java.awt.Color(36, 52, 71));
        cboTrangThai.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Đã xác nhận", "Chờ xác nhận", "Đã chuyển khám", "Đã hủy" }));
        cboTrangThai.setPreferredSize(new java.awt.Dimension(160, 30));

        lblLyDoKham.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblLyDoKham.setForeground(new java.awt.Color(36, 52, 71));
        lblLyDoKham.setText("<html><nobr>Lý do đặt khám <font color='#D9534F'>*</font></nobr></html>");

        scrLyDoKham.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)));

        txtLyDoKham.setColumns(18);
        txtLyDoKham.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtLyDoKham.setForeground(new java.awt.Color(36, 52, 71));
        txtLyDoKham.setLineWrap(true);
        txtLyDoKham.setRows(3);
        txtLyDoKham.setText("Đau thượng vị âm ỉ kèm ợ chua kéo dài 1 tuần.");
        txtLyDoKham.setWrapStyleWord(true);
        txtLyDoKham.setBorder(javax.swing.BorderFactory.createEmptyBorder(4, 6, 4, 6));
        scrLyDoKham.setViewportView(txtLyDoKham);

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

        javax.swing.GroupLayout pnlThongTinDatLichLayout = new javax.swing.GroupLayout(pnlThongTinDatLich);
        pnlThongTinDatLich.setLayout(pnlThongTinDatLichLayout);
        pnlThongTinDatLichLayout.setHorizontalGroup(
            pnlThongTinDatLichLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblMaLichHen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(txtMaLichHen, 0, 100, Short.MAX_VALUE)
            .addComponent(lblBenhNhan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(cboBenhNhan, 0, 100, Short.MAX_VALUE)
            .addComponent(lblBacSi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(cboBacSi, 0, 100, Short.MAX_VALUE)
            .addGroup(pnlThongTinDatLichLayout.createSequentialGroup()
                .addGroup(pnlThongTinDatLichLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblNgayKham, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNgayKham, 0, 183, Short.MAX_VALUE))
                .addGap(10, 10, 10)
                .addGroup(pnlThongTinDatLichLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblGioKham, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cboGioKham, 0, 184, Short.MAX_VALUE)))
            .addComponent(lblTrangThai)
            .addComponent(cboTrangThai, 0, 100, Short.MAX_VALUE)
            .addComponent(lblLyDoKham, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(scrLyDoKham, 0, 100, Short.MAX_VALUE)
            .addGroup(pnlThongTinDatLichLayout.createSequentialGroup()
                .addComponent(btnThem, 0, 170, Short.MAX_VALUE)
                .addGap(8, 8, 8)
                .addComponent(btnCapNhat, 0, 170, Short.MAX_VALUE))
            .addGroup(pnlThongTinDatLichLayout.createSequentialGroup()
                .addComponent(btnXoa, 0, 170, Short.MAX_VALUE)
                .addGap(8, 8, 8)
                .addComponent(btnLamMoi, 0, 170, Short.MAX_VALUE))
        );
        pnlThongTinDatLichLayout.setVerticalGroup(
            pnlThongTinDatLichLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlThongTinDatLichLayout.createSequentialGroup()
                .addComponent(lblMaLichHen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(3, 3, 3)
                .addComponent(txtMaLichHen, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(7, 7, 7)
                .addComponent(lblBenhNhan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(3, 3, 3)
                .addComponent(cboBenhNhan, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(7, 7, 7)
                .addComponent(lblBacSi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(3, 3, 3)
                .addComponent(cboBacSi, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(7, 7, 7)
                .addGroup(pnlThongTinDatLichLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNgayKham, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblGioKham, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(3, 3, 3)
                .addGroup(pnlThongTinDatLichLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNgayKham, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cboGioKham, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(7, 7, 7)
                .addComponent(lblTrangThai)
                .addGap(3, 3, 3)
                .addComponent(cboTrangThai, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(7, 7, 7)
                .addComponent(lblLyDoKham, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(3, 3, 3)
                .addComponent(scrLyDoKham, 0, 0, Short.MAX_VALUE)
                .addGap(10, 10, 10)
                .addGroup(pnlThongTinDatLichLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnThem, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCapNhat, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(pnlThongTinDatLichLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnXoa, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnLamMoi, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlBoLocLichHen, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlBangLichHen, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(12, 12, 12)
                .addComponent(pnlThongTinDatLich, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlBoLocLichHen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlBangLichHen, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pnlThongTinDatLich, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void initLogic() {
        loadTable(lichHenDao.filter(txtNgayXemLich.getText(), null, null, null));
        if (tblLichHen.getRowCount() > 1) {
            tblLichHen.setRowSelectionInterval(1, 1);
            fillFormFromSelectedRow();
        } else if (tblLichHen.getRowCount() > 0) {
            tblLichHen.setRowSelectionInterval(0, 0);
            fillFormFromSelectedRow();
        }

        tblLichHen.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                fillFormFromSelectedRow();
            }
        });

        btnXemLich.addActionListener(e -> applyFilter());
        cboLocBacSi.addActionListener(e -> applyFilter());
        cboLocTrangThai.addActionListener(e -> applyFilter());
        txtTimKiem.addActionListener(e -> applyFilter());

        btnThem.addActionListener(e -> handleThem());
        btnCapNhat.addActionListener(e -> handleCapNhat());
        btnXoa.addActionListener(e -> handleXoa());
        btnLamMoi.addActionListener(e -> handleLamMoi());

        btnXacNhanLich.addActionListener(e -> handleXacNhanLich());
        btnChuyenSangKham.addActionListener(e -> handleChuyenSangKham());
        btnHuyLich.addActionListener(e -> handleHuyLich());
    }

    private void loadTable(List<LichHen> danhSach) {
        DefaultTableModel model = (DefaultTableModel) tblLichHen.getModel();
        model.setRowCount(0);
        for (LichHen lh : danhSach) {
            model.addRow(new Object[]{
                lh.getGioKham(),
                lh.getMaLichHen(),
                lh.getBenhNhanDisplay(),
                lh.getTenBacSi(),
                lh.getNgayKham(),
                lh.getLyDoKham(),
                lh.getTrangThai()
            });
        }
    }

    private void applyFilter() {
        String ngay = txtNgayXemLich.getText().trim();
        String bacSi = (String) cboLocBacSi.getSelectedItem();
        String trangThai = (String) cboLocTrangThai.getSelectedItem();
        String tuKhoa = txtTimKiem.getText().trim();
        loadTable(lichHenDao.filter(ngay, bacSi, trangThai, tuKhoa));
    }

    private void fillFormFromSelectedRow() {
        int row = tblLichHen.getSelectedRow();
        if (row < 0) {
            return;
        }
        String maLH = String.valueOf(tblLichHen.getValueAt(row, 1));
        LichHen lh = lichHenDao.findById(maLH);
        if (lh == null) {
            return;
        }
        txtMaLichHen.setText(lh.getMaLichHen());
        selectComboItemContaining(cboBenhNhan, lh.getMaBenhNhan(), lh.getTenBenhNhan());
        selectComboItemContaining(cboBacSi, lh.getMaBacSi(), extractCoreName(lh.getTenBacSi()));
        txtNgayKham.setText(lh.getNgayKham());
        cboGioKham.setSelectedItem(lh.getGioKham());
        cboTrangThai.setSelectedItem(lh.getTrangThai());
        txtLyDoKham.setText(lh.getLyDoKham());
    }

    private void handleThem() {
        LichHen lh = readForm(false);
        if (lh == null) {
            return;
        }
        if (lichHenDao.findById(lh.getMaLichHen()) != null) {
            showError("Mã lịch hẹn \"" + lh.getMaLichHen() + "\" đã tồn tại.");
            txtMaLichHen.requestFocus();
            return;
        }
        if (lichHenDao.hasConflict(lh.getMaBacSi(), lh.getTenBacSi(), lh.getNgayKham(), lh.getGioKham(), null)) {
            showError("Bác sĩ " + lh.getTenBacSi() + " đã có lịch hẹn vào " + lh.getGioKham() + " ngày " + lh.getNgayKham() + ".");
            return;
        }
        if (lichHenDao.insert(lh)) {
            applyFilter();
            selectRowByMa(lh.getMaLichHen());
            JOptionPane.showMessageDialog(this, "Thêm lịch hẹn thành công!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void handleCapNhat() {
        LichHen lh = readForm(true);
        if (lh == null) {
            return;
        }
        if (lichHenDao.findById(lh.getMaLichHen()) == null) {
            showError("Không tìm thấy mã lịch hẹn \"" + lh.getMaLichHen() + "\" để cập nhật.");
            return;
        }
        if (lichHenDao.hasConflict(lh.getMaBacSi(), lh.getTenBacSi(), lh.getNgayKham(), lh.getGioKham(), lh.getMaLichHen())) {
            showError("Bác sĩ " + lh.getTenBacSi() + " đã có lịch hẹn khác vào khung giờ này.");
            return;
        }
        if (lichHenDao.update(lh)) {
            applyFilter();
            selectRowByMa(lh.getMaLichHen());
            JOptionPane.showMessageDialog(this, "Cập nhật lịch hẹn thành công!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void handleXoa() {
        String maLH = getSelectedOrFormMaLH();
        if (maLH == null || maLH.isEmpty()) {
            showError("Vui lòng chọn lịch hẹn cần xóa.");
            return;
        }
        if (lichHenDao.findById(maLH) == null) {
            showError("Không tìm thấy lịch hẹn \"" + maLH + "\".");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this,
                "Bạn có chắc chắn muốn xóa lịch hẹn " + maLH + "?",
                "Xác nhận xóa", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (confirm == JOptionPane.YES_OPTION && lichHenDao.delete(maLH)) {
            handleLamMoi();
            JOptionPane.showMessageDialog(this, "Đã xóa lịch hẹn " + maLH + ".", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void handleLamMoi() {
        txtNgayXemLich.setText("18/12/2026");
        cboLocBacSi.setSelectedIndex(0);
        cboLocTrangThai.setSelectedIndex(0);
        txtTimKiem.setText("");

        txtMaLichHen.setText(lichHenDao.generateNextId());
        if (cboBenhNhan.getItemCount() > 0) {
            cboBenhNhan.setSelectedIndex(0);
        }
        if (cboBacSi.getItemCount() > 0) {
            cboBacSi.setSelectedIndex(0);
        }
        txtNgayKham.setText("18/12/2026");
        if (cboGioKham.getItemCount() > 0) {
            cboGioKham.setSelectedIndex(0);
        }
        cboTrangThai.setSelectedItem("Chờ xác nhận");
        txtLyDoKham.setText("");

        applyFilter();
        tblLichHen.clearSelection();
    }

    private void handleXacNhanLich() {
        String maLH = getSelectedOrFormMaLH();
        LichHen lh = lichHenDao.findById(maLH);
        if (lh == null) {
            showError("Vui lòng chọn một lịch hẹn trong bảng.");
            return;
        }
        if ("Đã hủy".equalsIgnoreCase(lh.getTrangThai())) {
            showError("Không thể xác nhận lịch hẹn đã hủy.");
            return;
        }
        if ("Đã chuyển khám".equalsIgnoreCase(lh.getTrangThai())) {
            showError("Lịch hẹn này đã được chuyển sang khám.");
            return;
        }
        lichHenDao.updateTrangThai(maLH, "Đã xác nhận");
        applyFilter();
        selectRowByMa(maLH);
        JOptionPane.showMessageDialog(this, "Đã xác nhận lịch hẹn " + maLH + ".", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
    }

    private void handleChuyenSangKham() {
        String maLH = getSelectedOrFormMaLH();
        LichHen lh = lichHenDao.findById(maLH);
        if (lh == null) {
            showError("Vui lòng chọn một lịch hẹn trong bảng.");
            return;
        }
        if ("Đã hủy".equalsIgnoreCase(lh.getTrangThai())) {
            showError("Không thể chuyển khám cho lịch hẹn đã hủy.");
            return;
        }
        lichHenDao.updateTrangThai(maLH, "Đã chuyển khám");
        applyFilter();
        selectRowByMa(maLH);

        Window win = SwingUtilities.getWindowAncestor(this);
        if (win instanceof MainFrame mainFrame) {
            int choice = JOptionPane.showConfirmDialog(this,
                    "Đã chuyển lịch hẹn " + maLH + " sang trạng thái \"Đã chuyển khám\".\nBạn có muốn mở màn hình Phiếu khám không?",
                    "Chuyển sang khám", JOptionPane.YES_NO_OPTION, JOptionPane.INFORMATION_MESSAGE);
            if (choice == JOptionPane.YES_OPTION) {
                mainFrame.showFormByIndex(6);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Đã chuyển lịch hẹn " + maLH + " sang khám.", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void handleHuyLich() {
        String maLH = getSelectedOrFormMaLH();
        LichHen lh = lichHenDao.findById(maLH);
        if (lh == null) {
            showError("Vui lòng chọn một lịch hẹn trong bảng.");
            return;
        }
        if ("Đã chuyển khám".equalsIgnoreCase(lh.getTrangThai())) {
            showError("Không thể hủy lịch hẹn đã chuyển khám.");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this,
                "Bạn có chắc chắn muốn hủy lịch hẹn " + maLH + "?",
                "Xác nhận hủy lịch", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (confirm == JOptionPane.YES_OPTION) {
            lichHenDao.updateTrangThai(maLH, "Đã hủy");
            applyFilter();
            selectRowByMa(maLH);
        }
    }

    private LichHen readForm(boolean isUpdate) {
        String maLH = txtMaLichHen.getText().trim();
        if (maLH.isEmpty()) {
            showError("Vui lòng nhập mã lịch hẹn.");
            txtMaLichHen.requestFocus();
            return null;
        }

        String ngayKham = txtNgayKham.getText().trim();
        if (!isValidDate(ngayKham)) {
            showError("Ngày khám phải đúng định dạng dd/MM/yyyy (ví dụ: 18/12/2026).");
            txtNgayKham.requestFocus();
            return null;
        }

        String lyDo = txtLyDoKham.getText().trim();
        if (lyDo.isEmpty()) {
            showError("Vui lòng nhập lý do đặt khám.");
            txtLyDoKham.requestFocus();
            return null;
        }

        String bnItem = String.valueOf(cboBenhNhan.getSelectedItem());
        String maBN = parseCodePrefix(bnItem);
        String tenBN = parsePatientName(bnItem);

        String bsItem = String.valueOf(cboBacSi.getSelectedItem());
        String maBS = parseCodePrefix(bsItem);
        String tenBS = formatShortDoctorName(bsItem);

        String gioKham = String.valueOf(cboGioKham.getSelectedItem());
        String trangThai = String.valueOf(cboTrangThai.getSelectedItem());

        return new LichHen(maLH, maBN, tenBN, maBS, tenBS, ngayKham, gioKham, lyDo, trangThai);
    }

    private String getSelectedOrFormMaLH() {
        int row = tblLichHen.getSelectedRow();
        if (row >= 0) {
            return String.valueOf(tblLichHen.getValueAt(row, 1));
        }
        return txtMaLichHen.getText().trim();
    }

    private void selectRowByMa(String maLH) {
        for (int i = 0; i < tblLichHen.getRowCount(); i++) {
            if (maLH.equalsIgnoreCase(String.valueOf(tblLichHen.getValueAt(i, 1)))) {
                tblLichHen.setRowSelectionInterval(i, i);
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

    private String parsePatientName(String item) {
        if (item == null) {
            return "";
        }
        int idx = item.indexOf(" - ");
        String after = idx > 0 ? item.substring(idx + 3) : item;
        int paren = after.indexOf('(');
        return (paren > 0 ? after.substring(0, paren) : after).trim();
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
    private javax.swing.JButton btnChuyenSangKham;
    private javax.swing.JButton btnHuyLich;
    private javax.swing.JButton btnLamMoi;
    private javax.swing.JButton btnThem;
    private javax.swing.JButton btnXacNhanLich;
    private javax.swing.JButton btnXemLich;
    private javax.swing.JButton btnXoa;
    private javax.swing.JComboBox<String> cboBacSi;
    private javax.swing.JComboBox<String> cboBenhNhan;
    private javax.swing.JComboBox<String> cboGioKham;
    private javax.swing.JComboBox<String> cboLocBacSi;
    private javax.swing.JComboBox<String> cboLocTrangThai;
    private javax.swing.JComboBox<String> cboTrangThai;
    private javax.swing.JLabel lblBacSi;
    private javax.swing.JLabel lblBenhNhan;
    private javax.swing.JLabel lblChonNgay;
    private javax.swing.JLabel lblGioKham;
    private javax.swing.JLabel lblLocBacSi;
    private javax.swing.JLabel lblLocTrangThai;
    private javax.swing.JLabel lblLyDoKham;
    private javax.swing.JLabel lblMaLichHen;
    private javax.swing.JLabel lblNgayKham;
    private javax.swing.JLabel lblTimKiem;
    private javax.swing.JLabel lblTrangThai;
    private javax.swing.JPanel pnlBangLichHen;
    private javax.swing.JPanel pnlBoLocLichHen;
    private javax.swing.JPanel pnlThongTinDatLich;
    private javax.swing.JScrollPane scrLichHen;
    private javax.swing.JScrollPane scrLyDoKham;
    private javax.swing.JTable tblLichHen;
    private javax.swing.JTextArea txtLyDoKham;
    private javax.swing.JTextField txtMaLichHen;
    private javax.swing.JTextField txtNgayKham;
    private javax.swing.JTextField txtNgayXemLich;
    private javax.swing.JTextField txtTimKiem;
    // End of variables declaration//GEN-END:variables
}
