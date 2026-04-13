package com.cupk.jianli.controller;

import com.cupk.jianli.model.PersonalInfo;
import com.cupk.jianli.model.Project;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Arrays;
import java.util.List;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(Model model) {
        // 个人信息配置 - 在这里修改您的真实信息
        PersonalInfo personalInfo = new PersonalInfo();
        personalInfo.setName("曲俊羽");
        personalInfo.setTitle("数据科学与大数据技术");
        personalInfo.setEmail("1398469404@qq.com");
        personalInfo.setPhone("+86 198-2475-9799");
        personalInfo.setLocation("新疆 克拉玛依市");
        personalInfo.setGithub("https://github.com/qujunyu");
        personalInfo.setLinkedin("https://linkedin.com/in/zhangsan");
        personalInfo.setSummary("热爱编程,专注于数据库开发,拥有一定前后端开发经验。善于解决复杂问题,追求代码质量和用户体验。");
        personalInfo.setSkills(Arrays.asList(
                "Java", "Spring Boot", "MySQL", "Lombok", "Vue.js",
                "JavaScript", "MyBatis-Plus", "Git", "Maven"
        ));

        // 项目经历配置 - 在这里修改您的真实项目
        List<Project> projects = Arrays.asList(
                new Project(
                        "智援心光-社会爱心救助平台",
                        "2025.06 - 2025.07",
                        "项目负责人兼后端负责人",
                        "一个连接求助者、志愿者与捐赠者的社会爱心救助平台，支持救助项目展示、求助申请、志愿者管理、捐赠记录及留言反馈等功能。",
                        Arrays.asList("Spring Boot 3.5.3", "MyBatis-Plus 3.5.12", "MySQL", "Lombok", "Maven"),
                        Arrays.asList(
                                "独立完成平台11张核心数据表的设计与实现（用户表、求助表、志愿者表、捐赠表、留言表、榜样信息表等），定义主外键及表间关联关系，保障数据一致性与扩展性",
                                "使用 MyBatis-Plus 结合 MySQL 构建高效数据持久层，实现用户登录注册、求助提交、志愿者申请、捐赠记录等全业务流程的CRUD支持",
                                "配合后端团队完成接口调试与前后端数据联调，确保数据交互的准确性与稳定性",
                                "编写数据库字段说明文档，提升团队协作效率，成功支撑平台上线运行"
                        )
                ),
                new Project(
                        "智能任务管理系统",
                        "2023.06 - 2023.12",
                        "全栈开发",
                        "一款团队协作工具,支持任务分配、进度跟踪、实时通知等功能,提高团队工作效率。",
                        Arrays.asList("Vue.js", "Node.js", "MongoDB", "WebSocket", "Express"),
                        Arrays.asList(
                                "使用Vue.js构建响应式前端界面,实现拖拽式任务管理",
                                "开发RESTful API接口,实现任务的CRUD操作和权限控制",
                                "集成WebSocket实现实时消息推送和协作编辑功能",
                                "设计数据可视化看板,直观展示项目进度和团队绩效"
                        )
                ),
                new Project(
                        "数据分析平台",
                        "2023.01 - 2023.05",
                        "后端开发",
                        "企业级数据分析平台,支持多数据源接入、数据清洗、可视化报表生成等功能。",
                        Arrays.asList("Python", "Spring Boot", "PostgreSQL", "ECharts", "Pandas"),
                        Arrays.asList(
                                "开发数据采集模块,支持CSV、Excel、API等多种数据源导入",
                                "实现数据清洗和转换引擎,提供灵活的数据处理规则配置",
                                "集成ECharts实现丰富的数据可视化图表",
                                "优化大数据量查询性能,实现分页和异步加载机制"
                        )
                )
        );

        model.addAttribute("personalInfo", personalInfo);
        model.addAttribute("projects", projects);

        return "index";
    }
}