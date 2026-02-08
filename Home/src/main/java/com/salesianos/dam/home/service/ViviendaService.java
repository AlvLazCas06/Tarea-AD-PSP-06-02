package com.salesianos.dam.home.service;

import com.salesianos.dam.home.dto.QueryViviendaDTO;
import com.salesianos.dam.home.dto.ViviendaCreateRequest;
import com.salesianos.dam.home.exception.OutOfRangeException;
import com.salesianos.dam.home.exception.ViviendaNotFoundException;
import com.salesianos.dam.home.model.Vivienda;
import com.salesianos.dam.home.repository.ViviendaRepository;
import com.salesianos.dam.home.spec.ViviendaSpec;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.PredicateSpecification;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ViviendaService {

    private final ViviendaRepository viviendaRepository;

    public Page<Vivienda> getAll(Pageable pageable, QueryViviendaDTO query) {
        Page<Vivienda> viviendas = viviendaRepository.findBy(
                PredicateSpecification.allOf(
                        ViviendaSpec.specCiudad(query.ciudad()),
                        ViviendaSpec.specProvincia(query.provincia()),
                        ViviendaSpec.specPrecio(query.precioMin(), query.precioMax()),
                        ViviendaSpec.specMetros(query.metrosMin(), query.metrosMax()),
                        ViviendaSpec.specHab(query.habitacionesMin()),
                        ViviendaSpec.specBanos(query.banosMin()),
                        ViviendaSpec.specTipo(query.tipo()),
                        ViviendaSpec.specEstado(query.estado()),
                        ViviendaSpec.specAscensor(query.ascensor()),
                        ViviendaSpec.specTerraza(query.terraza()),
                        ViviendaSpec.specGaraje(query.garaje())
                ), q -> q.page(pageable)
        );
        if (viviendas.isEmpty()) {
            throw new ViviendaNotFoundException();
        }
        return viviendas;
    }

    public Vivienda save(ViviendaCreateRequest cmd) {
        Vivienda vivienda = cmd.toEntity();
        if (vivienda.getPrecio() >  1_000_000 || vivienda.getMetrosCuadrados() > 1_000_000)
            throw new OutOfRangeException();
        return viviendaRepository.save(vivienda);
    }

}
