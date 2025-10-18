/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Vista;
import Modelo.Rectangulo;
import Modelo.Cuadrado;
import Modelo.Figuras;
import javax.swing.JOptionPane;
/**
 *
 * @author Miguel
 */
public class Taller2Punto2 {

    public static void main(String[] args) {
        System.out.println("Figuras");
        Figuras gestor = new Figuras();

        Rectangulo r = new Rectangulo(0, 0, 4, 3);
        Cuadrado c = new Cuadrado(5);

        gestor.agregarFigura(r);
        gestor.agregarFigura(c);
        
        r.mover(2, 0);
        r.cambiarEscala(1.5);

        JOptionPane.showMessageDialog(null, "\n--- Figuras registradas ---\n"
                + gestor.mostrarFiguras()
                + "\nArea total: " + gestor.calcularAreaTotal() + "\n"
                + "\nDespues de escalar la posicion respectiva: " + r + "\n"
                + "El punto (3,2) esta dentro? " + "(" + r.contienePunto(3, 2) + ")" + "\n"
                + "\n" + "PD: " + c.mostrarMensaje()
        );
        
    }
    }

