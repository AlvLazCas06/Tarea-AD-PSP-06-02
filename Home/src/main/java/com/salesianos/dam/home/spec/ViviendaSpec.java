package com.salesianos.dam.home.spec;

import com.salesianos.dam.home.model.Vivienda;
import org.springframework.data.jpa.domain.PredicateSpecification;

public interface ViviendaSpec {

    static PredicateSpecification<Vivienda> specCiudad(String ciudad) {
        return (from, cb) ->
                ciudad == null ? null : cb.like(cb.lower(from.get("ciudad")), "%" + ciudad.toLowerCase() + "%");
    }

    static PredicateSpecification<Vivienda> specProvincia(String provincia) {
        return (from, cb) ->
                provincia == null ? null : cb.like(cb.lower(from.get("ciudad")), provincia.toLowerCase());
    }

    static PredicateSpecification<Vivienda> specPrecio(Double minPrice, Double maxPrice) {
        return (from, cb) -> {
            Double min = minPrice == null ? 0.0 : minPrice;
            Double max = maxPrice == null ? Double.POSITIVE_INFINITY : maxPrice;
            return max.isInfinite()
                    ? null
                    : cb.between(from.get("precio"), min, max);
        };
    }

    static PredicateSpecification<Vivienda> specMetros(Integer metrosMin, Integer metrosMax) {
        return (from, cb) ->
                metrosMin == null || metrosMax == null ? null : cb.between(from.get("metrosCuadrados"), metrosMin, metrosMax);
    }

    static PredicateSpecification<Vivienda> specHab(Integer minHabitaciones) {
        return (from, cb) ->
                minHabitaciones == null ? null : cb.greaterThanOrEqualTo(from.get("habitaciones"), minHabitaciones);
    }

    static PredicateSpecification<Vivienda> specBanos(Integer minBanos) {
        return (from, cb) ->
                minBanos == null ? null : cb.greaterThanOrEqualTo(from.get("habitaciones"), minBanos);
    }

    static PredicateSpecification<Vivienda> specTipo(String tipo) {
        return (from, cb) ->
                tipo == null ? null : cb.like(cb.lower(from.get("tipo")), tipo.toLowerCase());
    }

    static PredicateSpecification<Vivienda> specEstado(String estado) {
        return (from, cb) ->
                estado == null ? null : cb.like(cb.lower(from.get("estado")), estado.toLowerCase());
    }

    static PredicateSpecification<Vivienda> specAscensor(Boolean ascensor) {
        return (from, cb) ->
                ascensor == null ? null : cb.equal(from.get("ascensor"), ascensor);
    }

    static PredicateSpecification<Vivienda> specTerraza(Boolean terraza) {
        return (from, cb) ->
                terraza == null ? null : cb.equal(from.get("terraza"), terraza);
    }

    static PredicateSpecification<Vivienda> specGaraje(Boolean garaje) {
        return (from, cb) ->
                garaje == null ? null : cb.isTrue(from.get("garaje"));
    }

}
