/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.unicauca.figures.domain;

import co.unicauca.figures.domain.Circle;
import co.unicauca.figures.domain.Square;
import co.unicauca.figures.domain.Triangle;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FigureTest {

    @Test
    void testCircleAreaAndPerimeter() {
        Circle c = new Circle(1);
        assertEquals(Math.PI, c.calculateArea(), 0.0001, "Área del círculo incorrecta");
        assertEquals(2 * Math.PI, c.calculatePerimeter(), 0.0001, "Perímetro del círculo incorrecto");
    }

    @Test
    void testCircleWithDecimalRadius() {
        Circle c = new Circle(2.3);
        assertEquals(Math.PI * 2.3 * 2.3, c.calculateArea(), 0.0001);
        assertEquals(2 * Math.PI * 2.3, c.calculatePerimeter(), 0.0001);
    }

    @Test
    void testSquareAreaAndPerimeter() {
        Square s = new Square(4);
        assertEquals(16, s.calculateArea(), 0.0001, "Área del cuadrado incorrecta");
        assertEquals(16, s.calculatePerimeter(), 0.0001, "Perímetro del cuadrado incorrecto");
    }

    @Test
    void testTriangleAreaAndPerimeter() {
        Triangle t = new Triangle(4, 5);
        // Área base*altura / 2
        assertEquals((4 * 5) / 2.0, t.calculateArea(), 0.0001, "Área del triángulo incorrecta");
        
        // Esto depende de cómo hayas definido el perímetro en tu clase Triangle.
        // Aquí asumo que es un triángulo isósceles con lados iguales a los de la altura
        // Ajusta la fórmula según tu implementación real
        double expectedPerimeter = 4 + 2 * Math.sqrt(Math.pow(5, 2) + Math.pow(4 / 2.0, 2));
        assertEquals(expectedPerimeter, t.calculatePerimeter(), 0.0001, "Perímetro del triángulo incorrecto");
    }
}
