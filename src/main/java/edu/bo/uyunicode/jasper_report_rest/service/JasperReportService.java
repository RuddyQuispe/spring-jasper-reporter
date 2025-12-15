package edu.bo.uyunicode.jasper_report_rest.service;

import edu.bo.uyunicode.jasper_report_rest.dto.ValeInfoDto;

import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.export.JRPdfExporter;
import net.sf.jasperreports.engine.util.JRLoader;
import net.sf.jasperreports.export.SimpleExporterInput;
import net.sf.jasperreports.export.SimpleOutputStreamExporterOutput;
import net.sf.jasperreports.export.SimplePdfExporterConfiguration;
import org.springframework.stereotype.Service;

import java.io.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Service
public class JasperReportService {

    public void generateReport(Integer cantVales) throws IOException, JRException {
        List<ValeInfoDto> models = this.generateFields(cantVales);
//        Lectura de reporte-jasper general
        File jasperFile = new File("/home/ruddy/dev/jasper-report-rest/src/main/resources/report-vale.jasper");
//        JRFileVirtualizer virtualizer = new JRFileVirtualizer(1000, "/tmp");

        try {
            JasperReport jasperReportListadoVale = (JasperReport) JRLoader.loadObject(jasperFile);
            JRDataSource dataSource = new JRBeanCollectionDataSource(models);

            Map<String, Object> parameters = new HashMap<>();
//            parameters.put(JRParameter.REPORT_VIRTUALIZER, virtualizer);
            parameters.put(JRParameter.IS_IGNORE_PAGINATION, Boolean.FALSE);
//            parameters.put(JRParameter.REPORT_VIRTUALIZER, virtualizer);

            JasperPrint jasperPrintReporte = JasperFillManager.fillReport(jasperReportListadoVale, parameters, dataSource);
            // Exportar con compresión PDF
            JRPdfExporter exporter = new JRPdfExporter();
            exporter.setExporterInput(new SimpleExporterInput(jasperPrintReporte));
            exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(
                    "/home/ruddy/dev/jasper-report-rest/src/main/resources/reporte.pdf"));

            SimplePdfExporterConfiguration config = new SimplePdfExporterConfiguration();
            config.setCompressed(true);
            config.setCreatingBatchModeBookmarks(true);
            exporter.setConfiguration(config);

            exporter.exportReport();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
//            virtualizer.cleanup();
        }
    }

    private List<ValeInfoDto> generateFields(Integer cantVales) {
        List<ValeInfoDto> list = new ArrayList<>();
        for (int i = 0; i < cantVales; i++) {
            list.add(new ValeInfoDto(
                    "Juan Carlos Alberto Contreras Villegas",
                    i % 2 == 0,
                    LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")),
                    new BigDecimal(100),
                    "1234567890123456",
                    "BOLIVIANOS",
                    "Bs.",
                    "Tecnologia de negocios Tesabiz",
                    "CIEN 0/00",
                    "xsacd43543static1cdcString11readFileAsString(String00pathConfig)11throws1IOException",
                    LocalDateTime.now().format(DateTimeFormatter.ofPattern("d 'de' MMMM 'de' yyyy", new Locale("es", "ES")))));
        }
        return list;
    }

    public static String readFileAsString(String pathConfig) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(pathConfig))) {
            StringBuilder fileData = new StringBuilder();
            char[] buf = new char[1024];
            int numRead = 0;
            while ((numRead = reader.read(buf)) != -1) {
                String readData = String.valueOf(buf, 0, numRead);
                fileData.append(readData);
            }
            return fileData.toString();
        } catch (Exception e) {
            throw new IOException("ERROR AL LEER EL ARCHIVO EN RUTA:" + pathConfig);
        }
    }
}
