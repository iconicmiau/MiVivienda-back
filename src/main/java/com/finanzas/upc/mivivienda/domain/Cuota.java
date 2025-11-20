package com.finanzas.upc.mivivienda.domain;

import lombok.*;

@Getter @Setter @AllArgsConstructor @NoArgsConstructor
public class Cuota {
    private int periodo;
    private double amortizacion;
    private double interes;
    private double saldoFinal;
    private double cuotaMensual;
}