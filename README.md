# shop-api

React19 电商演示项目的后端 API。Spring Boot 4.1 · Java 17

前端仓库：[react19-shop-demo](https://github.com/364503094/react19-shop-demo)

## 运行

前置：JDK 17、Maven 3.9+

```bash
./mvnw spring-boot:run
```

验证：

```bash
curl http://localhost:8080/api/hello
```

## 开发进度

- [x] M0 骨架与 hello 接口
- [ ] M1 统一返回与全局异常
- [ ] M2 接入 PostgreSQL
- [ ] M3 RBAC 与认证表
- [ ] M4 注册与登录
- [ ] M5 JWT 认证
- [ ] M6 刷新令牌与强制下线
- [ ] M7 邮箱验证码
- [ ] M8 权限点生效
- [ ] M9 容器化与 K8s 部署