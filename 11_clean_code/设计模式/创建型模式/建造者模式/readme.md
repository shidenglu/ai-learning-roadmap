# Builder（建造者模式）

## 1. 概念

建造者模式（Builder Pattern）是一种创建型设计模式。

它将复杂对象的构建过程与对象本身分离，使同样的构建过程可以创建不同配置的对象。

## 2. 设计目的

- 简化复杂对象的创建过程。
- 避免构造方法参数过多。
- 支持灵活配置对象属性。
- 提高代码可读性。

## 3. 设计结构

主要包含以下角色：

| 角色 | 说明 |
|---|---|
| Product | 最终创建的对象 |
| Builder | 建造者，负责定义构建接口 |
| ConcreteBuilder | 具体建造者，负责设置属性 |

## 4. Java Demo

以嵌入式设备配置为例，一个设备可能包含设备名称、寄存器地址、DMA 通道和中断号等属性。

```java
class Device {

    private String name;
    private long address;
    private int dmaChannel;
    private int interrupt;

    private Device(Builder builder) {
        this.name = builder.name;
        this.address = builder.address;
        this.dmaChannel = builder.dmaChannel;
        this.interrupt = builder.interrupt;
    }

    public void show() {
        System.out.println("设备名称：" + name);
        System.out.println("寄存器地址：" + address);
        System.out.println("DMA通道：" + dmaChannel);
        System.out.println("中断号：" + interrupt);
    }

    // 建造者
    static class Builder {

        private String name;
        private long address;
        private int dmaChannel;
        private int interrupt;

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder address(long address) {
            this.address = address;
            return this;
        }

        public Builder dmaChannel(int dmaChannel) {
            this.dmaChannel = dmaChannel;
            return this;
        }

        public Builder interrupt(int interrupt) {
            this.interrupt = interrupt;
            return this;
        }

        public Device build() {
            return new Device(this);
        }
    }
}

public class Main {
    public static void main(String[] args) {

        Device device = new Device.Builder()
                .name("UART1")
                .address(0x40000000L)
                .dmaChannel(2)
                .interrupt(35)
                .build();

        device.show();
    }
}
```

## 5. 运行结果

```text
设备名称：UART1
寄存器地址：1073741824
DMA通道：2
中断号：35
```

通过链式调用，可以灵活配置设备属性。

## 6. 优缺点

| 优点 | 缺点 |
|---|---|
| 创建过程清晰 | 需要额外定义 Builder |
| 避免大量构造参数 | 简单对象使用可能过度设计 |
| 支持灵活配置 | 属性较多时 Builder 代码也会增加 |

## 7. 应用场景

- 复杂设备配置对象
- 网络连接参数配置
- 数据库连接配置
- HTTP 请求对象构建
- 复杂初始化参数构建

## 8. 总结

建造者模式的核心思想：

**将复杂对象的构建过程拆分，通过逐步设置参数创建最终对象。**