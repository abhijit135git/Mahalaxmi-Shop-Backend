package com.enterprises.shop.util;

import org.springframework.stereotype.Component;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.atomic.AtomicInteger;

@Component
public class OrderNumberGenerator {

    private final AtomicInteger dailyCounter = new AtomicInteger(0);
    private LocalDate lastDate = LocalDate.now();

    public synchronized String generate() {
        LocalDate today = LocalDate.now();

        if (!today.equals(lastDate)) {
            dailyCounter.set(0);
            lastDate = today;
        }

        int next = dailyCounter.incrementAndGet();
        String date = today.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        String seq = String.format("%06d", next);

        return "ORD-" + date + "-" + seq;
    }
}
