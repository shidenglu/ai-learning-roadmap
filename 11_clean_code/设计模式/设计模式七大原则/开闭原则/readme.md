# 开闭原则（OCP）

## 1. 定义

Open-Closed Principle：软件实体应该对扩展开放，对修改关闭。

简单来说，增加新功能时，尽量通过新增代码扩展，而不是反复修改已有代码。

## 2. 反例：通过条件判断扩展

```java
public class Driver {
    public void init(int type) {
        if (type == 0) {
            System.out.println("GPIO初始化");
        } else if (type == 1) {
            System.out.println("SPI初始化");
        } else if (type == 2) {
            System.out.println("UART初始化");
        }
    }
}
```

每增加一种驱动，都需要修改 `Driver`，条件分支会越来越多。

## 3. 推荐实现：接口 + 多态

```java
public interface IDriver {
    void init();
}

public class GPIODriver implements IDriver {
    public void init() {
        System.out.println("GPIO初始化");
    }
}

public class SPIDriver implements IDriver {
    public void init() {
        System.out.println("SPI初始化");
    }
}

public class DriverManager {
    public void initDriver(IDriver driver) {
        driver.init();
    }
}
```

新增驱动只需实现接口：

```java
public class I2CDriver implements IDriver {
    public void init() {
        System.out.println("I2C初始化");
    }
}
```

`DriverManager` 不需要修改。

## 4. 核心思想

通过抽象和多态扩展功能，尽量减少对稳定代码的修改。

**应用场景：** 驱动框架、通信协议、设备管理、插件系统。
