package edu.bo.uyunicode.jasper_report_rest;

import net.sf.jasperreports.engine.JasperCompileManager;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.nio.file.Files;
import java.nio.file.Path;

@SpringBootTest
class JasperReportRestApplicationTests {

    @Test
    void precompileJasperValeImage() {
        try {
            Path compiledReport = Path.of("/home/ruddy/dev/jasper-report-rest/src/main/resources/report-vale.jasper");
            if (Files.exists(compiledReport))
                Files.delete(compiledReport);
            JasperCompileManager.compileReportToFile(
                    "/home/ruddy/dev/jasper-report-rest/src/main/resources/report-vale.jrxml",
                    "/home/ruddy/dev/jasper-report-rest/src/main/resources/report-vale.jasper"
            );
        } catch (Exception e) {
            Assertions.fail(e.getMessage());
        }
    }


}
