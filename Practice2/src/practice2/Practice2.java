package practice2;

import javax.swing.SwingUtilities;

public class Practice2 {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Variant1Frame().setVisible(true));
    }
}
