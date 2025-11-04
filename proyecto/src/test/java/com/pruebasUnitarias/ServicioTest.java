package com.pruebasUnitarias;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ServicioTest {

    private Servicio servicio;

    @BeforeEach
    void setUp(){
        servicio = new Servicio("Agua", 80.0);
    }

    //Prueba 1: Crear servicio válido
    @Test
    void crearServicioValido(){
        assertEquals("Agua", servicio.getNombre());
        assertEquals(80.0, servicio.getMonto());
    }

    //Prueba 2: Monto inválido lanza excepción
    @Test
    void montoInvalidoExcepcion(){
        assertThrows(IllegalArgumentException.class, () -> new Servicio("Luz", 0.0));
    }

    //Prueba 3: Aplicar penalidad valida (Penalidad del 10%)
    @Test
    void testAplicarPenalidad(){
        servicio.aplicarPenalidad(10);
        assertEquals(88.0, servicio.getMonto(), 0.001);
    }

    //Prueba 4: Penalidad fuera de rango lanza excepción
    @Test
    void testPenalidadFueraDeRango(){
        assertThrows(IllegalArgumentException.class, () -> servicio.aplicarPenalidad(-5)); //menor a 0
        assertThrows(IllegalArgumentException.class, () -> servicio.aplicarPenalidad(150)); //mayor a 100
    }

    //Prueba 5: Monto no negativo tras penalidad
    @Test
    void testmontoNoNegativoTrasPenalidad(){
        servicio.aplicarPenalidad(50);
        assertTrue(servicio.getMonto() > 0);
    }

    //Prueba 6: Nombre del servicio no debe ser nulo
    @Test
    void testNombreServicioNoNulo() {
        assertThrows(IllegalArgumentException.class, () -> new Servicio(null, 100));
    }
}
