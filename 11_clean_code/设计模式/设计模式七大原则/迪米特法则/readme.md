# 迪米特法则（LoD）

## 1. 定义

Law of Demeter，也称最少知识原则（Least Knowledge Principle）。

一个对象应该尽可能少地了解其他对象，只与直接相关的对象交互。

## 2. 反例：暴露内部结构

```java
class Device {
    public void start() {
        System.out.println("设备启动");
    }
}

class DeviceManager {
    private final Device device = new Device();

    public Device getDevice() {
        return device;
    }
}

class Application {
    public void run(DeviceManager manager) {
        manager.getDevice().start();
    }
}
```

`Application` 需要了解 `DeviceManager` 内部持有 `Device` 的结构，增加了对内部实现的依赖。

## 3. 推荐实现：封装内部调用

```java
class Device {
    public void start() {
        System.out.println("设备启动");
    }
}

class DeviceManager {
    private final Device device = new Device();

    public void startDevice() {
        device.start();
    }
}

class Application {
    public void run(DeviceManager manager) {
        manager.startDevice();
    }
}
```

`Application` 只需要调用 `DeviceManager` 提供的业务方法，不必了解其内部结构。

## 4. 核心思想

隐藏内部细节，减少对象之间不必要的直接依赖。

**应用场景：** 设备管理器、模块接口设计、分层架构、业务系统。
