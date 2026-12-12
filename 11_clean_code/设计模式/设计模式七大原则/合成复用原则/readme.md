# 合成复用原则（CRP）

## 1. 定义

Composite Reuse Principle：在软件设计中，优先使用组合（Composition）和聚合（Aggregation），而不是通过继承实现代码复用。

简单来说，某个类只是需要使用另一个类的功能时，优先考虑组合，而不是建立继承关系。

## 2. 反例：不合理的继承

```java
public class UART {
    public void send() {
        System.out.println("UART发送数据");
    }
}

// CommunicationManager 并不是一种 UART
public class CommunicationManager extends UART {
    public void communicate() {
        send();
    }
}
```

`CommunicationManager` 只是需要 UART 的通信能力，并不是 UART 本身。

## 3. 推荐实现：使用组合

```java
public class UART {
    public void send() {
        System.out.println("UART发送数据");
    }
}

public class CommunicationManager {
    private final UART uart = new UART();

    public void communicate() {
        uart.send();
    }
}
```

管理器通过持有 `UART` 对象复用其功能。

如果需要灵活替换实现，可以结合接口：

```java
interface ICommunication {
    void send();
}

class UART implements ICommunication {
    public void send() {
        System.out.println("UART发送");
    }
}

class SPI implements ICommunication {
    public void send() {
        System.out.println("SPI发送");
    }
}

class CommunicationManager {
    private final ICommunication communication;

    CommunicationManager(ICommunication communication) {
        this.communication = communication;
    }

    public void communicate() {
        communication.send();
    }
}
```

## 4. 核心思想

优先通过组合复用功能，避免为了代码复用建立复杂的继承关系。

**应用场景：** 驱动框架、设备管理、通信模块、组件化设计。
