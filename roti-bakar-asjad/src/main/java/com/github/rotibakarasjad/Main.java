package com.github.rotibakarasjad;

import com.github.rotibakarasjad.view.LoginFrame;
import java.awt.EventQueue;
import javax.swing.UIManager;

public class Main {

    
    public static void main(String[] args) {
        // Semua komponen Swing harus dibuat di Event Dispatch Thread
        EventQueue.invokeLater(() -> {
            LoginFrame login = new LoginFrame();
            login.setLocationRelativeTo(null);
            login.setVisible(true);
        });
    }
}