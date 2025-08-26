package calculadora1.pkg1;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;

// Esta clase implementa ActionListener para "escuchar" los clics de los botones.
public class Calculadora11 implements ActionListener {

    private CalculadoraUI ui; // Variable para mantener una referencia a la ventana
    private double primerNumero;
    private String operador;
    private boolean esNuevoNumero = true;

    // El constructor es lo primero que se ejecuta.
    public Calculadora11() {
        ui = new CalculadoraUI(); // Crea la ventana visual
        agregarActionListeners(); // Conecta los botones a la lógica
        ui.setVisible(true);      // Muestra la ventana
    }

    // Este método conecta todos los botones al mismo "oyente" de eventos (esta misma clase).
    private void agregarActionListeners() {
        ui.btnClear.addActionListener(this);
        ui.btnRaiz.addActionListener(this);
        ui.btnCuadrado.addActionListener(this);
        ui.btnDividir.addActionListener(this);
        ui.btnSiete.addActionListener(this);
        ui.btnOcho.addActionListener(this);
        ui.btnNueve.addActionListener(this);
        ui.btnMultiplicar.addActionListener(this);
        ui.btnCuatro.addActionListener(this);
        ui.btnCinco.addActionListener(this);
        ui.btnSeis.addActionListener(this);
        ui.btnResta.addActionListener(this);
        ui.btnUno.addActionListener(this);
        ui.btnDos.addActionListener(this);
        ui.btnTres.addActionListener(this);
        ui.btnSuma.addActionListener(this);
        ui.btnSigno.addActionListener(this);
        ui.btnCero.addActionListener(this);
        ui.btnPunto.addActionListener(this);
        ui.btnIgual.addActionListener(this);
    }

    // Este es el método central que se ejecuta CADA VEZ que se hace clic en CUALQUIER botón.
    @Override
    public void actionPerformed(ActionEvent e) {
        String comando = e.getActionCommand(); // Obtiene el texto del botón presionado (ej: "7", "+")

        switch (comando) {
            // Lógica para los números y el punto
            case "0": case "1": case "2": case "3": case "4":
            case "5": case "6": case "7": case "8": case "9": case ".":
                if (esNuevoNumero) {
                    ui.displayField.setText(comando);
                    esNuevoNumero = false;
                } else {
                    // Evita múltiples puntos decimales
                    if (comando.equals(".") && ui.displayField.getText().contains(".")) {
                        return;
                    }
                    ui.displayField.setText(ui.displayField.getText() + comando);
                }
                break;
            // Lógica para los operadores aritméticos
            case "+": case "-": case "*": case "/":
                this.operador = comando;
                this.primerNumero = Double.parseDouble(ui.displayField.getText());
                this.esNuevoNumero = true;
                break;
            // Lógica para las funciones
            case "C":
                ui.displayField.setText("0");
                esNuevoNumero = true;
                operador = "";
                break;
            case "=":
                if (operador == null || operador.isEmpty()) return;
                double segundoNumero = Double.parseDouble(ui.displayField.getText());
                double resultado = 0;
                switch (this.operador) {
                    case "+": resultado = this.primerNumero + segundoNumero; break;
                    case "-": resultado = this.primerNumero - segundoNumero; break;
                    case "*": resultado = this.primerNumero * segundoNumero; break;
                    case "/": 
                        if (segundoNumero != 0) {
                            resultado = this.primerNumero / segundoNumero;
                        } else {
                            ui.displayField.setText("Error");
                            esNuevoNumero = true;
                            return;
                        }
                        break;
                }
                ui.displayField.setText(String.valueOf(resultado));
                esNuevoNumero = true;
                break;
            case "√":
                double numRaiz = Double.parseDouble(ui.displayField.getText());
                ui.displayField.setText(String.valueOf(Math.sqrt(numRaiz)));
                esNuevoNumero = true;
                break;
            case "x²":
                double numCuadrado = Double.parseDouble(ui.displayField.getText());
                ui.displayField.setText(String.valueOf(Math.pow(numCuadrado, 2)));
                esNuevoNumero = true;
                break;
            case "+/-":
                double numSigno = Double.parseDouble(ui.displayField.getText());
                ui.displayField.setText(String.valueOf(numSigno * -1));
                break;
        }
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Esta línea inicia todo el programa.
        new Calculadora11();
    }
}
