package com.example.workflow.service.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("TEST")
public class Test {

    private String name;

    private String value;
}
