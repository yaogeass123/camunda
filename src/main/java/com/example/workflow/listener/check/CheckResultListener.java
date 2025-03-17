package com.example.workflow.listener.check;

import org.camunda.bpm.engine.delegate.DelegateTask;
import org.camunda.bpm.engine.delegate.TaskListener;
import org.springframework.stereotype.Service;

@Service
public class CheckResultListener implements TaskListener {

    @Override
    public void notify(DelegateTask delegateTask) {
        System.out.println("检测结束");
        delegateTask.setVariable("result", 1);
    }
}
