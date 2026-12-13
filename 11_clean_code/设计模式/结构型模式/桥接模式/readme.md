# Bridge（桥接模式）

## 1. 概念

桥接模式（Bridge Pattern）是一种结构型设计模式。

它将抽象部分与实现部分分离，使它们可以独立变化。

## 2. 设计目的

- 避免抽象和实现之间形成强耦合。
- 降低多维度变化带来的类数量增长。
- 让不同维度能够独立扩展。

## 3. 设计结构

| 角色 | 说明 |
|---|---|
| Abstraction | 抽象部分 |
| RefinedAbstraction | 扩展抽象部分 |
| Implementor | 实现接口 |
| ConcreteImplementor | 具体实现 |

## 4. Java Demo

假设系统支持不同类型的设备和不同操作系统。

设备类型和操作系统可以独立扩展。

```java
// 实现接口
interface OS {
    void runDriver();
}

// 具体实现：Linux
class Linux implements OS {
    public void runDriver() {
        System.out.println("Linux 驱动运行");
    }
}

// 具体实现：RTOS
class RTOS implements OS {
    public void runDriver() {
        System.out.println("RTOS 驱动运行");
    }
}

// 抽象部分
abstract class Device {
    protected OS os;

    public Device(OS os) {
        this.os = os;
    }

    abstract void start();
}

// 扩展抽象：UART
class UART extends Device {

    public UART(OS os) {
        super(os);
    }

    public void start() {
        System.out.println("启动 UART 设备");
        os.runDriver();
    }
}

// 扩展抽象：SPI
class SPI extends Device {

    public SPI(OS os) {
        super(os);
    }

    public void start() {
        System.out.println("启动 SPI 设备");
        os.runDriver();
    }
}

public class Main {
    public static void main(String[] args) {

        Device device1 = new UART(new Linux());
        Device device2 = new SPI(new RTOS());

        device1.start();
        device2.start();
    }
}
```

## 5. 运行结果

```text
启动 UART 设备
Linux 驱动运行
启动 SPI 设备
RTOS 驱动运行
```

UART、SPI 与 Linux、RTOS 两个维度可以独立组合。

## 6. 优缺点

| 优点 | 缺点 |
|---|---|
| 抽象与实现独立变化 | 设计复杂度较高 |
| 减少类数量爆炸 | 需要提前识别变化维度 |
| 扩展能力强 | 增加了间接层 |

## 7. 应用场景

- 多操作系统驱动框架
- 多硬件平台适配
- 不同通信协议与设备类型组合
- 多种数据库与业务抽象组合

## 8. 总结

桥接模式的核心思想：

**将抽象和实现分离，让两个维度能够独立扩展。**