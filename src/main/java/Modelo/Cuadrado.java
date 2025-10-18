/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author Miguel
 */
public class Cuadrado extends Figura {
    private double lado;

    public Cuadrado(double lado) {
        super("Cuadrado");
        this.lado = lado;
    }

    @Override
    public double calcularArea() {
        return lado * lado;
    }

    public String mostrarMensaje() {
        String mensaje = ("Hola soy un cuadrado, una figura con 4 lados iguales, usada para hacer una demostración más de Herencia :)");
        return mensaje;
    }

    @Override
    public String toString() {
        return String.format("%s [Lado = %.2f] - Area: %.2f", nombre, lado, calcularArea());
    }
}
