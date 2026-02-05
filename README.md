# 智能票务代理系统 (Smart Ticket Agent)

一个基于Spring Boot和AI技术的智能工单管理系统，支持自动分类、智能回复、知识库检索等功能。

## 🚀 主要功能

### 核心功能
- **智能工单管理**: 支持工单创建、分配、状态流转、评价等完整生命周期
- **AI智能处理**: 基于阿里云通义千问的智能分类、自动回复、情感分析
- **知识库系统**: 支持FAQ、文档、解决方案等知识库管理
- **用户权限管理**: 支持管理员、客服、普通用户三种角色
- **文件附件管理**: 支持工单附件上传下载
- **通知系统**: 邮件、短信、站内信通知
- **统计分析**: 工单统计、用户行为分析、AI效果评估

### 技术特性
- **Spring Boot 3.5.5**: 最新版本Spring Boot框架
- **MyBatis-Plus**: 强大的ORM框架
- **Spring Security**: 安全认证和权限控制
- **JWT Token**: 无状态身份验证
- **Redis缓存**: 提升系统性能
- **Swagger文档**: 完整的API文档
- **阿里云AI**: 集成通义千问大模型

## 📋 系统架构

```
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   前端应用      │    │   移动端应用    │    │   第三方系统    │
└─────────────────┘    └─────────────────┘    └─────────────────┘
         │                       │                       │
         └───────────────────────┼───────────────────────┘
                                 │
                    ┌─────────────────┐
                    │   API Gateway   │
                    └─────────────────┘
                                 │
                    ┌─────────────────┐
                    │  Spring Boot    │
                    │   Application   │
                    └─────────────────┘
                                 │
         ┌───────────────────────┼───────────────────────┐
         │                       │                       │
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   MySQL 数据库  │    │   Redis 缓存    │    │   阿里云 AI     │
└─────────────────┘    └─────────────────┘    └─────────────────┘
```

## 🛠️ 技术栈

- **后端框架**: Spring Boot 3.5.5
- **数据库**: MySQL 8.0
- **缓存**: Redis
- **ORM**: MyBatis-Plus 3.5.11
- **安全**: Spring Security + JWT
- **AI服务**: 阿里云通义千问
- **文档**: Swagger/OpenAPI 3
- **构建工具**: Maven
- **Java版本**: JDK 17

## 📦 项目结构

```
src/main/java/cn/wang/boot/smart/
├── common/                 # 通用组件
│   ├── Result.java        # 统一响应结果
│   └── PageResult.java    # 分页结果
├── config/                # 配置类
│   ├── AiConfig.java      # AI配置
│   ├── SecurityConfig.java # 安全配置
│   └── SwaggerConfig.java # API文档配置
├── controller/            # 控制器层
│   ├── TicketController.java      # 工单控制器
│   ├── UserController.java        # 用户控制器
│   ├── FileController.java        # 文件控制器
│   ├── StatisticsController.java  # 统计控制器
│   └── KnowledgeBaseController.java # 知识库控制器
├── dto/                   # 数据传输对象
│   ├── TicketDTO.java     # 工单DTO
│   └── UserDTO.java       # 用户DTO
├── entity/                # 实体类
│   ├── TicketDO.java      # 工单实体
│   ├── UserDO.java        # 用户实体
│   ├── DepartmentDO.java  # 部门实体
│   ├── AttachmentDO.java  # 附件实体
│   └── KnowledgeBaseDO.java # 知识库实体
├── mapper/                # 数据访问层
│   ├── TicketMapper.java  # 工单Mapper
│   ├── UserMapper.java    # 用户Mapper
│   └── ...
├── service/               # 服务层
│   ├── TicketService.java # 工单服务
│   ├── UserService.java   # 用户服务
│   ├── AIService.java     # AI服务
│   ├── FileService.java   # 文件服务
│   ├── NotificationService.java # 通知服务
│   └── StatisticsService.java   # 统计服务
├── util/                  # 工具类
│   └── JwtUtil.java       # JWT工具
└── vo/                    # 视图对象
    ├── TicketVO.java      # 工单VO
    ├── UserVO.java        # 用户VO
    └── AttachmentVO.java  # 附件VO
```

## 🚀 快速开始

### 环境要求

- JDK 17+
- Maven 3.6+
- MySQL 8.0+
- Redis 6.0+

### 安装步骤

1. **克隆项目**
   ```bash
   git clone <repository-url>
   cd SmartTicketAgent
   ```

2. **配置数据库**
   ```bash
   # 创建数据库
   mysql -u root -p
   CREATE DATABASE smart_ticket_agent CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
   
   # 执行初始化脚本
   mysql -u root -p smart_ticket_agent < src/main/resources/sql/init.sql
   ```

3. **配置应用**
   
   修改 `src/main/resources/application.yml` 中的配置：
   ```yaml
   spring:
     datasource:
       url: jdbc:mysql://localhost:3306/smart_ticket_agent?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true&characterEncoding=utf8
       username: your_username
       password: your_password
     ai:
       dashscope:
         api-key: your_dashscope_api_key
     mail:
       host: your_smtp_host
       username: your_email
       password: your_email_password
   ```

4. **启动Redis**
   ```bash
   redis-server
   ```

5. **编译运行**
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

6. **访问应用**
   - 应用地址: http://localhost:8100
   - API文档: http://localhost:8100/swagger-ui.html

## 📚 API文档

### 用户管理
- `POST /api/users/register` - 用户注册
- `POST /api/users/login` - 用户登录
- `GET /api/users/{id}` - 获取用户信息
- `PUT /api/users/{id}` - 更新用户信息

### 工单管理
- `POST /api/tickets` - 创建工单
- `GET /api/tickets` - 分页查询工单
- `GET /api/tickets/{id}` - 获取工单详情
- `PUT /api/tickets/{id}` - 更新工单
- `POST /api/tickets/{id}/assign` - 分配工单
- `POST /api/tickets/{id}/reply` - 添加回复
- `POST /api/tickets/ai-handle` - AI智能处理

### 文件管理
- `POST /api/files/upload` - 上传文件
- `GET /api/files/download/{id}` - 下载文件
- `GET /api/files/ticket/{ticketId}` - 获取工单附件

### 统计分析
- `GET /api/statistics/tickets` - 工单统计
- `GET /api/statistics/users` - 用户统计
- `GET /api/statistics/ai` - AI效果统计

### 知识库管理
- `POST /api/knowledge` - 创建知识库条目
- `GET /api/knowledge` - 分页查询知识库
- `GET /api/knowledge/search` - 搜索知识库

## 🔧 配置说明

### 数据库配置
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/smart_ticket_agent
    username: root
    password: 123456
    driver-class-name: com.mysql.cj.jdbc.Driver
```

### Redis配置
```yaml
spring:
  data:
    redis:
      host: localhost
      port: 6379
      database: 0
```

### AI配置
```yaml
spring:
  ai:
    dashscope:
      api-key: your_dashscope_api_key
```

### 邮件配置
```yaml
spring:
  mail:
    host: smtp.qq.com
    port: 587
    username: your_email@qq.com
    password: your_email_password
```

## 🎯 核心功能详解

### 1. 智能工单处理流程

```mermaid
graph TD
    A[用户提交工单] --> B[AI智能分类]
    B --> C[AI情感分析]
    C --> D[知识库检索]
    D --> E{找到匹配答案?}
    E -->|是| F[AI自动回复]
    E -->|否| G[分配给人工客服]
    F --> H[用户评价]
    G --> I[人工处理]
    I --> H
    H --> J[工单关闭]
```

### 2. AI功能特性

- **智能分类**: 自动识别工单类型（技术问题、账单问题、一般咨询、投诉）
- **优先级分析**: 根据问题内容自动判断紧急程度
- **情感分析**: 识别用户情绪，优先处理负面情绪工单
- **知识库检索**: 基于语义相似度检索相关知识
- **智能回复**: 结合知识库生成专业回复
- **置信度评估**: 评估AI回复的可信度

### 3. 权限管理

- **管理员(ADMIN)**: 系统管理、用户管理、统计分析
- **客服(AGENT)**: 工单处理、知识库管理
- **普通用户(USER)**: 创建工单、查看自己的工单

## 📊 系统监控

### 关键指标
- 工单处理效率
- AI自动解决率
- 用户满意度
- 客服工作量
- 系统响应时间

### 统计报表
- 工单趋势分析
- 部门工单分布
- AI效果评估
- 用户行为分析

## 🔒 安全特性

- JWT Token认证
- 密码加密存储
- 接口权限控制
- 文件上传安全验证
- SQL注入防护
- XSS攻击防护

## 🚀 部署指南

### Docker部署
```bash
# 构建镜像
docker build -t smart-ticket-agent .

# 运行容器
docker run -d -p 8100:8100 \
  -e SPRING_DATASOURCE_URL=jdbc:mysql://mysql:3306/smart_ticket_agent \
  -e SPRING_REDIS_HOST=redis \
  smart-ticket-agent
```

### 生产环境配置
```yaml
spring:
  profiles:
    active: prod
  datasource:
    url: jdbc:mysql://prod-mysql:3306/smart_ticket_agent
    username: ${DB_USERNAME}
    password: ${DB_PASSWORD}
logging:
  level:
    cn.wang.boot.smart: INFO
```

## 🤝 贡献指南

1. Fork 项目
2. 创建特性分支 (`git checkout -b feature/AmazingFeature`)
3. 提交更改 (`git commit -m 'Add some AmazingFeature'`)
4. 推送到分支 (`git push origin feature/AmazingFeature`)
5. 打开 Pull Request

## 📄 许可证

本项目采用 MIT 许可证 - 查看 [LICENSE](LICENSE) 文件了解详情

## 📞 联系方式

- 项目维护者: [Your Name]
- 邮箱: your.email@example.com
- 项目地址: [GitHub Repository URL]

## 🙏 致谢

- Spring Boot 团队
- MyBatis-Plus 团队
- 阿里云AI团队
- 所有贡献者

---

**注意**: 这是一个演示项目，生产环境使用前请进行充分的安全测试和性能优化。
