package com.salesianos.dam.home.dto;

import com.salesianos.dam.home.model.Vivienda;

import java.time.LocalDate;

public record ViviendaResponse(
        Long id,
        String titulo,
        String ciudad,
        String provincia,
        Double precio,
        Integer metrosCuadrados,
        Integer habitaciones,
        Integer banos,
        String tipo,
        String estado,
        boolean disponible,
        LocalDate fechaPublicacion
) {

    public static ViviendaResponse of(Vivienda vivienda) {
        return new ViviendaResponse(
                vivienda.getId(),
                vivienda.getTitulo(),
                vivienda.getCiudad(),
                vivienda.getProvincia(),
                vivienda.getPrecio(),
                vivienda.getMetrosCuadrados(),
                vivienda.getHabitaciones(),
                vivienda.getBanos(),
                vivienda.getTipo().name().toLowerCase(),
                vivienda.getEstado().name().toLowerCase(),
                vivienda.getDisponible(),
                vivienda.getFechaPublicacion()
        );
    }

}
