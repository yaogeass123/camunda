package com.example.workflow.listener.defective;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.ExecutionListener;
import org.springframework.stereotype.Service;

@Service
public class DefectiveProductProcessStartListener implements ExecutionListener {

    @Override
    public void notify(DelegateExecution delegateExecution) throws Exception {
        System.out.println("不合格品处理流程开始");
        System.out.println("子流程开始:" + delegateExecution.getProcessInstance().getId());
        System.out.println("父流程开始:" + delegateExecution.getSuperExecution().getProcessInstanceId());
        delegateExecution.setVariable("check_user", "wangwu");
    }
}