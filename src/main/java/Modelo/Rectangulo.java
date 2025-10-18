/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author Miguel
 */
public class Rectangulo  extends Figura {

    private double x1, y1, x2, y2;

    public Rectangulo(double x1, double y1, double x2, double y2) {
        super("Rectangulo");
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
    }

    @Override
    public double calcularArea() {
        return Math.abs((x2 - x1) * (y2 - y1));
    }

    @Override
    public void mover(double dx, double dy) {
        if (dx != 0 && dy != 0) {
            System.out.println("Solo se puede mover en un sentido a la vez.");
            return;
        }
        x1 += dx; x2 += dx;
        y1 += dy; y2 += dy;
        System.out.println("Rectangulo movido a nueva posicion.");
    }

    public void cambiarEscala(double factor) {
        x2 = x1 + (x2 - x1) * factor;
        y2 = y1 + (y2 - y1) * factor;
    }

    // Sobrecarga
    public void cambiarEscala(double factorX, double factorY) {
        x2 = x1 + (x2 - x1) * factorX;
        y2 = y1 + (y2 - y1) * factorY;
    }

    public boolean contienePunto(double x, double y) {
        double xMin = Math.min(x1, x2);
        double xMax = Math.max(x1, x2);
        double yMin = Math.min(y1, y2);
        double yMax = Math.max(y1, y2);

        return (x >= xMin && x <= xMax && y >= yMin && y <= yMax);
    }

    @Override
    public String toString() {
        return String.format("%s [(%.2f, %.2f), (%.2f, %.2f)] - Area: %.2f",
                nombre, x1, y1, x2, y2, calcularArea());
    }
}

