package QL_HSBN_UI;

import QL_HSBN_Dao.BacSiDao;
import QL_HSBN_Dao.KhoaDao;
import QL_HSBN_Model.BacSi;
import QL_HSBN_Model.Khoa;
import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.border.CompoundBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

public class KhoaPanel extends javax.swing.JPanel {

    private static final String NO_TRUONG_KHOA = "-- Chưa phân công --";

    private final KhoaDao khoaDao = new KhoaDao();
    private final BacSiDao bacSiDao = new BacSiDao();
    private final Map<String, String> tenBsToMaBs = new LinkedHashMap<>();

    public KhoaPanel() {
        initComponents();
        UITheme.styleInputs(this);
        UITheme.styleTable(tblKhoa);
        UITheme.applyStatusRenderer(tblKhoa, 5);
        UITheme.setColumnWidths(tblKhoa, 75, 155, 135, 105, 165, 100, 320);
        UITheme.styleTable(tblBacSiThuocKhoa);
        UITheme.applyStatusRenderer(tblBacSiThuocKhoa, 5);
        UITheme.setColumnWidths(tblBacSiThuocKhoa, 80, 185, 220, 120, 190, 120);
        initEvents();
        loadTruongKhoaComboBox();
        loadData();
    }

    private void initEvents() {
        btnThem.addActionListener(e -> handleInsert());
        btnCapNhat.addActionListener(e -> handleUpdate());
        btnXoa.addActionListener(e -> handleDelete());
        btnLamMoi.addActionListener(e -> clearForm());
        btnTimKiem.addActionListener(e -> handleSearch());
        tblKhoa.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                fillFormFromSelectedRow();
            }
        });
    }

    private void loadTruongKhoaComboBox() {
        try {
            List<BacSi> dsBacSi = bacSiDao.getAll();
            tenBsToMaBs.clear();
            DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
            model.addElement(NO_TRUONG_KHOA);
            for (BacSi bs : dsBacSi) {
                tenBsToMaBs.put(bs.getHoTen(), bs.getMaBacSi());
                model.addElement(bs.getHoTen());
            }
            cboTruongKhoa.setModel(model);
        } catch (Exception ex) {
            // Giữ danh sách mẫu nếu chưa kết nối được CSDL
        }
    }

    private void loadData() {
        try {
            renderKhoaTable(khoaDao.getAll());
        } catch (Exception ex) {
            // Giữ dữ liệu mẫu trên UI nếu chưa cấu hình DBConnection
        }
    }

    private void renderKhoaTable(List<Khoa> list) {
        DefaultTableModel model = (DefaultTableModel) tblKhoa.getModel();
        model.setRowCount(0);
        for (Khoa k : list) {
            String truongKhoa = k.getTenTruongKhoa() != null ? k.getTenTruongKhoa() : NO_TRUONG_KHOA;
            model.addRow(new Object[]{
                k.getMaKhoa(),
                k.getTenKhoa(),
                k.getViTri(),
                k.getSoDienThoai(),
                truongKhoa,
                k.getTrangThai(),
                k.getMoTa()
            });
        }
    }

    private void fillFormFromSelectedRow() {
        int row = tblKhoa.getSelectedRow();
        if (row < 0) {
            return;
        }
        String maKhoa = String.valueOf(tblKhoa.getValueAt(row, 0));
        String tenKhoa = String.valueOf(tblKhoa.getValueAt(row, 1));
        txtMaKhoa.setText(maKhoa);
        txtTenKhoa.setText(tenKhoa);
        txtViTri.setText(String.valueOf(tblKhoa.getValueAt(row, 2)));
        txtSoDienThoai.setText(String.valueOf(tblKhoa.getValueAt(row, 3)));
        cboTruongKhoa.setSelectedItem(String.valueOf(tblKhoa.getValueAt(row, 4)));
        cboTrangThai.setSelectedItem(String.valueOf(tblKhoa.getValueAt(row, 5)));
        txtMoTa.setText(String.valueOf(tblKhoa.getValueAt(row, 6)));
        loadBacSiThuocKhoa(maKhoa, tenKhoa);
    }

    private void loadBacSiThuocKhoa(String maKhoa, String tenKhoa) {
        try {
            List<BacSi> list = bacSiDao.getByMaKhoa(maKhoa);
            DefaultTableModel model = (DefaultTableModel) tblBacSiThuocKhoa.getModel();
            model.setRowCount(0);
            for (BacSi bs : list) {
                model.addRow(new Object[]{
                    bs.getMaBacSi(),
                    bs.getHoTen(),
                    bs.getChuyenMon(),
                    bs.getSoDienThoai(),
                    bs.getEmail(),
                    bs.getTrangThai()
                });
            }
            updateBacSiPanelTitle(maKhoa, tenKhoa, list.size());
        } catch (Exception ex) {
            // Giữ dữ liệu mẫu nếu chưa cấu hình DBConnection
        }
    }

    private void updateBacSiPanelTitle(String maKhoa, String tenKhoa, int count) {
        if (pnlBacSiThuocKhoa.getBorder() instanceof CompoundBorder cb
                && cb.getOutsideBorder() instanceof TitledBorder tb) {
            tb.setTitle("Danh sách bác sĩ thuộc khoa đang chọn: " + maKhoa + " - " + tenKhoa + " (" + count + " bác sĩ)");
            pnlBacSiThuocKhoa.repaint();
        }
    }

    private Khoa readForm() {
        String ma = txtMaKhoa.getText().trim();
        String ten = txtTenKhoa.getText().trim();
        String viTri = txtViTri.getText().trim();
        String sdt = txtSoDienThoai.getText().trim();
        String tenTruongKhoa = String.valueOf(cboTruongKhoa.getSelectedItem());
        String maTruongKhoa = NO_TRUONG_KHOA.equals(tenTruongKhoa) ? null : tenBsToMaBs.get(tenTruongKhoa);
        String trangThai = String.valueOf(cboTrangThai.getSelectedItem());
        String moTa = txtMoTa.getText().trim();
        if (ma.isEmpty() || ten.isEmpty() || viTri.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ các trường bắt buộc (*).", "Thiếu thông tin", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        return new Khoa(ma, ten, viTri, sdt, maTruongKhoa, tenTruongKhoa, trangThai, moTa);
    }

    private void handleInsert() {
        Khoa k = readForm();
        if (k == null) {
            return;
        }
        try {
            if (khoaDao.insert(k)) {
                JOptionPane.showMessageDialog(this, "Thêm chuyên khoa thành công.");
                loadData();
                clearForm();
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Lỗi thêm chuyên khoa: " + ex.getMessage(), "Lỗi CSDL", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleUpdate() {
        Khoa k = readForm();
        if (k == null) {
            return;
        }
        try {
            if (khoaDao.update(k)) {
                JOptionPane.showMessageDialog(this, "Cập nhật chuyên khoa thành công.");
                loadData();
            } else {
                JOptionPane.showMessageDialog(this, "Không tìm thấy mã khoa để cập nhật.");
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Lỗi cập nhật chuyên khoa: " + ex.getMessage(), "Lỗi CSDL", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleDelete() {
        String ma = txtMaKhoa.getText().trim();
        if (ma.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn hoặc nhập mã khoa cần xóa.");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this, "Xác nhận xóa chuyên khoa " + ma + "?", "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            if (khoaDao.delete(ma)) {
                JOptionPane.showMessageDialog(this, "Xóa chuyên khoa thành công.");
                loadData();
                clearForm();
            } else {
                JOptionPane.showMessageDialog(this, "Không tìm thấy mã khoa để xóa.");
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Lỗi xóa chuyên khoa: " + ex.getMessage(), "Lỗi CSDL", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleSearch() {
        try {
            String keyword = txtTimKiem.getText();
            String trangThai = String.valueOf(cboLocTrangThai.getSelectedItem());
            renderKhoaTable(khoaDao.search(keyword, trangThai));
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Lỗi tìm kiếm chuyên khoa: " + ex.getMessage(), "Lỗi CSDL", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearForm() {
        txtMaKhoa.setText("");
        txtTenKhoa.setText("");
        txtViTri.setText("");
        txtSoDienThoai.setText("");
        txtMoTa.setText("");
        loadTruongKhoaComboBox();
        if (cboTruongKhoa.getItemCount() > 0) {
            cboTruongKhoa.setSelectedIndex(0);
        }
        if (cboTrangThai.getItemCount() > 0) {
            cboTrangThai.setSelectedIndex(0);
        }
        txtTimKiem.setText("");
        tblKhoa.clearSelection();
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
        txtMaKhoa.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtMaKhoa.setPreferredSize(new java.awt.Dimension(160, 30));

        lblTenKhoa.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblTenKhoa.setForeground(new java.awt.Color(36, 52, 71));
        lblTenKhoa.setText("<html><nobr>Tên khoa <font color='#D9534F'>*</font></nobr></html>");

        txtTenKhoa.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtTenKhoa.setForeground(new java.awt.Color(36, 52, 71));
        txtTenKhoa.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtTenKhoa.setPreferredSize(new java.awt.Dimension(160, 30));

        lblViTri.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblViTri.setForeground(new java.awt.Color(36, 52, 71));
        lblViTri.setText("<html><nobr>Vị trí <font color='#D9534F'>*</font></nobr></html>");

        txtViTri.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtViTri.setForeground(new java.awt.Color(36, 52, 71));
        txtViTri.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtViTri.setPreferredSize(new java.awt.Dimension(160, 30));

        lblSoDienThoai.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblSoDienThoai.setForeground(new java.awt.Color(36, 52, 71));
        lblSoDienThoai.setText("Số điện thoại");

        txtSoDienThoai.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtSoDienThoai.setForeground(new java.awt.Color(36, 52, 71));
        txtSoDienThoai.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        txtSoDienThoai.setPreferredSize(new java.awt.Dimension(160, 30));

        lblTruongKhoa.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblTruongKhoa.setForeground(new java.awt.Color(36, 52, 71));
        lblTruongKhoa.setText("Trưởng khoa");

        cboTruongKhoa.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cboTruongKhoa.setForeground(new java.awt.Color(36, 52, 71));
        cboTruongKhoa.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-- Chưa phân công --" }));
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
        pnlBacSiThuocKhoa.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(213, 223, 229)), "Danh sách bác sĩ thuộc khoa đang chọn", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 13), new java.awt.Color(23, 107, 103)), javax.swing.BorderFactory.createEmptyBorder(6, 10, 8, 10))); // NOI18N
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
