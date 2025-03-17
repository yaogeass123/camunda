package com.example.workflow.listener.check;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.ExecutionListener;
import org.springframework.stereotype.Service;

@Service
public class CheckProcessStartListener implements ExecutionListener {

    @Override
    public void notify(DelegateExecution delegateExecution) throws Exception {
        System.out.println("质检子流程开始:" + delegateExecution.getProcessInstance().getId());
        System.out.println("质检父流程开始:" + delegateExecution.getSuperExecution().getProcessInstanceId());
    }
}