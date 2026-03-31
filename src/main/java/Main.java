import javax.swing.JOptionPane;

import modelo.triangulo;

public class Main {

    public static void main(String[] args) {
        
        triangulo x = new triangulo();

        x.setBase(Double.parseDouble(JOptionPane.showInputDialog("Digite a base do triângulo")));
        x.setAltura(Double.parseDouble(JOptionPane.showInputDialog("Digite a algurado triângulo")));
        
        JOptionPane.showMessageDialog(null, "A área é igual a = " + x.getArea());

    }
}
