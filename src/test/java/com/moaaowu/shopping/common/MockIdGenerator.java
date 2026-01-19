package com.moaaowu.shopping.common;

import org.springframework.stereotype.Component;

import java.util.concurrent.atomic.AtomicLong;

@Component
public class MockIdGenerator implements IdGenerator {

    private final AtomicLong counter;
    
    public MockIdGenerator() {
        this.counter = new AtomicLong(1L);
    }

    public long nextId() {
        return counter.getAndIncrement();
    }

}