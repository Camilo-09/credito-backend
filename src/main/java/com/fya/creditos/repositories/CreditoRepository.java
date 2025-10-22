package com.fya.creditos.repositories;

import com.fya.creditos.entities.Credito;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CreditoRepository extends JpaRepository<Credito, Long> {
    Page<Credito> findByNombreClienteContainingIgnoreCase(String nombreCliente, Pageable pageable);
    Page<Credito> findByIdClienteContainingIgnoreCase(String idCliente, Pageable pageable);
    Page<Credito> findByCommercialContainingIgnoreCase(String commercial, Pageable pageable);
}
