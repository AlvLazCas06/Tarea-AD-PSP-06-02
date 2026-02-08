package com.salesianos.dam.home.dto;

public record QueryViviendaDTO(
        String ciudad,
        String provincia,
        Double precioMin,
        Double precioMax,
        Integer metrosMin,
        Integer metrosMax,
        Integer habitacionesMin,
        Integer banosMin,
        String tipo,
        String estado,
        Boolean ascensor,
        Boolean terraza,
        Boolean garaje,
        Boolean soloDisponibles
) {
}
