package edu.bo.uyunicode.jasper_report_rest.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ValeInfoDto {
    private String beneficiario;
    private Boolean retenerFactura;
    private String fechaVigencia;
    private BigDecimal importeTotal;
    private String identificadorVale;
    private String monedaDescripcion;
    private String monedaAbreviado;
    private String empresa;
    private String importeLiteral;
    private String hashCode;
    private String fechaEmision;

}
