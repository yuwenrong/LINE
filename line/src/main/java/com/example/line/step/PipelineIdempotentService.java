package com.example.line.step;

import com.example.line.step.option.CacheIdempotentInterface;
import org.springframework.stereotype.Service;

@Service
public class PipelineIdempotentService implements CacheIdempotentInterface {
    @Override
    public boolean existKey(String key) {
        return false;
    }

    @Override
    public boolean set(String key) {
        return false;
    }
}
