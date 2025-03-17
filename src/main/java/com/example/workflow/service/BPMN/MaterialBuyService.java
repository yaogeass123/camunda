package com.example.workflow.service.BPMN;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Service;

@Service
public class MaterialBuyService  implements JavaDelegate {
    @Override
    public void execute(DelegateExecution delegateExecution) throws Exception {
        System.out.println("原料采购");
        System.out.println(delegateExecution.getProcessInstanceId());
    }
}