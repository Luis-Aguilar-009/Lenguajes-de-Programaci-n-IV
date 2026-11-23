package actividad1imc;

import javax.swing.*;
import java.awt.event.*;

public class Actividad1IMC extends JFrame {

    private final JTextField txtPeso;
    private final JTextField txtEstatura;
    private final JLabel lblResultado;
    private final JButton btnCalcular;

    public Actividad1IMC() {
        setTitle("Calculadora de IMC");
        setSize(350, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblPeso = new JLabel("Peso (kg):");
        lblPeso.setBounds(30, 30, 100, 25);
        add(lblPeso);

        txtPeso = new JTextField();
        txtPeso.setBounds(140, 30, 150, 25);
        add(txtPeso);

        JLabel lblEstatura = new JLabel("Estatura (m):");
        lblEstatura.setBounds(30, 70, 100, 25);
        add(lblEstatura);

        txtEstatura = new JTextField();
        txtEstatura.setBounds(140, 70, 150, 25);
        add(txtEstatura);

        btnCalcular = new JButton("Calcular IMC");
        btnCalcular.setBounds(100, 120, 150, 30);
        add(btnCalcular);

        lblResultado = new JLabel("Resultado");
        lblResultado.setBounds(30, 170, 300, 25);
        add(lblResultado);

        btnCalcular.addActionListener((ActionEvent e) -> {
            calcular();
        });
    }

    private void calcular() {
        try {
            double peso = Double.parseDouble(txtPeso.getText());
            double estatura = Double.parseDouble(txtEstatura.getText());

            if (peso <= 0 || estatura <= 0) {
                lblResultado.setText("Valores inválidos");
                return;
            }

            Paciente paciente = new Paciente(peso, estatura);

            String texto = String.format("IMC: %.2f - %s",
                    paciente.getImc(),
                    paciente.getClasificacion());

            lblResultado.setText(texto);

        } catch (NumberFormatException ex) {
            lblResultado.setText("Ingresa solo números");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Actividad1IMC().setVisible(true);
        });
    }
}
