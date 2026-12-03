# homework12.2

学生和老师管理 API。一个学生最多关联一位老师，一位老师可以有多个学生。

## 运行

使用 JDK 21 和 Maven。在项目根目录运行：

```sh
mvn spring-boot:run
```

服务地址为 `http://localhost:8080`。项目使用 H2，数据库文件保存在 `data/` 下。

## 接口

| 方法 | 路径 | 用途 |
| --- | --- | --- |
| POST / GET | `/api/students` | 创建学生、列出学生 |
| GET / PUT / DELETE | `/api/students/{id}` | 查询、更新、删除学生 |
| POST / GET | `/api/teachers` | 创建老师、列出老师 |
| GET / PUT / DELETE | `/api/teachers/{id}` | 查询、更新、删除老师 |
| POST | `/api/signups` | 建立报名关系 |
| PUT | `/api/signups` | 将现有报名改到另一位老师 |
| DELETE | `/api/signups/{studentId}` | 解除报名关系 |

学生和老师的创建及更新请求体示例为 `{"name":"张三","address":"San Jose"}`。
报名和换老师的请求体示例为 `{"studentId":1,"teacherId":2}`。

学生的 `teacherId` 保存当前老师 ID。查询老师时，`students` 会列出当前关联的学生。换老师只需要更新学生的 `teacherId`，老师的查询结果会随之改变。取消报名或删除老师会清空受影响学生的 `teacherId`，保留学生资料。

## Postman 测试

启动服务后，导入 `homework.postman_collection.json`，在 Collection Runner 中按默认顺序运行。集合会自动保存创建的 ID，验证学生与老师的增删改查及报名流程，最后删除本轮创建的记录。若修改了服务端口，请同步修改集合变量 `baseUrl`。
