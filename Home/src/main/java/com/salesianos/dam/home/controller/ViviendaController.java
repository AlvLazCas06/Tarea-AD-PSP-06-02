package com.salesianos.dam.home.controller;

import com.salesianos.dam.home.dto.QueryViviendaDTO;
import com.salesianos.dam.home.dto.ViviendaCreateRequest;
import com.salesianos.dam.home.dto.ViviendaResponse;
import com.salesianos.dam.home.service.ViviendaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/viviendas")
@RequiredArgsConstructor
public class ViviendaController {

    private final ViviendaService viviendaService;

    @GetMapping
    public Page<ViviendaResponse> getAll(
            @PageableDefault(sort = "fechaPublicacion", direction = Sort.Direction.DESC) Pageable pageable,
            @RequestParam(required = false) String ciudad,
            @RequestParam(required = false) String provincia,
            @RequestParam(required = false) Double precioMin,
            @RequestParam(required = false) Double precioMax,
            @RequestParam(required = false) Integer metrosMin,
            @RequestParam(required = false) Integer metrosMax,
            @RequestParam(required = false) Integer habitacionesMin,
            @RequestParam(required = false) Integer banosMin,
            @RequestParam(required = false) String tipo,
            @RequestParam(required = false) String estado,
            @RequestParam(required = false) Boolean ascensor,
            @RequestParam(required = false) Boolean terraza,
            @RequestParam(required = false) Boolean garaje,
            @RequestParam(required = false) Boolean soloDisponibles
    ) {
        return viviendaService.getAll(pageable, new QueryViviendaDTO(ciudad, provincia, precioMin, precioMax, metrosMin, metrosMax, habitacionesMin, banosMin, tipo, estado, ascensor, terraza, garaje, soloDisponibles))
                .map(ViviendaResponse::of);
    }

    @PostMapping
    private ResponseEntity<ViviendaResponse> saveVivienda(@Valid @RequestBody ViviendaCreateRequest cmd) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ViviendaResponse.of(viviendaService.save(cmd)));
    }

}
