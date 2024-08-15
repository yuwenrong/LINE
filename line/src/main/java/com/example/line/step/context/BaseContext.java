package com.example.line.step.context;

import com.example.line.step.StageProcessedResultEnum;
import lombok.Data;

import java.util.Map;

@Data
public class BaseContext {


    private String bizId;

    private String userId;

    private String message;

    /**
     * 扩展信息
     */
    private Map<String, String> extInfo;

    /**
     * 处理结果
     */
    private StageProcessedResultEnum result;

}
