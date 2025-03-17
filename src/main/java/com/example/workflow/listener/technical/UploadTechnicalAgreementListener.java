package com.example.workflow.listener.technical;

import org.camunda.bpm.engine.delegate.DelegateTask;
import org.camunda.bpm.engine.delegate.TaskListener;
import org.springframework.stereotype.Service;

@Service
public class UploadTechnicalAgreementListener implements TaskListener {

    @Override
    public void notify(DelegateTask delegateTask) {
        System.out.println("上传技术协议完成");
    }
}
