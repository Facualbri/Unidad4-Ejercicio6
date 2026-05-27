package com.programacion4.unidad4ej6.feature.insumo.services.impl.domain;

import java.util.List;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import com.programacion4.unidad4ej6.feature.insumo.models.Insumo;
import com.programacion4.unidad4ej6.feature.insumo.repositories.IInsumoRepository;
import com.programacion4.unidad4ej6.feature.insumo.services.interfaces.domain.IInsumoGetService;

@Service
public class InsumoGetServiceImpl implements IInsumoGetService {

    private final IInsumoRepository insumoRepository;

    public InsumoGetServiceImpl(IInsumoRepository insumoRepository) {
        this.insumoRepository = insumoRepository;
    }

    @Override
    @Cacheable(value = "insumos", key = "'all'")
    public List<Insumo> getAll() {
        List<Insumo> insumos = (List<Insumo>) insumoRepository.findAll();
        System.out.println("🔴 CARGANDO LISTA DESDE BD - " + insumos.size() + " insumos");
        return insumos;
    }

    @Override
    @Cacheable(value = "insumos", key = "#id")
    public Insumo getById(Long id) {
        Insumo insumo = insumoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Insumo no encontrado con id: " + id));
        System.out.println("🔴 CARGANDO INSUMO DESDE BD - id: " + id);
        return insumo;
    }
}
