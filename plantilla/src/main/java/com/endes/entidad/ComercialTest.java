package com.endes.entidad;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ComercialTest {
	Comercial comercial;
	@BeforeEach
	void setUp() throws Exception {
		comercial = new Comercial("12345678A", "Eva", "Corrales", 1000.0, 2000.0);
	}

	// Test para comprobar el método getVentas
	@Test
	void testGetVentas() {
		assertEquals(2000.0, comercial.getVentas());
	}
	
	// Test para comprobar el método setVentas con un valor válido
	@Test
	void testSetVentas() {
		comercial.setVentas(3000.0);
		assertEquals(3000.0, comercial.getVentas());
	}
	
	// Test para comprobar que setVentas lanza una excepción al recibir un valor negativo
	@Test
	void testSetVentasNegativas() {
		Exception e = assertThrows(IllegalArgumentException.class, () -> comercial.setVentas(-100.0));
		assertEquals("Las ventas no pueden ser negativas", e.getMessage());
	}
	
	// Test para comprobar el método calcularExtra
	@Test
	void testCalcularExtra() {
		double esperado = 2000.0*0.10;
		assertEquals(esperado, comercial.calcularExtra());
	}
	
	// Test para comprobar el método getSueldo
	@Test
	void testGetSueldo() {
		double esperado = 1000.0 + 2000.0*0.10;
		assertEquals(esperado, comercial.getSueldo());
		
		comercial.setVentas(3000.0);
		esperado = 1000.0 + 3000.0*0.10;
		assertEquals(esperado, comercial.getSueldo());
		
		comercial.setVentas(4000.0);
		esperado = 1000.0 + 4000.0*0.10;
		assertEquals(esperado, comercial.getSueldo());
	}

}
