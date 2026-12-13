# Facade（外观模式）

## 1. 概念

外观模式（Facade Pattern）是一种结构型设计模式。

它为复杂子系统提供一个统一的高层接口，使客户端不需要直接与多个子系统交互。

## 2. 设计目的

- 简化复杂系统的使用方式。
- 降低客户端与子系统之间的耦合。
- 隐藏子系统内部实现细节。

## 3. 设计结构

| 角色 | 说明 |
|---|---|
| Facade | 外观类，提供统一接口 |
| Subsystem | 子系统，负责具体功能 |
| Client | 客户端，通过外观类访问子系统 |

## 4. Java Demo

以嵌入式设备启动为例，设备启动需要依次初始化时钟、内存、DMA 和驱动。

客户端不需要关心每个模块的初始化细节。

```java
// 时钟子系统
class Clock {
    public void init() {
        System.out.println("初始化时钟");
    }
}

// 内存子系统
class Memory {
    public void init() {
        System.out.println("初始化内存");
    }
}

// DMA子系统
class DMA {
    public void init() {
        System.out.println("初始化 DMA");
    }
}

// 驱动子系统
class Driver {
    public void init() {
        System.out.println("初始化驱动");
    }
}

// 外观类
class DeviceFacade {

    private Clock clock = new Clock();
    private Memory memory = new Memory();
    private DMA dma = new DMA();
    private Driver driver = new Driver();

    public void startSystem() {

        clock.init();
        memory.init();
        dma.init();
        driver.init();

        System.out.println("系统启动完成");
    }
}

public class Main {
    public static void main(String[] args) {

        DeviceFacade facade = new DeviceFacade();

        // 客户端只需要调用一个接口
        facade.startSystem();
    }
}
```

## 5. 运行结果

```text
初始化时钟
初始化内存
初始化 DMA
初始化驱动
系统启动完成
```

客户端只需要调用：

```java
facade.startSystem();
```

不需要了解内部各个模块的初始化顺序。

## 6. 优缺点

| 优点 | 缺点 |
|---|---|
| 简化客户端调用 | 外观类可能变得臃肿 |
| 降低模块间耦合 | 可能隐藏过多底层细节 |
| 便于统一管理流程 | 子系统仍需合理划分 |

## 7. 应用场景

- 系统启动流程封装
- 复杂驱动初始化流程
- 第三方库统一入口
- 复杂业务子系统封装
- 多模块服务统一调用

## 8. 总结

外观模式的核心思想：

**为复杂子系统提供一个统一、简单的访问入口。**