import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FormatkaOsobowa {
    public JPanel panelGlowny;
    private JPanel panelGorny;
    private JTextField txtImie;
    private JTextField txtNazwisko;
    private JTextField txtEmail;
    private JPasswordField txtPassword;
    private JButton btnOk;
    private JLabel lblWynik;

    public FormatkaOsobowa() {
        btnOk.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String imie = "Imię: " + txtImie.getText().trim();
                imie += " Nazwisko: " + txtNazwisko.getText().trim();
                imie += " Email: " + txtEmail.getText().trim();
                lblWynik.setText(imie);
            }
        });
    }
}
