package com.fya.creditos.services;

import com.fya.creditos.entities.Credito;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import lombok.RequiredArgsConstructor;
import java.util.Locale;
import org.springframework.beans.factory.annotation.Value;
import lombok.extern.slf4j.Slf4j;
import java.text.NumberFormat;
import java.time.format.DateTimeFormatter;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmailService {

   private final JavaMailSender mailSender;
    
    @Value("${app.email.to}")
    private String emailTo;
    
    @Value("${app.email.from}")
    private String emailFrom;
    
    @Async
    public void sendCreditoRegisteredEmailAsync(Credito credito) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(emailFrom);
            message.setTo(emailTo);
            message.setSubject("Nuevo Crédito Registrado - " + credito.getNombreCliente());
            message.setText(buildEmailContent(credito));
            
            mailSender.send(message);
            log.info("Email enviado exitosamente para el crédito ID: {}", credito.getId());
            
        } catch (Exception e) {
            log.error("Error al enviar email para el crédito ID: {}", credito.getId(), e);
            // No lanzamos excepción para no afectar el registro del crédito
        }
    }
    
    private String buildEmailContent(Credito credito) {
        NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(new Locale("es", "CO"));
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        
        return String.format("""
            ====================================
            NUEVO CRÉDITO REGISTRADO
            ====================================
            
            Nombre del Cliente: %s
            Valor del Crédito: %s
            Nombre del Comercial: %s
            Fecha de Registro: %s
            
            ====================================
            Sistema de Gestión de Créditos
            Fya Social Capital SAS
            ====================================
            """,
            credito.getNombreCliente(),
            currencyFormat.format(credito.getValorCredito()),
            credito.getCommercial(),
            credito.getCreatedAt().format(dateFormatter)
        );
    }
}



