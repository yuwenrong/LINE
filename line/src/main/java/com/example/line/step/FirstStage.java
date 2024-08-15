package com.example.line.step;

import com.example.line.step.service.FirstService;
import com.example.line.step.stage.AbstractStage;
import com.example.line.step.stage.StageConfig;
import lombok.RequiredArgsConstructor;

@StageConfig(name = "FirstStage")
@RequiredArgsConstructor
public class FirstStage extends AbstractStage<MyContext> {

    private final FirstService firstService;
    @Override
    protected MyContext executeBusinessLogic(MyContext context) {

        firstService.execute(context);


        return null;
    }
}
