package com.example.line.step;

public enum StageProcessedResultEnum {

    SUCCESS("SUCCESS"),
    SKIP_ALL("SKIP_ALL"),
    ;

    private String value;

    StageProcessedResultEnum(String value)
    {
        this.value = value;
    }

    public String getValue()
    {
        return value;
    }

    public boolean isSuccess(){
        return this.value.equals(SUCCESS.getValue());
    }
}
