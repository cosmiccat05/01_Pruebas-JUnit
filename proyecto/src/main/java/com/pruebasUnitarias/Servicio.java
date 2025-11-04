package com.pruebasUnitarias;

public class Servicio {
    private String nombre;
    private double monto;

    public Servicio(String nombre, double monto){
        if (nombre == null || nombre.isBlank()){
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        if (monto <= 0){
            throw new IllegalArgumentException("El monto debe ser mayor que 0");
        }
        this.nombre = nombre;
        this.monto = monto;
    }

    public String getNombre(){
        return nombre;
    }

    public double getMonto(){
        return monto;
    }

    public void aplicarPenalidad(double penalidad){
        if (penalidad < 0 || penalidad > 100) {
            throw new IllegalArgumentException("La penalidad debe estar entre 0 y 100.");
        }
        monto += monto * (penalidad / 100.0);
    }
}