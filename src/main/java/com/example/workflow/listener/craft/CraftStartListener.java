package com.example.workflow.listener.craft;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.ExecutionListener;
import org.springframework.stereotype.Service;

@Service
public class CraftStartListener implements ExecutionListener {

    @Override
    public void notify(DelegateExecution delegateExecution) throws Exception {
        System.out.println("工序任务流程开始");
        int loopNumber = delegateExecution.getVariable("loop_number") == null ? 0 : (Integer) delegateExecution.getVariable("loop_number");
        loopNumber++;
        delegateExecution.setVariable("craft_out", 0);
        delegateExecution.setVariable("need_work_check", 0);
        delegateExecution.setVariable("craft_check_type", 2);
        if (loopNumber == 3) {
            delegateExecution.setVariable("craft_confirm_user", "wangwu");
            delegateExecution.setVariable("need_work_check", 1);
            delegateExecution.setVariable("last_craft", 1);
            delegateExecution.setVariable("loop_number", loopNumber);
        } else {
            if (loopNumber == 2) {
                delegateExecution.setVariable("craft_out", 1);
            }
            delegateExecution.setVariable("craft_confirm_user", "lisi");
            delegateExecution.setVariable("last_craft", 0);
            delegateExecution.setVariable("loop_number", loopNumber);
        }
    }
}