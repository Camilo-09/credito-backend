package com.fya.creditos.controller;

import com.fya.creditos.entities.Credito;
import com.fya.creditos.services.CreditoService;
import com.fya.creditos.dto.CreateCreditoRequest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.util.Arrays;
import java.util.stream.Collectors;

@CrossOrigin(
  origins = "*",
  allowedHeaders = "*",
  methods = {
    RequestMethod.GET,
    RequestMethod.POST,
    RequestMethod.PUT,
    RequestMethod.DELETE,
    RequestMethod.OPTIONS // ✅ importante para las peticiones preflight
  }
)

@RestController
@RequestMapping("/api/creditos")
public class CreditoController {
    private final CreditoService CreditoService;

    public CreditoController(CreditoService CreditoService) {
        this.CreditoService = CreditoService;
    }

    @PostMapping
    public ResponseEntity<Credito> createCredito(@Valid @RequestBody CreateCreditoRequest req) {
        Credito saved = CreditoService.createCredito(req);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping
    public ResponseEntity<Page<Credito>> listaCreditos(
            @RequestParam(required = false) String nombreCliente,
            @RequestParam(required = false) String idCliente,
            @RequestParam(required = false) String commercial,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt,desc") String sort
    ) {
        // Ejemplo: sort = "createdAt,desc"
        String[] sortParams = sort.split(",");
        String sortField = sortParams[0];
        Sort.Direction direction = sortParams.length > 1 && sortParams[1].equalsIgnoreCase("asc")
                ? Sort.Direction.ASC
                : Sort.Direction.DESC;

        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortField));
        Page<Credito> result = CreditoService.searchCreditos(nombreCliente, idCliente, commercial, pageable);
        return ResponseEntity.ok(result);
    }

}
