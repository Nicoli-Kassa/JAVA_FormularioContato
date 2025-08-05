package org.example;

import org.example.controller.FormularioController;
import org.example.view.FormularioView;

public class Main {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            FormularioView view = new FormularioView();
            new FormularioController(view);
            view.exibir();
        });
    }
}
