package com.utilidad;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;

import org.junit.jupiter.api.Test;

class UtilidadesMatematicasTest {
	
	int numeroPar;
    int numeroImpar;
    int numeroPrimo;
    int numeroCompuesto;
    
    @BeforeEach
    public void setUp() {
        numeroPar = 8;
        numeroImpar = 7;
        numeroPrimo = 13;
        numeroCompuesto = 20;
    }
    

	@Test
	void testEsPar() {
		assertTrue(UtilidadesMatematicas.esPar(numeroPar));
        assertFalse(UtilidadesMatematicas.esPar(numeroImpar));
	}

	@Test
    void testObtenerFactorialValido() {
        assertEquals(1, UtilidadesMatematicas.obtenerFactorial(0));
        assertEquals(120, UtilidadesMatematicas.obtenerFactorial(5));
    }
	
	 void testObtenerFactorialInvalido() {
	        assertThrows(IllegalArgumentException.class, () -> UtilidadesMatematicas.obtenerFactorial(-3));
	    }

	@Test
	void testEsPrimo() {
		   assertTrue(UtilidadesMatematicas.esPrimo(numeroPrimo));
	       assertFalse(UtilidadesMatematicas.esPrimo(numeroCompuesto));
	       assertFalse(UtilidadesMatematicas.esPrimo(1));
	       assertFalse(UtilidadesMatematicas.esPrimo(0));
	}

	@Test
	void testObtenerMCDValido() {
		assertEquals(6, UtilidadesMatematicas.obtenerMCD(54, 24));
        assertEquals(1, UtilidadesMatematicas.obtenerMCD(8, 15));
	}
	
	 @Test
	    void testObtenerMCDInvalido() {
	        assertThrows(IllegalArgumentException.class, () -> UtilidadesMatematicas.obtenerMCD(-4, 10));
	    }

}
