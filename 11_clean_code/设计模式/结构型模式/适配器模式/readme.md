# Adapter（适配器模式）

## 1. 概念

适配器模式（Adapter Pattern）是一种结构型设计模式。

它将一个类的接口转换成客户端期望的另一个接口，使原本接口不兼容的类能够一起工作。

## 2. 设计目的

- 解决不同接口之间的兼容问题。
- 复用已有代码，避免修改原有模块。
- 隔离不同模块之间的接口差异。

## 3. 设计结构

| 角色 | 说明 |
|---|---|
| Target | 客户端期望的目标接口 |
| Adaptee | 需要适配的已有接口 |
| Adapter | 适配器，负责接口转换 |
| Client | 使用目标接口的客户端 |

## 4. Java Demo

假设系统需要统一使用 5V 电源，但现有设备只提供 12V 输出。

```java
// 目标接口
interface Power5V {
    void output5V();
}

// 已有设备：输出12V
class Power12V {
    public void output12V() {
        System.out.println("输出 12V 电压");
    }
}

// 适配器
class PowerAdapter implements Power5V {

    private Power12V power12V;

    public PowerAdapter(Power12V power12V) {
        this.power12V = power12V;
    }

    public void output5V() {
        power12V.output12V();
        System.out.println("适配器将 12V 转换为 5V");
    }
}

public class Main {
    public static void main(String[] args) {

        Power5V power =
                new PowerAdapter(new Power12V());

        power.output5V();
    }
}
```

## 5. 运行结果

```text
输出 12V 电压
适配器将 12V 转换为 5V
```

## 6. 优缺点

| 优点 | 缺点 |
|---|---|
| 提高接口兼容性 | 增加适配器类 |
| 可以复用已有代码 | 过多适配器会增加系统复杂度 |
| 不需要修改原有类 | 适配逻辑复杂时维护成本较高 |

## 7. 应用场景

- 不同硬件接口统一封装
- 不同厂商驱动接口适配
- 新旧系统接口兼容
- 第三方库接口适配

## 8. 总结

适配器模式的核心思想：

**将不兼容的接口转换为客户端需要的接口。**