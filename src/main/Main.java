package main;

import model.Tenis;
import view.ConsoleMenu;

import javax.swing.*;

public class Main {

    public static void main(String[] args) {

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.err.println("No se pudo aplicar el tema del sistema.");
        }

        SwingUtilities.invokeLater(() -> {
            ConsoleMenu menu = new ConsoleMenu();
            menu.setVisible(true);
        });
    }
}