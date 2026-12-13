# Decorator（装饰器模式）

## 1. 概念

装饰器模式（Decorator Pattern）是一种结构型设计模式。

它允许在不修改原有对象的情况下，动态地为对象增加额外功能。

## 2. 设计目的

- 动态扩展对象功能。
- 避免通过继承产生大量子类。
- 遵循开闭原则。

## 3. 设计结构

| 角色 | 说明 |
|---|---|
| Component | 抽象组件 |
| ConcreteComponent | 具体组件 |
| Decorator | 抽象装饰器 |
| ConcreteDecorator | 具体装饰器 |

## 4. Java Demo

以设备驱动为例，为基础 UART 驱动动态增加日志和 DMA 功能。

```java
// 抽象组件
interface Driver {
    void execute();
}

// 基础驱动
class UARTDriver implements Driver {
    public void execute() {
        System.out.println("UART 驱动执行");
    }
}

// 抽象装饰器
abstract class DriverDecorator implements Driver {

    protected Driver driver;

    public DriverDecorator(Driver driver) {
        this.driver = driver;
    }
}

// 日志装饰器
class LogDecorator extends DriverDecorator {

    public LogDecorator(Driver driver) {
        super(driver);
    }

    public void execute() {
        System.out.println("记录驱动日志");
        driver.execute();
    }
}

// DMA装饰器
class DMADecorator extends DriverDecorator {

    public DMADecorator(Driver driver) {
        super(driver);
    }

    public void execute() {
        System.out.println("初始化 DMA");
        driver.execute();
    }
}

public class Main {
    public static void main(String[] args) {

        Driver driver = new UARTDriver();

        // 动态增加日志功能
        driver = new LogDecorator(driver);

        // 动态增加DMA功能
        driver = new DMADecorator(driver);

        driver.execute();
    }
}
```

## 5. 运行结果

```text
初始化 DMA
记录驱动日志
UART 驱动执行
```

可以根据需要自由组合装饰器：

```java
Driver driver = new LogDecorator(
        new DMADecorator(new UARTDriver())
);
```

## 6. 优缺点

| 优点 | 缺点 |
|---|---|
| 可以动态扩展功能 | 对象层级可能变深 |
| 不需要修改原有类 | 调试和跟踪调用链较复杂 |
| 比继承更加灵活 | 需要维护多个装饰器类 |

## 7. 应用场景

- 驱动功能增强
- 日志增强
- 输入输出流功能扩展
- 网络请求拦截与增强
- 权限和缓存功能扩展

## 8. 总结

装饰器模式的核心思想：

**通过包装原有对象，在不修改原有类的情况下动态增加功能。**