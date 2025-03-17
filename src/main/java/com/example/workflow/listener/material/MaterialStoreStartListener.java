package com.example.workflow.listener.material;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.ExecutionListener;
import org.springframework.stereotype.Service;

@Service
public class MaterialStoreStartListener implements ExecutionListener {

    @Override
    public void notify(DelegateExecution delegateExecution) throws Exception {
        System.out.println("原材料采购入库流程开始");
        System.out.println("子流程开始:" + delegateExecution.getProcessInstance().getId());
        System.out.println("父流程开始:" + delegateExecution.getSuperExecution().getProcessInstanceId());
        delegateExecution.setVariable("need_check", 0);
        delegateExecution.setVariable("confirm_user", "wangwu");
    }
}