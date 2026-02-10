package com.salesianos.dam.home.dto;

import com.salesianos.dam.home.model.EstadoVivienda;
import com.salesianos.dam.home.model.TipoVivienda;
import com.salesianos.dam.home.model.Vivienda;
import com.salesianos.dam.home.validation.annotation.MetresMax;
import com.salesianos.dam.home.validation.annotation.PriceMax;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ViviendaCreateRequest(
        @NotBlank
        @Size(max = 120)
        String titulo,
        @Size(max = 2000)
        String descripcion,
        @NotBlank
        @Size(max = 80)
        String ciudad,
        @NotBlank
        @Size(max = 80)
        String provincia,
        @NotNull
        @Min(0)
        @PriceMax(precioMax = 1_000_000)
        Double precio,
        @NotNull
        @Min(1)
        @MetresMax(metrosCuadradosMax = 1_000)
        Integer metrosCuadrados,
        @NotNull
        @Min(0)
        Integer habitaciones,
        @NotNull
        @Min(0)
        Integer banos,
        @NotNull
        TipoVivienda tipo,
        @NotNull
        EstadoVivienda estado,
        @NotNull
        Boolean ascensor,
        @NotNull
        Boolean terraza,
        @NotNull
        Boolean garaje,
        @NotNull
        Boolean disponible
) {

    public Vivienda toEntity() {
        return Vivienda.builder()
                .titulo(titulo)
                .descripcion(descripcion)
                .ciudad(ciudad)
                .provincia(provincia)
                .precio(precio)
                .metrosCuadrados(metrosCuadrados)
                .habitaciones(habitaciones)
                .banos(banos)
                .tipo(tipo)
                .estado(estado)
                .ascensor(ascensor)
                .terraza(terraza)
                .garaje(garaje)
                .disponible(disponible)
                .build();
    }

}
