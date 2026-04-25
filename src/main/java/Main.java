
import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) {
        String entradaMassa = JOptionPane.showInputDialog("Digite seu peso em Kg:");
        int massa = Integer.parseInt(entradaMassa);
        String entradaAltura = JOptionPane.showInputDialog("Digite sua altura:");
        double altura = Double.parseDouble(entradaAltura);
        double imc = massa / (altura * altura);
        JOptionPane.showMessageDialog(null, "Seu IMC é = " + imc);
    }
}
