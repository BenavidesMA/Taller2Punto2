/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;
import java.util.ArrayList;
/**
 *
 * @author Miguel
 */
public class Figuras {
    private ArrayList<Figura> figuras = new ArrayList<>();

    public void agregarFigura(Figura f) {
        figuras.add(f);
        System.out.println(f.getClass().getSimpleName() + " agregado a la coleccion.");
    }

    public String mostrarFiguras() {
    String resultado = "";
    for (Figura f : figuras) {
        resultado += f.toString() + "\n";
    }
    return resultado;
}

    public double calcularAreaTotal() {
        double total = 0;
        for (Figura f : figuras) {
            total += f.calcularArea();
        }
        return total;
    }
}
