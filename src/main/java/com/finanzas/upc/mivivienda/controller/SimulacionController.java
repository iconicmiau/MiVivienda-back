package com.finanzas.upc.mivivienda.controller;

import com.finanzas.upc.mivivienda.domain.*;
import com.finanzas.upc.mivivienda.repository.SimulacionRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/simulaciones")
@CrossOrigin(origins = "*")
public class SimulacionController {

    private final SimulacionRepository simulacionRepository;
    private final SimuladorService simuladorService;

    public SimulacionController(SimulacionRepository simulacionRepository,
                                SimuladorService simuladorService) {
        this.simulacionRepository = simulacionRepository;
        this.simuladorService = simuladorService;
    }

    @PostMapping
    public Simulacion crearSimulacion(@RequestBody Simulacion simulacion) {
        return simulacionRepository.save(simulacion);
    }

    @GetMapping
    public List<Simulacion> listarSimulaciones() {
        return simulacionRepository.findAll();
    }

    @GetMapping("/{id}/cronograma")
    public List<Cuota> obtenerCronograma(@PathVariable Long id) {
        Simulacion simulacion = simulacionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Simulación no encontrada"));
        return simuladorService.generarCronograma(
                simulacion.getMonto(),
                simulacion.getTasa(),
                simulacion.getMeses()
        );
    }
}
