package com.example.line.step;

public class Test {

    public static void main(String[] args) {
        MyContext context = new MyContext();

        MyPipelineFactory myPipelineFactory = new MyPipelineFactory();


        myPipelineFactory.execute(context, "first");


    }
}
