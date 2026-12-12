# 单一职责原则（SRP）

## 1. 定义

Single Responsibility Principle：一个类应该只有一个引起它变化的原因。

简单来说，一个类尽量只负责一项职责，避免把多个不相关的功能放在一起。

## 2. 反例：职责混杂

```java
public class Device {
    public void init() {
        System.out.println("初始化设备");
    }

    public void sendData() {
        System.out.println("发送数据");
    }

    public void saveLog() {
        System.out.println("保存日志");
    }
}
```

`Device` 同时负责设备初始化、数据传输和日志记录，任何一项功能变化都可能影响这个类。

## 3. 推荐实现：拆分职责

```java
public class DeviceInitializer {
    public void init() {
        System.out.println("初始化设备");
    }
}

public class DeviceTransport {
    public void sendData() {
        System.out.println("发送数据");
    }
}

public class Logger {
    public void saveLog() {
        System.out.println("保存日志");
    }
}
```

## 4. 核心思想

将不同职责拆分到不同类中，降低类内部的耦合。

**应用场景：** 驱动程序、设备管理、日志系统、网络通信模块。
