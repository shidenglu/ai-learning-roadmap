# Prototype（原型模式）

## 1. 概念

原型模式（Prototype Pattern）是一种创建型设计模式。

它通过复制已有对象来创建新对象，而不是每次都通过构造方法重新创建。

## 2. 设计目的

- 减少重复创建对象的开销。
- 快速创建相似对象。
- 保留已有对象的初始配置。
- 避免复杂的初始化过程。

## 3. 设计结构

主要包含两个角色：

| 角色 | 说明 |
|---|---|
| Prototype | 原型对象，提供克隆接口 |
| ConcretePrototype | 具体原型，实现对象复制 |

## 4. Java Demo

以嵌入式设备配置为例。

系统已经配置好一个 UART 设备，现在需要创建一个配置相似的 UART 设备，可以通过克隆已有对象完成。

```java
class Device implements Cloneable {

    private String name;
    private int baudRate;

    public Device(String name, int baudRate) {
        this.name = name;
        this.baudRate = baudRate;
    }

    // 克隆对象
    @Override
    public Device clone() {
        try {
            return (Device) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public void setName(String name) {
        this.name = name;
    }

    public void show() {
        System.out.println(
                "设备名称：" + name + "，波特率：" + baudRate
        );
    }
}

public class Main {
    public static void main(String[] args) {

        // 创建原型对象
        Device device1 = new Device("UART1", 115200);

        // 克隆对象
        Device device2 = device1.clone();

        // 修改克隆对象
        device2.setName("UART2");

        device1.show();
        device2.show();
    }
}
```

## 5. 运行结果

```text
设备名称：UART1，波特率：115200
设备名称：UART2，波特率：115200
```

可以看到：

- 克隆对象保留了原型对象的波特率配置。
- 修改克隆对象的名称，不会影响原型对象。

## 6. 浅拷贝与深拷贝

Java 的 `super.clone()` 默认执行浅拷贝。

| 类型 | 说明 |
|---|---|
| 浅拷贝 | 复制基本类型字段，引用类型字段仍然共享对象 |
| 深拷贝 | 复制对象及其引用对象，形成独立的数据副本 |

如果对象内部存在数组、集合或其他可变对象，需要根据业务需求实现深拷贝。

## 7. 优缺点

| 优点 | 缺点 |
|---|---|
| 创建对象速度快 | 深拷贝实现相对复杂 |
| 避免重复初始化 | 复杂对象复制需要特别处理 |
| 方便创建相似对象 | 对象之间可能存在共享引用 |

## 8. 应用场景

- 相似设备配置对象的复制
- 游戏对象复制
- 配置模板复制
- 复杂对象快速初始化
- 需要避免重复初始化的场景

## 9. 总结

原型模式的核心思想：

**通过复制已有对象创建新对象，减少重复创建和初始化的开销。**