# 命令模式（Command）

## 1. 定义
将请求封装成一个对象，从而把请求的发起者与具体执行者解耦，并支持排队、记录、撤销等操作。

## 2. 核心角色
- **Command**：命令接口，声明执行操作。
- **ConcreteCommand**：具体命令，持有接收者并调用其业务方法。
- **Receiver**：真正执行工作的对象。
- **Invoker**：命令调用者，只负责触发命令。
- **Client**：创建接收者、命令和调用者并完成组装。

## 3. 适用场景
- GUI 按钮、遥控器操作。
- 任务队列、作业调度、事务操作。
- 需要支持撤销/重做的编辑器。

## 4. Java Demo
```java
interface Command {
    void execute();
}

class Light {
    void turnOn() { System.out.println("灯已打开"); }
    void turnOff() { System.out.println("灯已关闭"); }
}

class TurnOnCommand implements Command {
    private final Light light;

    TurnOnCommand(Light light) { this.light = light; }

    public void execute() { light.turnOn(); }
}

class TurnOffCommand implements Command {
    private final Light light;

    TurnOffCommand(Light light) { this.light = light; }

    public void execute() { light.turnOff(); }
}

class RemoteControl {
    private Command command;

    void setCommand(Command command) { this.command = command; }
    void pressButton() { command.execute(); }
}

public class CommandDemo {
    public static void main(String[] args) {
        Light light = new Light();
        RemoteControl remote = new RemoteControl();

        remote.setCommand(new TurnOnCommand(light));
        remote.pressButton();

        remote.setCommand(new TurnOffCommand(light));
        remote.pressButton();
    }
}
```

## 5. 执行结果
```text
灯已打开
灯已关闭
```

## 6. 优缺点
- 优点：调用者与执行者解耦；命令可排队、记录、组合或撤销。
- 缺点：类的数量可能增加；复杂命令的状态管理较繁琐。

## 7. 一句话总结
**把“要做什么”封装成命令对象，再交给调用者执行。**
