/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author Miguel
 */
public class Figura {
    protected String nombre;

    public Figura(String nombre) {
        this.nombre = nombre;
    }

    public double calcularArea() {
        System.out.println("Calculando area genérica...");
        return 0.0;
    }

    public void mover(double dx, double dy) {
        System.out.println(nombre + " movida genericamente.");
    }

    public void mostrarInfo() {
        System.out.println("Soy una figura llamada " + nombre);
    }

    @Override
    public String toString() {
        return "Figura: " + nombre;
    }
}

