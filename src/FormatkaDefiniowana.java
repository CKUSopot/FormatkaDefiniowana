import javax.swing.*;
import java.awt.*;

public class FormatkaDefiniowana extends JFrame {
    public FormatkaDefiniowana() {
        setTitle("Moja pierwsza WYSIWYG Formatka");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        FormatkaOsobowa formatkaOsobowa = new FormatkaOsobowa();
        add(formatkaOsobowa.panelGlowny);
    }

    public static void main(String[] args) {
        new FormatkaDefiniowana().setVisible(true);
    }
}
