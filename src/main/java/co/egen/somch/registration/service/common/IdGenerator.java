package co.egen.somch.registration.service.common;

import java.time.LocalDate;

public class IdGenerator {
    private static long value = 1;
    
    public static String patientRegIdGenerator() {
        LocalDate localDate = LocalDate.now();
        String year = String.valueOf(localDate.getYear()).substring(2, 4);
        String month = localDate.getMonth().getValue() >= 10 ? String.valueOf(localDate.getMonth().getValue())
            : "0" + localDate.getMonth().getValue();
        return "R" + "01" + year + month + "0000" + getSynchronizedNext();
    }
    
    public static synchronized long getSynchronizedNext() {
        return value++;
    }
}
