package com.example.workflow.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.workflow.service.entity.Test;
import com.example.workflow.service.mapper.TestTableMapper;

import jakarta.annotation.Resource;
import org.camunda.bpm.engine.HistoryService;
import org.camunda.bpm.engine.RepositoryService;
import org.camunda.bpm.engine.RuntimeService;
import org.camunda.bpm.engine.TaskService;
import org.camunda.bpm.engine.history.HistoricTaskInstance;
import org.camunda.bpm.engine.repository.Deployment;
import org.camunda.bpm.engine.runtime.ProcessInstance;
import org.camunda.bpm.engine.task.Task;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * camunda流程
 */
@RestController
@RequestMapping("/flow")
public class FlowController {
    @Autowired
    private RepositoryService repositoryService;
    @Autowired
    private RuntimeService runtimeService;
    @Autowired
    private TaskService taskService;
    @Autowired
    private HistoryService historyService;

    @Resource
    private TestTableMapper testTableMapper;

    @RequestMapping("/testt")
    public String testa() {
        List<Test> list = testTableMapper.selectList(new QueryWrapper<>());
        return list.get(0).getName();
    }


    @RequestMapping("/deployTest")
    public String deployTest(@RequestParam("file") Integer file) {
        Deployment dm = null;

        dm = repositoryService.createDeployment()
                .name("test")                        //定义部署文件的名称
                .addClasspathResource("bpmn/test.bpmn") //绑定需要部署的流程文件
                .deploy();

        return dm == null ? "illegal" : dm.getName() + "|" + dm.getId();
    }

    /**
     * 启动流程
     */
    @RequestMapping("/startFlowTest")
    public String startFlowTest() {
        //定义map集合，存储相关流程的变量信息
        Map<String, Object> map = new HashMap<>();
        map.put("worker", "zs");

        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey("test","TEST0001", map);

        //返回流程实例id
        return processInstance.getId();
    }

    @GetMapping("/completeTaskTest")
    public void completeTaskTest(@RequestParam("taskId") String taskId, @RequestParam("key") String key) {
        //获取任务 可根据流程实例id或者taskid，对应表[ACT_RU_TASK]
        //  ■任务执行完后将清除[ACT_RU_TASK]表中对应的task数据
        Task task = taskService.createTaskQuery()
                .processInstanceBusinessKey(key)
//                .processInstanceId(processId)
//                .taskId(taskId)
                .singleResult();

        //判断任务是否存在
        if (task != null) {
            System.out.println("==================");
            //完成任务   参数:taskID
            taskService.complete(task.getId());
        }
    }


    /**
     * 部署流程
     *
     * @return
     */
    @RequestMapping("/deploy")
    public String deploy(@RequestParam("file") Integer file) {
        Deployment dm = null;
        int t = file.intValue();
        switch (t) {
            case 1:
                dm = repositoryService.createDeployment()
                        .name("运单流程")                        //定义部署文件的名称
                        .addClasspathResource("bpmn/workOrder.bpmn") //绑定需要部署的流程文件
                        .deploy();
                break;
            case 2:
                dm = repositoryService.createDeployment()
                        .name("工艺设计流程")                        //定义部署文件的名称
                        .addClasspathResource("bpmn/craftDesignProgress.bpmn") //绑定需要部署的流程文件
                        .deploy();
                break;
            case 3:
                dm = repositoryService.createDeployment()
                        .name("质检任务流程")                        //定义部署文件的名称
                        .addClasspathResource("bpmn/checkProcess.bpmn") //绑定需要部署的流程文件
                        .deploy();
                break;
            case 4:
                dm = repositoryService.createDeployment()
                        .name("工序作业流程")                        //定义部署文件的名称
                        .addClasspathResource("bpmn/craftWorkProcess.bpmn") //绑定需要部署的流程文件
                        .deploy();
                break;
            case 5:
                dm = repositoryService.createDeployment()
                        .name("不合格品判断流程")                        //定义部署文件的名称
                        .addClasspathResource("bpmn/defectiveProduct.bpmn") //绑定需要部署的流程文件
                        .deploy();
                break;
            case 6:
                dm = repositoryService.createDeployment()
                        .name("原料入库流程")                        //定义部署文件的名称
                        .addClasspathResource("bpmn/materialStore.bpmn") //绑定需要部署的流程文件
                        .deploy();
                break;
            case 7:
                dm = repositoryService.createDeployment()
                        .name("外协流程")                        //定义部署文件的名称
                        .addClasspathResource("bpmn/outProcess.bpmn") //绑定需要部署的流程文件
                        .deploy();
                break;
            case 8:
                dm = repositoryService.createDeployment()
                        .name("入库检查")                        //定义部署文件的名称
                        .addClasspathResource("bpmn/storeCheck.bpmn") //绑定需要部署的流程文件
                        .deploy();
                break;
            case 9:
                dm = repositoryService.createDeployment()
                        .name("技术协议设计")                        //定义部署文件的名称
                        .addClasspathResource("bpmn/uploadTechnicalAgreement.bpmn") //绑定需要部署的流程文件
                        .deploy();
                break;
        }
        return dm == null ? "illegal" : dm.getName() + "|" + dm.getId();
    }

    @RequestMapping("/message")
    public void messageCatch(@RequestParam("topic") String topic, @RequestParam("process_id") String processId) {
        runtimeService.createMessageCorrelation(topic)
                .processInstanceId(processId)
                .correlate();
        System.out.println("尝试广播");
    }

    /**
     * 启动流程
     */
    @RequestMapping("/startFlow")
    public String startFlow(@RequestParam("order_type") Integer orderType) {
        //定义map集合，存储相关流程的变量信息
        Map<String, Object> map = new HashMap<>();
        map.put("order_type", orderType);
        map.put("plan_user", "zhangsan");
        map.put("craft_design_user", "wangwu");
        map.put("need_craft_design", (Integer) 1);
        //启动流程
        //  启动流程可以根据id或者key，其中id是唯一的它由3部分组成(流程定义的key:版本号:自动生成的id)
        //    id例=>   Process_awb:3:d9afa57b-dfbb-11ef-818c-4e5f7046682e
        //    key例=>  Process_awb  ■key对应的流程定义不唯一，同一个key的流程定义可以有多个版本。
        //  流程启动时可指定key和对应的版本 例=>runtimeService.startProcessInstanceByKey("Process_awb","3");
        //  流程启动时也可只指定key，此时默认启动该key的最新版本 例=>runtimeService.startProcessInstanceByKey("Process_awb");
        //  根据id启动流程 例=>runtimeService.startProcessInstanceById("Process_awb:3:d9afa57b-dfbb-11ef-818c-4e5f7046682e");
        //  以上指的id和key及版本存储在表[ACT_RE_PROCDEF]  另外，此处的key是在流程设计器中的[流程ID]
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey("process_work_order", map);

        //返回流程实例id
        return processInstance.getId();
    }

    @GetMapping("/completeTask")
    public void completeTask(@RequestParam("processId") String processId) {
        //获取任务 可根据流程实例id或者taskid，对应表[ACT_RU_TASK]
        //  ■任务执行完后将清除[ACT_RU_TASK]表中对应的task数据
        Task task = taskService.createTaskQuery()
                .processInstanceId(processId)
//                .taskId(processId)
                .singleResult();

        //判断任务是否存在
        if (task != null) {
            System.out.println("==================");
            //完成任务   参数:taskID
            taskService.complete(task.getId());
        }
    }

    /**
     * 查询任务(代办)
     * <p>
     * 流程定义ID:processDefinition =>流程部署时产生的ID，一个流程部署多次每次都会产生一个ID
     * 流程实例ID:processInstance   =>启动流程实例时产生的实例ID
     *
     * @return
     */
    @RequestMapping("/queryTaskByHandle")
    public String queryTaskByHandle(@RequestParam("user") String user) {
        List<Task> list = taskService.createTaskQuery()
                .taskAssignee(user)
                .list();
        StringBuilder sb = new StringBuilder();
        for (Task task : list) {
            sb.append("id:").append(task.getId()).append(" ").append(task.getExecutionId()).append(" ").append(task.getProcessInstanceId()).append("\n");
        }
        return sb.toString();
    }

    /**
     * 查询已完成任务
     * [ACT_HI_TASKINST]
     */
    @RequestMapping("/queryTaskByHistory")
    public String queryTaskByHistory(@RequestParam("user") String user) {
        List<HistoricTaskInstance> list = historyService.createHistoricTaskInstanceQuery()
                .taskAssignee(user)
                .finished()
                .list();
        StringBuilder sb = new StringBuilder();
        for (HistoricTaskInstance task : list) {
            sb.append("id:").append(task.getId()).append(" ").append(task.getExecutionId()).append(" ").append(task.getProcessInstanceId()).append("\n");
        }
        return sb.toString();
    }
}