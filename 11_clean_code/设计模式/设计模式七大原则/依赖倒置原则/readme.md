# 依赖倒置原则（DIP）

## 1. 定义

Dependency Inversion Principle：

1. 高层模块不应该依赖底层模块，两者都应该依赖抽象。
2. 抽象不应该依赖具体实现，具体实现应该依赖抽象。

简单来说，高层业务不直接绑定某个具体设备，而是依赖统一接口。

## 2. 反例：依赖具体实现

```java
public class UART {
    public void send() {
        System.out.println("UART发送数据");
    }
}

public class Application {
    public void run() {
        UART uart = new UART();
        uart.send();
    }
}
```

`Application` 直接创建并依赖 `UART`，更换通信方式时需要修改高层代码。

## 3. 推荐实现：依赖抽象

```java
public interface ICommunication {
    void send();
}

public class UART implements ICommunication {
    public void send() {
        System.out.println("UART发送数据");
    }
}

public class SPI implements ICommunication {
    public void send() {
        System.out.println("SPI发送数据");
    }
}

public class Application {
    private final ICommunication communication;

    // 构造方法注入依赖
    public Application(ICommunication communication) {
        this.communication = communication;
    }

    public void run() {
        communication.send();
    }
}
```

使用时选择具体实现：

```java
Application app = new Application(new UART());
app.run();

// 也可以替换为 SPI
Application app2 = new Application(new SPI());
app2.run();
```

## 4. 核心思想

高层模块依赖抽象，底层模块实现抽象。通过构造方法传入依赖，属于依赖注入（DI）的一种方式。

**应用场景：** BSP、HAL、驱动框架、业务服务、通信协议栈。
