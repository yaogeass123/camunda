package com.example.workflow.listener.out;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.ExecutionListener;
import org.springframework.stereotype.Service;

@Service
public class OutProcessStartListener implements ExecutionListener {

    @Override
    public void notify(DelegateExecution delegateExecution) throws Exception {
        System.out.println("外协子流程开始:" + delegateExecution.getProcessInstance().getId());
        System.out.println("外协父流程开始:" + delegateExecution.getSuperExecution().getProcessInstanceId());
        delegateExecution.setVariable("need_technical_agreement", 1);
        delegateExecution.setVariable("out_buy_user", "lisi");
        delegateExecution.setVariable("need_store_check", 1);
    }
}