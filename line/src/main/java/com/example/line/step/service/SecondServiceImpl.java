package com.example.line.step.service;

import com.example.line.step.MyContext;
import org.springframework.stereotype.Service;

@Service
public class SecondServiceImpl implements SecondService{

    public void execute(MyContext context)
    {
        System.out.println("SecondServiceImpl execute");
    }
}
