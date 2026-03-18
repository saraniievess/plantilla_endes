package com.endes.entidad;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Pruebas unitarias para la clase Plantilla.
 */

class PlantillaTest {
    private Plantilla plantilla;

    @BeforeEach
    @DisplayName("Inicialización de la plantilla de empleados")
    void setUp() {
        plantilla = new Plantilla();
    }

    /**
     * Prueba que verifica que no se puedan contratar empleados con el mismo DNI.
     */
    //@Disabled
    @Test
    @DisplayName("No permite contratar empleados con el mismo DNI")
    void testContratarEmpleado_Duplicado() {
        Empleado tecnico1 = new Tecnico("11111111H", "Alejandro", "Fernández", 1000.0, 1);
        Empleado tecnico2 = new Tecnico("11111111H", "Carlos", "Pérez", 1200.0, 2); // Mismo DNI que el primero

        // Se permite el primer contrato
        assertDoesNotThrow(() -> plantilla.contratarEmpleado(tecnico1));

        // Intentar contratar otro empleado con el mismo DNI debería lanzar una excepción
        Exception ex = assertThrows(IllegalArgumentException.class, () -> plantilla.contratarEmpleado(tecnico2));

        // Verificar el mensaje de la excepción
        assertEquals("El empleado con DNI 11111111H ya está contratado", ex.getMessage());
    }
    
    // Test para comprobar que funciona el método contratarEmpleado con empleados válidos
    @Test
    void testContratarEmpleado() {
		Empleado tecnico1 = new Tecnico("11111111H", "Alejandro", "Fernández", 1000.0, 1);
		Empleado comercial1 = new Comercial("22222222J", "Jerónima", "Jiménez", 800.0, 2000.0);

		assertDoesNotThrow(() -> plantilla.contratarEmpleado(tecnico1));
		assertDoesNotThrow(() -> plantilla.contratarEmpleado(comercial1));
	}
    
    // Test para comprobar que el método getEmpleadosPorNombre devuelve los empleados correctos
    @Test
    void testGetEmpleadosPorNombre() {
    	Empleado tecnico1 = new Tecnico("11111111H", "Alejandro", "Fernández", 1000.0, 1);
    	Empleado comercial1 = new Comercial("22222222J", "Ana", "Fernández", 800.0, 2000.0);
    	
    	plantilla.contratarEmpleado(tecnico1);
    	plantilla.contratarEmpleado(comercial1);
    	
    	// Buscar por nombre "Alejandro"
    	var resultado1 = plantilla.getEmpleadosPorNombre("Alejandro");
    	assertEquals(1, resultado1.size());
    	
    	// Buscar por apellido "Fernández"
    	var resultado2 = plantilla.getEmpleadosPorNombre("Fernández");
    	assertEquals(2, resultado2.size());
    }
}