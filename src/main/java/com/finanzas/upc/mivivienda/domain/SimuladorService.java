package com.finanzas.upc.mivivienda.domain;

import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class SimuladorService {

    public List<Cuota> generarCronograma(double monto, double tasaAnual, int meses) {
        double tasaMensual = Math.pow(1 + tasaAnual, 1.0 / 12) - 1;
        double cuota = monto * (tasaMensual * Math.pow(1 + tasaMensual, meses))
                / (Math.pow(1 + tasaMensual, meses) - 1);

        List<Cuota> cronograma = new ArrayList<>();
        double saldo = monto;

        for (int i = 1; i <= meses; i++) {
            double interes = saldo * tasaMensual;
            double amortizacion = cuota - interes;
            saldo -= amortizacion;
            cronograma.add(new Cuota(i, amortizacion, interes, saldo, cuota));
        }

        return cronograma;
    }
}
