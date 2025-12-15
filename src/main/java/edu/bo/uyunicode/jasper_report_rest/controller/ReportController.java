package edu.bo.uyunicode.jasper_report_rest.controller;

import edu.bo.uyunicode.jasper_report_rest.service.JasperReportService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@Slf4j
@RestController
@RequestMapping("/report")
@RequiredArgsConstructor
public class ReportController {

    private final JasperReportService jasperReportService;

    @GetMapping(path = "/{maxVales}")
    public ResponseEntity<?> generateReport(@PathVariable("maxVales") Integer maxVales) throws Exception {
        log.info("Request Generando reporte {}", LocalDateTime.now());
        this.jasperReportService.generateReport(maxVales);
        log.info("Response Generando reporte {}", LocalDateTime.now());
        return ResponseEntity.ok().build();
    }
}
