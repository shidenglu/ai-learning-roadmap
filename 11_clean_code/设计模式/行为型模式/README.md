# 行为型设计模式（Java）

本目录包含 GoF 经典的 11 种行为型设计模式，每种模式独立成一个 Markdown 文档，并附有 Java Demo。

## 文档目录

1. 责任链模式（Chain of Responsibility）
2. 命令模式（Command）
3. 解释器模式（Interpreter）
4. 迭代器模式（Iterator）
5. 中介者模式（Mediator）
6. 备忘录模式（Memento）
7. 观察者模式（Observer）
8. 状态模式（State）
9. 策略模式（Strategy）
10. 模板方法模式（Template Method）
11. 访问者模式（Visitor）

## Demo 运行说明

- 示例使用标准 Java 语法，未依赖第三方库。
- 每个示例均包含 `public class XxxDemo` 作为入口。
- 将代码复制到对应名称的 `.java` 文件中（文件名与 public class 名称一致），然后执行：

```bash
javac XxxDemo.java
java XxxDemo
```

- 个别示例使用多个顶层类，放在同一个 `.java` 文件中即可编译；只有 `public` 类需要与文件名一致。
