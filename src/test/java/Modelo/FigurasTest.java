/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package Modelo;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Miguel
 */
public class FigurasTest {
    
   
    @Test
    public void testAreaTotalGestor() {
        Figuras gestor = new Figuras();
        gestor.agregarFigura(new Rectangulo(0, 0, 4, 3));
        gestor.agregarFigura(new Cuadrado(5));

        assertEquals(37.0, gestor.calcularAreaTotal(), 0.001);
    }

    @Test
    public void testMovimientoRectangulo() {
        Rectangulo r = new Rectangulo(0, 0, 4, 3);
        r.mover(2, 0);
        assertEquals(12.0, r.calcularArea(), 0.001);
    }
    
}
