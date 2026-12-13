# Singleton（单例模式）

## 1. 概念

单例模式（Singleton Pattern）是一种创建型设计模式。

它保证一个类在整个应用程序中只有一个实例，并提供一个全局访问入口。

## 2. 设计目的

- 保证一个类只有一个实例。
- 提供统一的访问入口。
- 避免重复创建对象，减少资源消耗。

## 3. 实现方式

主要步骤：

1. 将构造方法设置为 `private`，禁止外部直接创建对象。
2. 在类内部创建唯一实例。
3. 提供 `public static` 方法获取实例。

## 4. Java Demo

以嵌入式设备管理模块为例，整个系统只需要一个设备管理器。

```java
class DeviceManager {

    // 1. 创建唯一实例
    private static final DeviceManager instance =
            new DeviceManager();

    // 2. 私有构造方法
    private DeviceManager() {
        System.out.println("DeviceManager 初始化");
    }

    // 3. 提供全局访问入口
    public static DeviceManager getInstance() {
        return instance;
    }

    public void startDevice() {
        System.out.println("启动设备");
    }
}

public class Main {
    public static void main(String[] args) {

        DeviceManager manager1 =
                DeviceManager.getInstance();

        DeviceManager manager2 =
                DeviceManager.getInstance();

        manager1.startDevice();

        System.out.println(manager1 == manager2);
    }
}
```

## 5. 运行结果

```text
DeviceManager 初始化
启动设备
true
```

`manager1 == manager2` 返回 `true`，说明两个变量引用的是同一个对象。

## 6. 优缺点

| 优点 | 缺点 |
|---|---|
| 保证实例唯一 | 不适合需要多个实例的场景 |
| 全局访问方便 | 全局状态可能增加耦合 |
| 延迟或提前初始化均可实现 | 单元测试相对不方便 |

## 7. 应用场景

- 设备管理器
- 日志管理器
- 配置管理器
- 数据库连接池管理器
- 系统资源管理模块

## 8. 总结

单例模式的核心思想：

**一个类只创建一个实例，并提供统一的访问入口。**