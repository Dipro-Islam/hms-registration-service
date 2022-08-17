package co.egen.somch.registration.service.common;

import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.registration.enums.ReportResourceEnum;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Service
@RequiredArgsConstructor
public class ReportResourceService {

    private Function<String, InputStream> functionInputStream = this.getClass()::getResourceAsStream;
    private Map<ReportResourceEnum, BufferedImage> cashResource = new HashMap<>();

    @PostConstruct
    public void loadAllResource() {
        try {
            cashResource.put(ReportResourceEnum.SOMCH_LOGO, ImageIO.read(functionInputStream.apply("/reports/images/somch_logo.png")));
            cashResource.put(ReportResourceEnum.SOMCH_LOGO_SM, ImageIO.read(functionInputStream.apply("/reports/images/somch_logo_sm.png")));
            cashResource.put(ReportResourceEnum.E_GENERATION_LOGO, ImageIO.read(functionInputStream.apply("/reports/images/eGeneration.png")));
            cashResource.put(ReportResourceEnum.MARS_LOGO, ImageIO.read(functionInputStream.apply("/reports/images/mars.png")));
            cashResource.put(ReportResourceEnum.FRONT_IMAGE, ImageIO.read(functionInputStream.apply("/reports/images/health-card-front.png")));
            cashResource.put(ReportResourceEnum.BACK_IMAGE, ImageIO.read(functionInputStream.apply("/reports/images/health-card-back.png")));
            cashResource.put(ReportResourceEnum.BCC_LOGO, ImageIO.read(functionInputStream.apply("/reports/images/bcc-logo.png")));
            cashResource.put(ReportResourceEnum.SUST_LOGO, ImageIO.read(functionInputStream.apply("/reports/images/sust-logo.png")));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public BufferedImage getResource(ReportResourceEnum resourceEnum) {
        return cashResource.get(resourceEnum);
    }

    public String getIssueDate() {
        return DateUtility.getStringFromDateTime(LocalDateTime.now(), "dd MMM yyyy hh:mm a");
    }




}
