# Factory Method（工厂方法模式）

## 1. 概念

工厂方法模式（Factory Method Pattern）是一种创建型设计模式。

它定义一个创建对象的接口，由具体工厂决定创建哪一种产品。

## 2. 设计目的

- 将对象创建过程与使用过程分离。
- 降低业务代码与具体产品之间的耦合。
- 新增产品时，尽量不修改已有业务逻辑。

## 3. 设计结构

主要包含三个角色：

| 角色 | 说明 |
|---|---|
| Product | 抽象产品 |
| ConcreteProduct | 具体产品 |
| ConcreteFactory | 具体工厂 |

## 4. Java Demo

以设备驱动创建为例，系统支持 UART 和 SPI 两种设备。

```java
// 抽象产品
interface Device {
    void start();
}

// 具体产品：UART设备
class UARTDevice implements Device {
    public void start() {
        System.out.println("启动 UART 设备");
    }
}

// 具体产品：SPI设备
class SPIDevice implements Device {
    public void start() {
        System.out.println("启动 SPI 设备");
    }
}

// 抽象工厂
interface DeviceFactory {
    Device createDevice();
}

// UART工厂
class UARTFactory implements DeviceFactory {
    public Device createDevice() {
        return new UARTDevice();
    }
}

// SPI工厂
class SPIFactory implements DeviceFactory {
    public Device createDevice() {
        return new SPIDevice();
    }
}

public class Main {
    public static void main(String[] args) {

        DeviceFactory factory = new UARTFactory();

        Device device = factory.createDevice();

        device.start();
    }
}
```

## 5. 运行结果

```text
启动 UART 设备
```

如果需要创建 SPI 设备，只需要更换具体工厂：

```java
DeviceFactory factory = new SPIFactory();
```

业务代码仍然通过 `Device` 接口使用设备。

## 6. 优缺点

| 优点 | 缺点 |
|---|---|
| 创建过程与业务逻辑分离 | 每增加一种产品，通常需要增加对应工厂 |
| 降低模块之间的耦合 | 类的数量可能增加 |
| 符合开闭原则 | 简单场景下可能显得复杂 |

## 7. 应用场景

- 不同类型的设备驱动创建
- 不同数据库连接对象创建
- 不同通信协议对象创建
- 不同日志实现对象创建

## 8. 总结

工厂方法模式的核心思想：

**定义创建产品的接口，让具体工厂决定创建哪一种产品。**