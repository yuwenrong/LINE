package com.example.line.step.option;

public interface CacheIdempotentInterface {

    boolean existKey(String key);


    boolean set(String key);
}
