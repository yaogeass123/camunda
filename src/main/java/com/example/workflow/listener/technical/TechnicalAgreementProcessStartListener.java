package com.example.workflow.listener.technical;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.ExecutionListener;
import org.springframework.stereotype.Service;

@Service
public class TechnicalAgreementProcessStartListener implements ExecutionListener {
    @Override
    public void notify(DelegateExecution delegateExecution) throws Exception {
        System.out.println("技术协议流程开始");
        System.out.println("子流程开始:" + delegateExecution.getProcessInstance().getId());
        System.out.println("父流程开始:" + delegateExecution.getSuperExecution().getProcessInstanceId());
        delegateExecution.setVariable("delegate_user", "lisi");
    }
}
