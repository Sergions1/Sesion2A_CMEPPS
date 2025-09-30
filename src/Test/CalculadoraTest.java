package Test;

import Clases.*;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class CalculadoraTest {

	private final Calculadora calculadora = new Calculadora();
	
	@Test
	void testSuma() {
		int resultado = calculadora.suma(2, 2);
		assertEquals(4, resultado);
	}
	
	@Test
	void testResta() {
		assertEquals(2, calculadora.resta(4, 2));
	}
	
	@Test
	void testMultiplica() {
		assertEquals(8, calculadora.multiplica(4, 2));
	}
	
	@Test
	void testDivideB0() {
		assertEquals(-1, calculadora.divide(2, 0));
	}
	
	@Test
	void testDivide() {
		assertEquals(2, calculadora.divide(4, 2));
	}

}
