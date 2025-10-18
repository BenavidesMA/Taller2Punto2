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
public class RectanguloTest {
    
   @Test
    public void testCalcularArea() {
        Rectangulo r = new Rectangulo(0, 0, 4, 3);
        assertEquals(12.0, r.calcularArea(), 0.001);
    }

    @Test
    public void testContienePuntoDentro() {
        Rectangulo r = new Rectangulo(0, 0, 4, 3);
        assertTrue(r.contienePunto(2, 2));
    }
}
