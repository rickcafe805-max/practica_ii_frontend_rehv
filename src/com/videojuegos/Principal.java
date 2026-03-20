package com.videojuegos;

import com.videojuegos.view.VentanaVideojuegos;
import javax.swing.SwingUtilities;

public class Principal {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            VentanaVideojuegos ventana = new VentanaVideojuegos();
            ventana.setVisible(true);
            
        });
    }
}
