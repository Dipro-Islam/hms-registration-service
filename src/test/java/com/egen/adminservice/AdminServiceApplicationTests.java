package com.egen.adminservice;

import co.egen.somch.registration.RegistrationServiceApplication;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.junit4.SpringRunner;

import java.time.LocalDate;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;

@RunWith(SpringRunner.class)
@SpringBootTest(classes = RegistrationServiceApplication.class, webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestPropertySource(locations = "classpath:application-local.yml")
class AdminServiceApplicationTests {


    @Test
    public void makeSequence() {
        ConcurrentMap<String, AtomicInteger> _sequence = new ConcurrentHashMap<>();
        LocalDate date = LocalDate.now();
        int monthNo = date.getMonthValue();
        String month;
        if (monthNo < 10) {
            month = "0" + monthNo;
        } else {
            month = "" + monthNo;
        }

        String key = "R" + "01" + date.getYear() + month;
        AtomicInteger chk = new AtomicInteger(0);
        AtomicInteger ai = _sequence.putIfAbsent(key, chk);
        if (ai == null) {
            ai = chk;
        }
        int val = ai.incrementAndGet();
        String fmt = String.format("%06d", val);
        System.out.println(key + fmt);
    }
}
