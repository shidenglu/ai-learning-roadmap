# Flyweight（享元模式）

## 1. 概念

享元模式（Flyweight Pattern）是一种结构型设计模式。

它通过共享相同或相似的对象，减少系统中对象的创建数量，从而降低内存使用。

## 2. 设计目的

- 减少重复对象创建。
- 共享对象，节省内存。
- 将对象的共享状态与非共享状态分离。

## 3. 设计结构

| 角色 | 说明 |
|---|---|
| Flyweight | 享元接口 |
| ConcreteFlyweight | 具体享元对象 |
| FlyweightFactory | 享元工厂，负责管理和共享对象 |
| Client | 使用享元对象的客户端 |

## 4. Java Demo

以嵌入式设备系统中的设备类型描述信息为例。

多个设备可以共享同一种设备类型信息，而各自保留独立的设备编号。

```java
import java.util.HashMap;
import java.util.Map;

// 享元对象
class DeviceType {

    private String typeName;

    public DeviceType(String typeName) {
        this.typeName = typeName;
    }

    public void show(int deviceId) {
        System.out.println(
                "设备编号：" + deviceId +
                "，设备类型：" + typeName
        );
    }
}

// 享元工厂
class DeviceTypeFactory {

    private static Map<String, DeviceType> pool =
            new HashMap<>();

    public static DeviceType getDeviceType(String type) {

        if (!pool.containsKey(type)) {
            pool.put(type, new DeviceType(type));
        }

        return pool.get(type);
    }
}

public class Main {
    public static void main(String[] args) {

        DeviceType uart1 =
                DeviceTypeFactory.getDeviceType("UART");

        DeviceType uart2 =
                DeviceTypeFactory.getDeviceType("UART");

        uart1.show(1);
        uart2.show(2);

        System.out.println(uart1 == uart2);
    }
}
```

## 5. 运行结果

```text
设备编号：1，设备类型：UART
设备编号：2，设备类型：UART
true
```

两个设备共享同一个 `DeviceType` 对象。

其中：

- 设备类型属于共享状态。
- 设备编号属于非共享状态。

## 6. 优缺点

| 优点 | 缺点 |
|---|---|
| 减少对象创建数量 | 需要管理对象共享状态 |
| 降低内存使用 | 代码结构更复杂 |
| 提高大量相似对象场景的效率 | 共享对象应避免被随意修改 |

## 7. 应用场景

- 大量相同类型对象
- 字符串常量池
- 图形系统中的字符对象
- 游戏中的地图资源
- 设备类型描述信息共享

## 8. 总结

享元模式的核心思想：

**共享可复用的对象，将共享状态与非共享状态分离，从而节省内存。**