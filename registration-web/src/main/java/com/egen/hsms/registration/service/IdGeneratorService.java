package com.egen.hsms.registration.service;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class IdGeneratorService {

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public IdGeneratorService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public String getAppointmentId() {
        LocalDate currentDate = LocalDate.now();
        Integer appointmentNo = getTotalAppointmentByYearAndMonth(currentDate.getYear(), currentDate.getMonthValue()) + 1;
        return new StringBuilder()
                .append("R01")
                .append(currentDate.toString().substring(2, 4))
                .append(StringUtils.leftPad(String.valueOf(currentDate.getMonthValue()), 2, "0"))
                .append(" ")
                .append(StringUtils.leftPad(String.valueOf(appointmentNo),6,"0"))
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
        //Why not use calendar date
        String pdate = date.substring(8, 10); // Last two digit of year
        String month = date.substring(6, 7); // two digit of month
        String day = date.substring(9, 10); // two digit of day
        return new StringBuilder()
                .append("01")//later this one should be id of patient hospital
                .append("-")
                .append(pdate)
                .append("-")
                .append(id).toString();

    }

}
