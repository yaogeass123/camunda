package com.example.workflow.service.BPMN;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Service;

@Service
public class WorkOrderStoreService implements JavaDelegate {
    @Override
    public void execute(DelegateExecution delegateExecution) throws Exception {
        System.out.println("外协入库流程");
        delegateExecution.setVariable("confirm_user", "lisi");
    }
}