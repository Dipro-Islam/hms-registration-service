package co.egen.somch.registration.service.common;

import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.util.JRLoader;
import org.springframework.util.ResourceUtils;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;

public class ReportService {

    public static byte[] generateByte(String reportFileName, Map<String, Object> params) throws JRException, IOException {
        String reportFilePath = ResourceUtils.getFile("classpath:reports/" + reportFileName + ".jasper").getAbsolutePath();
        String logoPath = ResourceUtils.getFile("classpath:reports/images/somch_logo.png").getAbsolutePath();
        BufferedImage logo = ImageIO.read(new File(logoPath));
        params.put("logo", logo);
        /*JasperReport jasperReport = JasperCompileManager.compileReport(reportFilePath);*/
        JasperReport jasperReport = (JasperReport) JRLoader.loadObjectFromFile(reportFilePath);
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, new JREmptyDataSource());
        return JasperExportManager.exportReportToPdf(jasperPrint);
    }
}
