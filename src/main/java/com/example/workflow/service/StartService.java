package com.example.workflow.service;

import org.camunda.bpm.engine.RuntimeService;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Service;

@Service
public class StartService implements JavaDelegate {
    @Override
    public void execute(DelegateExecution delegateExecution) throws Exception {
        //处理完成后设置网关变量
        delegateExecution.setVariable("aaa", 1);
        System.out.println("$$$$$$$$$$$$$$$$$完成任务");
    }
}