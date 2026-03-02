# Task Manager Server

基于 Spring Boot 3 的任务管理系统后端服务

## 技术栈

- **Java 17**
- **Spring Boot 3.5.11**
- **Spring Data JPA**
- **MySQL**
- **Lombok**
- **Maven**

## 项目结构

```
task-manager-server/
├── src/main/java/com/jili/taskmanager/
│   ├── common/                    # 公共类
│   │   ├── GlobalExceptionHandler.java   # 全局异常处理
│   │   ├── ResponseResult.java           # 统一响应结果
│   │   └── TaskStatus.java               # 任务状态常量
│   ├── config/                    # 配置类
│   │   └── CorsConfig.java              # 跨域配置
│   ├── controller/                # 控制器层
│   │   ├── AuthController.java           # 认证接口
│   │   ├── CategoryController.java       # 分类管理接口
│   │   ├── StatisticsController.java     # 统计接口
│   │   ├── SystemController.java         # 系统接口
│   │   ├── TaskController.java           # 任务管理接口
│   │   └── UserController.java           # 用户管理接口
│   ├── entity/                    # 实体类
│   │   ├── Category.java                 # 分类实体
│   │   ├── LoginRequest.java             # 登录请求
│   │   ├── Task.java                     # 任务实体
│   │   └── User.java                     # 用户实体
│   ├── repository/                # 数据访问层
│   │   ├── CategoryRepository.java
│   │   ├── TaskRepository.java
│   │   └── UserRepository.java
│   ├── service/                   # 业务逻辑层
│   │   ├── CategoryService.java
│   │   ├── StatisticsService.java
│   │   ├── TaskService.java
│   │   └── UserService.java
│   └── TaskmanagerApplication.java       # 启动类
└── src/main/resources/
    └── application.yml                   # 配置文件
```

## 功能模块

### 1. 用户认证模块 (`/auth`)
- 用户登录：`POST /auth/login`

### 2. 任务管理模块 (`/tasks`)
- 创建任务：`POST /tasks/create`
- 任务详情：`GET /tasks/{id}`
- 修改任务：`POST /tasks/update`
- 删除任务：`POST /tasks/delete/{id}`
- 修改任务状态：`POST /tasks/updateStatus`
- 任务列表（分页 + 条件查询）：`GET /tasks/search`

### 3. 分类管理模块 (`/categories`)
- 创建分类：`POST /categories/create`
- 分类列表：`GET /categories/list`
- 分类详情：`GET /categories/{id}`
- 修改分类：`POST /categories/update`
- 删除分类：`POST /categories/delete/{id}`

### 4. 统计模块 (`/statistics`)
- 任务总数：`GET /statistics/tasks/total`
- 已完成任务数：`GET /statistics/tasks/completed`
- 未完成任务数：`GET /statistics/tasks/uncompleted`
- 按分类统计：`GET /statistics/tasks/category`

### 5. 用户管理模块 (`/users`)
- 用户相关管理接口

## 快速开始

### 环境要求

- JDK 17+
- MySQL 8.0+
- Maven 3.6+

### 安装步骤

1. **克隆项目**
```bash
git clone <repository-url>
cd task-manager-server
```

2. **配置数据库**

修改 `src/main/resources/application.yml` 中的数据库配置：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/task_manager?useSSL=false&serverTimezone=Asia/Shanghai
    username: root
    password: your_password
```

3. **创建数据库**

```sql
CREATE DATABASE task_manager DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

4. **构建并运行**

```bash
# 方式一：使用 Maven Wrapper（推荐）
./mvnw spring-boot:run

# 方式二：先打包再运行
./mvnw clean package
java -jar target/taskmanager-0.0.1-SNAPSHOT.jar

# 方式三：直接使用系统 Maven
mvn spring-boot:run
```

5. **访问服务**

服务启动后，访问：`http://localhost:8080`

## API 使用示例

### 用户登录

```bash
curl -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username": "admin", "password": "123456"}'
```

### 创建任务

```bash
curl -X POST "http://localhost:8080/tasks/create?title=学习 Java&description=Spring Boot 学习&userId=1&categoryId=1"
```

### 获取任务列表

```bash
curl -X GET "http://localhost:8080/tasks/search?page=0&size=10&status=1"
```

### 创建分类

```bash
curl -X POST http://localhost:8080/categories/create \
  -H "Content-Type: application/json" \
  -d '{"name": "工作", "description": "工作相关任务"}'
```

## 数据模型

### Task（任务）
- `id`: 主键
- `title`: 任务标题
- `description`: 任务描述
- `status`: 任务状态（1-待处理，2-进行中，3-已完成，4-已取消）
- `user`: 所属用户
- `category`: 分类
- `createTime`: 创建时间
- `updateTime`: 更新时间
- `deleted`: 逻辑删除标记

### User（用户）
- `id`: 主键
- `username`: 用户名（唯一）
- `password`: 密码
- `age`: 年龄
- `createTime`: 创建时间
- `deleted`: 逻辑删除标记

### Category（分类）
- `id`: 主键
- `name`: 分类名称
- `description`: 分类描述
- `createTime`: 创建时间
- `deleted`: 逻辑删除标记

## 统一响应格式

所有接口返回统一格式的 JSON 响应：

```json
{
  "code": 200,
  "message": "操作成功",
  "data": {}
}
```

- `code`: 状态码（200 表示成功，其他表示失败）
- `message`: 响应消息
- `data`: 响应数据

## 配置说明

### application.yml

```yaml
server:
  port: 8080  # 服务端口

spring:
  datasource:
    url: jdbc:mysql://localhost:3306/task_manager?useSSL=false&serverTimezone=Asia/Shanghai
    username: root
    password: 123456
    driver-class-name: com.mysql.cj.jdbc.Driver
  
  jpa:
    hibernate:
      ddl-auto: update  # 自动更新数据库表结构
    show-sql: true      # 显示 SQL 语句
    properties:
      hibernate:
        format_sql: true  # 格式化 SQL
```

## 开发说明

### 添加新接口

1. 在 `controller` 包下创建新的 Controller 类
2. 使用 `@RestController` 和 `@RequestMapping` 注解
3. 注入对应的 Service
4. 定义接口方法，返回 `ResponseResult` 类型

### 添加新实体

1. 在 `entity` 包下创建实体类
2. 使用 `@Entity` 和 `@Table` 注解
3. 使用 Lombok 的 `@Data` 简化代码
4. 创建对应的 Repository 和 Service

## 注意事项

1. **密码安全**：当前版本使用明文密码存储，生产环境建议使用密码加密（如 BCrypt）
2. **认证机制**：当前使用简单的 UUID Token，建议集成 Spring Security 或 JWT
3. **数据验证**：建议添加更完善的参数校验逻辑
4. **日志管理**：建议配置生产环境日志级别

## 测试

运行单元测试：

```bash
./mvnw test
```

## 许可证

MIT License

## 联系方式

如有问题，请提交 Issue 或联系开发者。
