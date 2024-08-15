package com.example.line.step.option;

import com.example.line.step.context.BaseContext;

public interface Idempotent <T extends BaseContext>{

    String getkey (T context);
}
