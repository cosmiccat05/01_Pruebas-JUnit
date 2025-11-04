package com.pruebasUnitarias;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PagoServicioTest {

    private Servicio agua;
    private Servicio luz;

    @BeforeEach
    void setUp(){
        agua = new Servicio("Agua", 80.0);
        luz = new Servicio("Luz", 120.0);
        PagoServicio.limpiarPagos();
    }

    //Prueba 1: Pago exitoso con montos iguales
    @Test
    void pagoExitosoConMontoIgual(){
        boolean resultado = PagoServicio.realizarPago(agua, 80.0);
        assertTrue(resultado);
    }

    //Prueba 2: Pago fallido con monto menor
    @Test
    void pagoFallidoConMontoMenor(){
        boolean resultado = PagoServicio.realizarPago(luz, 100.0);
        assertFalse(resultado);
    }

    //Prueba 3: Lista incluye servicio pagado
    @Test
    void listaIncluyeServicioPagado(){
        PagoServicio.realizarPago(agua, 80.0);
        assertTrue(PagoServicio.obtenerPagosRealizados().contains("Agua"));
    }

    //Prueba 4: Lista vacia si no hay pagos
    @Test
    void listaVaciaSiNoHayPagos(){
        assertTrue(PagoServicio.obtenerPagosRealizados().isEmpty());
    }
}