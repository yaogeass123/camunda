package com.example.workflow.listener.technical;

import org.camunda.bpm.engine.delegate.DelegateTask;
import org.camunda.bpm.engine.delegate.TaskListener;
import org.springframework.stereotype.Service;

@Service
public class TechnicalAgreementApprovalListener implements TaskListener {

    @Override
    public void notify(DelegateTask delegateTask) {
        System.out.println("审核");
        delegateTask.setVariable("approval", 1);
    }
}
