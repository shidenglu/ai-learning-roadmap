# Proxy（代理模式）

## 1. 概念

代理模式（Proxy Pattern）是一种结构型设计模式。

它通过代理对象控制对真实对象的访问，在不修改真实对象的情况下增加额外功能。

## 2. 设计目的

- 控制对象访问。
- 在访问真实对象前后增加额外操作。
- 隐藏真实对象的创建和使用细节。

## 3. 设计结构

| 角色 | 说明 |
|---|---|
| Subject | 抽象主题接口 |
| RealSubject | 真实对象 |
| Proxy | 代理对象 |
| Client | 客户端 |

## 4. Java Demo

以嵌入式设备驱动访问为例，在调用真实驱动之前进行权限检查，并在调用之后记录日志。

```java
// 抽象主题
interface Driver {
    void start();
}

// 真实对象
class RealDriver implements Driver {

    public void start() {
        System.out.println("真实驱动启动");
    }
}

// 代理对象
class DriverProxy implements Driver {

    private RealDriver driver = new RealDriver();

    public void start() {

        // 访问前处理
        System.out.println("检查设备访问权限");

        // 调用真实对象
        driver.start();

        // 访问后处理
        System.out.println("记录设备启动日志");
    }
}

public class Main {
    public static void main(String[] args) {

        Driver driver = new DriverProxy();

        driver.start();
    }
}
```

## 5. 运行结果

```text
检查设备访问权限
真实驱动启动
记录设备启动日志
```

客户端访问的是代理对象，而不是直接访问真实驱动。

## 6. 优缺点

| 优点 | 缺点 |
|---|---|
| 控制对象访问 | 增加代理类 |
| 可以增强原对象功能 | 增加调用层级 |
| 不需要修改真实对象 | 代理逻辑可能变复杂 |

## 7. 应用场景

- 权限控制
- 远程方法调用
- 延迟加载
- 日志记录
- 缓存代理
- 驱动访问控制

## 8. 总结

代理模式的核心思想：

**通过代理对象控制对真实对象的访问，并在访问过程中增加额外功能。**