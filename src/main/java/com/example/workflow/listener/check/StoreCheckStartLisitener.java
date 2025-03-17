package com.example.workflow.listener.check;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.ExecutionListener;
import org.springframework.stereotype.Service;

@Service
public class StoreCheckStartLisitener  implements ExecutionListener {

    @Override
    public void notify(DelegateExecution delegateExecution) throws Exception {
        System.out.println("开始入库检查");
        System.out.println("子流程开始:" + delegateExecution.getProcessInstance().getId());
        System.out.println("父流程开始:" + delegateExecution.getSuperExecution().getProcessInstanceId());
    }
}