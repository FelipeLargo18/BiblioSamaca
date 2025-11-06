package co.edu.uptc.view;

import javax.swing.JOptionPane;

public class IOManager {

    public String readData(String message) {
        return JOptionPane.showInputDialog(message);
    }

    public void showMessage(String message) {
        JOptionPane.showMessageDialog(null, message);
    }

    public int showMenu() {
        String menu = "1. Agregar libro central\n"
                    + "2. Agregar libro comunitario\n"
                    + "3. Mostrar libros\n"
                    + "4. Prestar libro\n"
                    + "5. Devolver libro\n"
                    + "6. Salir";
        return Integer.parseInt(JOptionPane.showInputDialog(menu));
    }
}

