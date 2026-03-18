package com.duoc.order_service.util;

import org.springframework.stereotype.Component;

import java.util.concurrent.atomic.AtomicLong;

@Component
public class OrderIdGenerator {

    private final AtomicLong sequence = new AtomicLong(1000);

    public Long nextId(){
        return sequence.incrementAndGet();
    }


}
