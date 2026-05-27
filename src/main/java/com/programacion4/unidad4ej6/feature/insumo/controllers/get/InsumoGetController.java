package com.programacion4.unidad4ej6.feature.insumo.controllers.get;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.programacion4.unidad4ej6.feature.insumo.models.Insumo;
import com.programacion4.unidad4ej6.feature.insumo.services.interfaces.domain.IInsumoGetService;

@RestController
@RequestMapping("/insumos")
public class InsumoGetController {

    private final IInsumoGetService getService;

    public InsumoGetController(IInsumoGetService getService) {
        this.getService = getService;
    }

    @GetMapping
    public ResponseEntity<List<Insumo>> getAll() {
        long start = System.nanoTime();

        List<Insumo> insumos = getService.getAll();

        long duration = System.nanoTime() - start;
        long micros = duration / 1000;

        System.out.println("⏱️ GET /insumos - " + micros + " µs");

        return ResponseEntity.ok()
                .header("X-Response-Time-Microseconds", String.valueOf(micros))
                .body(insumos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Insumo> getById(@PathVariable Long id) {
        long start = System.nanoTime();

        Insumo insumo = getService.getById(id);

        long duration = System.nanoTime() - start;
        long micros = duration / 1000;

        System.out.println("⏱️ GET /insumos/" + id + " - " + micros + " µs");

        return ResponseEntity.ok()
                .header("X-Response-Time-Microseconds", String.valueOf(micros))
                .body(insumo);
    }
}
