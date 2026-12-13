# Composite（组合模式）

## 1. 概念

组合模式（Composite Pattern）是一种结构型设计模式。

它将对象组织成树形结构，使客户端可以统一处理单个对象和组合对象。

## 2. 设计目的

- 表示树形层次结构。
- 统一处理单个对象和对象集合。
- 简化树形结构的遍历和管理。

## 3. 设计结构

| 角色 | 说明 |
|---|---|
| Component | 统一抽象接口 |
| Leaf | 叶子节点，不包含子节点 |
| Composite | 组合节点，包含其他节点 |
| Client | 使用组合结构的客户端 |

## 4. Java Demo

以嵌入式设备管理树为例：

```java
import java.util.ArrayList;
import java.util.List;

// 统一组件接口
interface DeviceNode {
    void show();
}

// 叶子节点：具体设备
class Device implements DeviceNode {

    private String name;

    public Device(String name) {
        this.name = name;
    }

    public void show() {
        System.out.println("设备：" + name);
    }
}

// 组合节点：设备分组
class DeviceGroup implements DeviceNode {

    private String name;
    private List<DeviceNode> children = new ArrayList<>();

    public DeviceGroup(String name) {
        this.name = name;
    }

    public void add(DeviceNode node) {
        children.add(node);
    }

    public void show() {
        System.out.println("设备分组：" + name);

        for (DeviceNode node : children) {
            node.show();
        }
    }
}

public class Main {
    public static void main(String[] args) {

        DeviceGroup root = new DeviceGroup("嵌入式系统");

        DeviceGroup serial = new DeviceGroup("串口设备");

        serial.add(new Device("UART1"));
        serial.add(new Device("UART2"));

        DeviceGroup network = new DeviceGroup("网络设备");
        network.add(new Device("ETH0"));

        root.add(serial);
        root.add(network);

        root.show();
    }
}
```

## 5. 运行结果

```text
设备分组：嵌入式系统
设备分组：串口设备
设备：UART1
设备：UART2
设备分组：网络设备
设备：ETH0
```

## 6. 优缺点

| 优点 | 缺点 |
|---|---|
| 统一处理对象和对象集合 | 设计结构可能比较复杂 |
| 容易构建树形结构 | 可能限制不同节点的接口差异 |
| 方便递归遍历 | 类型约束需要仔细设计 |

## 7. 应用场景

- 文件系统目录树
- 组织架构树
- GUI 控件层次结构
- 设备管理树
- 菜单树形结构

## 8. 总结

组合模式的核心思想：

**将单个对象和组合对象统一起来，按照树形结构进行管理。**