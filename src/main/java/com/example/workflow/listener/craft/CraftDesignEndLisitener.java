package com.example.workflow.listener.craft;

import org.camunda.bpm.engine.delegate.DelegateTask;
import org.camunda.bpm.engine.delegate.TaskListener;
import org.springframework.stereotype.Service;

@Service
public class CraftDesignEndLisitener implements TaskListener {

    @Override
    public void notify(DelegateTask delegateTask) {
        System.out.println("工艺设计结束");
        delegateTask.setVariable("craft_number", 3);
        delegateTask.setVariable("craft_check_user", "wangwu");
    }
}
