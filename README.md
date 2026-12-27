# SqlSearchAndInsert

[English](README.en.md)

Java SQL 数据处理实验片段，关注将内存中的列表记录写入关系数据库时的合并、匹配与更新逻辑。

## 仓库内容

- [function1.java](function1.java)：使用模拟列表数据构建 MERGE SQL 的演示类。
- [function3.java](function3.java)：使用 JDBC PreparedStatement 表达先更新、未匹配时插入的历史代码片段。
- [function2.java](function2.java)：独立的历史自动化实验，与上述 SQL 数据写入示例不等同，不建议运行；此处不提供操作说明。

## 适用范围

这是未集成的代码片段集合，而不是可直接运行的数据库工具。当前没有 Maven/Gradle、数据库驱动、表结构或测试入口；文件名与部分 Java 公开类名不匹配。

在正常数据库开发中，必须使用参数化语句、独立测试库和明确授权的数据；不要直接将字符串拼接的 SQL、示例主键生成逻辑或历史事务处理复制到生产环境。需要先根据实际数据库方言审核 SQL 注入风险、并发事务、异常处理和数据一致性。

本次只整理静态源码说明，没有连接数据库或执行代码。

## 许可证

无独立许可证文件。
