package co.egen.somch.registration.service.common;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.util.JRLoader;
import org.springframework.stereotype.Service;
import org.springframework.util.ResourceUtils;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;

@Service
@Slf4j
@RequiredArgsConstructor
public class ReportService {
   
    public byte[] generateByteV2(String jasperBuildFileLocation, Map<String, Object> params)
        throws JRException, IOException {
        String reportFilePath = ResourceUtils.getFile(
            "classpath:reports/" + jasperBuildFileLocation + ".jasper").getAbsolutePath();
        /*JasperReport jasperReport = JasperCompileManager.compileReport(reportFilePath);*/
        JasperReport jasperReport = (JasperReport) JRLoader.loadObjectFromFile(reportFilePath);
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, new JREmptyDataSource());
        
        return JasperExportManager.exportReportToPdf(jasperPrint);
    }
    
    public byte[] generateByte(String jasperBuildFileLocation, Map<String, Object> params){
        try {
            InputStream reportFile = this.getClass().getResourceAsStream(jasperBuildFileLocation);
            JREmptyDataSource dataSource = new JREmptyDataSource();
            JasperReport jasperReport = JasperCompileManager.compileReport(reportFile);
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, dataSource);
            //JasperExportManager.exportReportToPdfFile(jasperPrint, "D:/test.pdf");
            return JasperExportManager.exportReportToPdf(jasperPrint);
        }catch (JRException e) {
            e.printStackTrace();
            throw new RuntimeException("generating pdf error");
        }
    }
    
    
}
