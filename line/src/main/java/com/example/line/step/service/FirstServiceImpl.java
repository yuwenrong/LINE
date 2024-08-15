package com.example.line.step.service;

import com.example.line.step.MyContext;
import org.springframework.stereotype.Service;

@Service
public class FirstServiceImpl implements FirstService{

    public void execute(MyContext context)
    {
        System.out.println("FirstServiceImpl execute");
    }
}
