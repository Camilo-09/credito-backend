package com.fya.creditos.dto;

import java.math.BigDecimal;

public class CreateCreditoRequest {
    private String nombreCliente;
    private String idCliente;
    private BigDecimal valorCredito;
    private BigDecimal tasaInteres;
    private Integer plazoMeses;
    private String commercial;

    // Getters y Setters
    public String getNombreCliente() { return nombreCliente; }
    public void setNombreCliente(String nombreCliente) { this.nombreCliente = nombreCliente; }

    public String getIdCliente() { return idCliente; }
    public void setIdCliente(String idCliente) { this.idCliente = idCliente; }

    public BigDecimal getValorCredito() { return valorCredito; }
    public void setValorCredito(BigDecimal valorCredito) { this.valorCredito = valorCredito; }

    public BigDecimal getTasaInteres() { return tasaInteres; }
    public void setTasaInteres(BigDecimal tasaInteres) { this.tasaInteres = tasaInteres; }

    public Integer getPlazoMeses() { return plazoMeses; }
    public void setPlazoMeses(Integer plazoMeses) { this.plazoMeses = plazoMeses; }

    public String getCommercial() { return commercial; }
    public void setCommercial(String commercial) { this.commercial = commercial; }
}
