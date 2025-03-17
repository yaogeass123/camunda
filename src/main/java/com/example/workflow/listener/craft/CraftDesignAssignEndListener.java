package com.example.workflow.listener.craft;

import org.camunda.bpm.engine.delegate.DelegateTask;
import org.camunda.bpm.engine.delegate.TaskListener;
import org.springframework.stereotype.Service;

@Service
public class CraftDesignAssignEndListener implements TaskListener {

    @Override
    public void notify(DelegateTask delegateTask) {
        System.out.println("任务分配结束");
        delegateTask.setVariable("craft_design_user", "wangwu");
        delegateTask.setVariable("need_craft_design", 1);
    }
}
