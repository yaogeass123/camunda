package com.example.workflow.listener;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.DelegateTask;
import org.camunda.bpm.engine.delegate.ExecutionListener;
import org.camunda.bpm.engine.delegate.TaskListener;
import org.springframework.stereotype.Service;

@Service
public class DefectiveProductJudgeEndListener implements TaskListener {

    @Override
    public void notify(DelegateTask delegateTask) {
        System.out.println("不合格品处理选择");
        delegateTask.setVariable("deal_type", 1);
    }
}