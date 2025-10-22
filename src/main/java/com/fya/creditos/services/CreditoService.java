package com.fya.creditos.services;

import com.fya.creditos.entities.Credito;
import com.fya.creditos.dto.CreateCreditoRequest;
import com.fya.creditos.repositories.CreditoRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CreditoService {
    private final CreditoRepository creditoRepository;
    private final EmailService emailService;

    public CreditoService(CreditoRepository creditoRepository, EmailService emailService) {
        this.creditoRepository = creditoRepository;
        this.emailService = emailService;
    }

    @Transactional
    public Credito createCredito(CreateCreditoRequest req) {
        Credito c = new Credito();
        c.setNombreCliente(req.getNombreCliente());
        c.setIdCliente(req.getIdCliente());
        c.setValorCredito(req.getValorCredito());
        c.setTasaInteres(req.getTasaInteres());
        c.setPlazoMeses(req.getPlazoMeses());
        c.setCommercial(req.getCommercial());

        Credito saved = creditoRepository.save(c);
        emailService.sendCreditoRegisteredEmailAsync(saved);
        return saved;
    }

    public Page<Credito> searchCreditos(String qNombre, String qId, String qCommercial, Pageable pageable) {
        if (qNombre != null && !qNombre.isBlank()) {
            return creditoRepository.findByNombreClienteContainingIgnoreCase(qNombre, pageable);
        }
        if (qId != null && !qId.isBlank()) {
            return creditoRepository.findByIdClienteContainingIgnoreCase(qId, pageable);
        }
        if (qCommercial != null && !qCommercial.isBlank()) {
            return creditoRepository.findByCommercialContainingIgnoreCase(qCommercial, pageable);
        }
        return creditoRepository.findAll(pageable);
    }
}
