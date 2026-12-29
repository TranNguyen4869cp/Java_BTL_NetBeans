package com.mycompany.java_btl;

import QL_HSBN_UI.MainFrame;
import QL_HSBN_UI.UITheme;
import javax.swing.SwingUtilities;

/**
 * Diem khoi chay ung dung Quan ly Ho so Benh nhan MediCare Desktop.
 */
public class Java_BTL {

    public static void main(String[] args) {
        UITheme.setupLookAndFeel();
        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}
