# 接口隔离原则（ISP）

## 1. 定义

Interface Segregation Principle：客户端不应该被迫依赖它不需要的接口。

简单来说，接口应该小而专一，按功能拆分，避免设计一个包含大量无关方法的接口。

## 2. 反例：接口过于庞大

```java
public interface IDevice {
    void read();
    void write();
    void display();
    void print();
}
```

GPIO、LCD 和打印机的能力不同，但实现这个接口的类都必须提供全部方法。

## 3. 推荐实现：拆分接口

```java
public interface IRead {
    void read();
}

public interface IWrite {
    void write();
}

public interface IDisplay {
    void display();
}

public interface IPrint {
    void print();
}
```

设备按需实现：

```java
public class GPIO implements IRead, IWrite {
    public void read() {
        System.out.println("GPIO读取");
    }

    public void write() {
        System.out.println("GPIO写入");
    }
}

public class LCD implements IDisplay {
    public void display() {
        System.out.println("LCD显示");
    }
}
```

## 4. 核心思想

让接口职责单一，客户端只依赖自己真正需要的功能。

**应用场景：** 硬件抽象层、驱动接口、RPC 接口、业务服务接口。
