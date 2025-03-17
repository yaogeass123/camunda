package com.example.workflow.listener.craft;

import org.camunda.bpm.engine.delegate.DelegateTask;
import org.camunda.bpm.engine.delegate.TaskListener;
import org.springframework.stereotype.Service;

@Service
public class CraftDesignApprovalEndListener implements TaskListener {

    @Override
    public void notify(DelegateTask delegateTask) {
        System.out.println("审核发布结束");
        delegateTask.setVariable("craft_approval", 1);
        delegateTask.setVariable("last_craft", 1);
    }
}

