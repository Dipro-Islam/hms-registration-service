package com.egen.hsms.registration.service;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.egen.hsms.common.dto.IDPrefix;

import java.time.LocalDate;

@Service
public class IdGeneratorService {

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public IdGeneratorService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public String getAppointmentId(long id) {
        LocalDate currentDate = LocalDate.now();
        //Integer appointmentNo = getTotalAppointmentByYearAndMonth(currentDate.getYear(), currentDate.getMonthValue()) + 1;
        return new StringBuilder()
                .append(IDPrefix.APPOINTMENT.getValue())
                .append("001")//TODO get from DB or current user later
                .append(currentDate.toString().substring(2, 4))
                .append(StringUtils.leftPad(String.valueOf(currentDate.getMonthValue()), 2, "0"))
                .append(StringUtils.leftPad(String.valueOf(id),6,"0"))
                .toString();
    }

    public Integer getTotalAppointmentByYearAndMonth(Integer year, Integer month) {
        synchronized (this) {
            String sql = "select count(*) totalCount from ram_patappoint ap\n" +
                    "where EXTRACT(YEAR FROM ap.patapp_date) = ?\n" +
                    "  and EXTRACT(MONTH FROM ap.patapp_date) = ?";
            return jdbcTemplate.queryForList(sql, new Object[]{year, month}).stream()
                    .map(o -> Integer.parseInt(o.get("totalCount").toString()))
                    .findFirst().get();
        }
    }


    public String getNewRegistrationNumber(String date, Long id) {
        String pdate = date.replaceAll("\\/", ""); // Last two digit of year
        return new StringBuilder()
                .append(IDPrefix.REGISTRATION.getValue())
                .append("001")//TODO get from DB or current user later
                .append(pdate)
                .append(id).toString();

    }

}
