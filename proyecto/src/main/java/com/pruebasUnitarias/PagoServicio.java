package com.pruebasUnitarias;

import java.util.ArrayList;
import java.util.List;

public class PagoServicio {
    private static List<String> pagosRealizados = new ArrayList<>();

    public static boolean realizarPago(Servicio servicio, double montoPagado){
        if (servicio == null){
            throw new IllegalArgumentException("El servicio no puede ser nulo.");
        }
        if (montoPagado == servicio.getMonto()){
            pagosRealizados.add(servicio.getNombre());
            return true;
        }
        return false;
    }

    public static List<String> obtenerPagosRealizados(){
        return pagosRealizados;
    }

    public static void limpiarPagos() {
        pagosRealizados.clear();
    }
}