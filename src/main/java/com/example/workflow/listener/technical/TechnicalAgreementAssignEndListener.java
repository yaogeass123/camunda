package com.example.workflow.listener.technical;

import org.camunda.bpm.engine.delegate.DelegateTask;
import org.camunda.bpm.engine.delegate.TaskListener;
import org.springframework.stereotype.Service;

@Service
public class TechnicalAgreementAssignEndListener implements TaskListener {

    @Override
    public void notify(DelegateTask delegateTask) {
        System.out.println("任务分配结束");
        delegateTask.setVariable("delegate_user", "wangwu");
        delegateTask.setVariable("need_design", 1);
    }
}