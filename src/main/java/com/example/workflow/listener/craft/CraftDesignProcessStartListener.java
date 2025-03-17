package com.example.workflow.listener.craft;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.ExecutionListener;
import org.springframework.stereotype.Component;

@Component
public class CraftDesignProcessStartListener implements ExecutionListener {

    @Override
    public void notify(DelegateExecution delegateExecution) throws Exception {
        System.out.println("开始工艺设计流程");
        System.out.println("子流程开始:" + delegateExecution.getProcessInstance().getId());
        System.out.println("父流程开始:" + delegateExecution.getSuperExecution().getProcessInstanceId());
        delegateExecution.setVariable("craft_design_user", "wangwu");
    }
}