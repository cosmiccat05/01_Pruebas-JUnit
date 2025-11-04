package com.pruebasUnitarias;

public class Main {
    public static void main(String[] args) {
        Servicio agua = new Servicio("Agua", 80.0);
        Servicio luz = new Servicio("Luz", 120.0);

        System.out.println("Servicio: " + agua.getNombre() + " - Monto: " + agua.getMonto());
        System.out.println("Servicio: " + luz.getNombre() + " - Monto: " + luz.getMonto());

        boolean pagoAgua = PagoServicio.realizarPago(agua, 80.0);
        boolean pagoLuz = PagoServicio.realizarPago(luz, 100.0);

        System.out.println("Pago Agua exitoso: " + pagoAgua);
        System.out.println("Pago Luz exitoso: " + pagoLuz);
        System.out.println("Servicios pagados: " + PagoServicio.obtenerPagosRealizados());
    }
}