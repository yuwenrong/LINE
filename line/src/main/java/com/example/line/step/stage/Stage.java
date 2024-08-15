package com.example.line.step.stage;

import com.example.line.step.context.BaseContext;

public interface Stage <T extends BaseContext>{

    T execute(T context);
}
