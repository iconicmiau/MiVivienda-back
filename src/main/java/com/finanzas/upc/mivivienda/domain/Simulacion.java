package com.finanzas.upc.mivivienda.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Simulacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double monto;
    private double tasa;
    private int meses;
    private String moneda;
    private String tipoTasa; //nominal o efectiva
    private String periodoGracia; //total o parcial
    private double bono;
}