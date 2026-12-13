# Abstract Factory（抽象工厂模式）

## 1. 概念

抽象工厂模式（Abstract Factory Pattern）是一种创建型设计模式。

它提供一个创建一系列相关对象的接口，而不需要指定具体对象的类型。

## 2. 设计目的

- 创建一组相互关联的产品。
- 保证同一产品族中的产品相互匹配。
- 隔离具体产品的创建过程。

## 3. 设计结构

主要包含三个角色：

| 角色 | 说明 |
|---|---|
| AbstractFactory | 抽象工厂 |
| ConcreteFactory | 具体工厂 |
| AbstractProduct | 抽象产品 |

与工厂方法模式不同，抽象工厂通常负责创建多个相关产品。

## 4. Java Demo

以嵌入式硬件平台为例：

- ARM 平台：ARM CPU + ARM Memory
- RISC-V 平台：RISC-V CPU + RISC-V Memory

```java
// 抽象产品：CPU
interface CPU {
    void run();
}

// 抽象产品：内存
interface Memory {
    void init();
}

// ARM CPU
class ARMCPU implements CPU {
    public void run() {
        System.out.println("ARM CPU 运行");
    }
}

// ARM Memory
class ARMMemory implements Memory {
    public void init() {
        System.out.println("ARM 内存初始化");
    }
}

// RISC-V CPU
class RiscvCPU implements CPU {
    public void run() {
        System.out.println("RISC-V CPU 运行");
    }
}

// RISC-V Memory
class RISCVMemory implements Memory {
    public void init() {
        System.out.println("RISC-V 内存初始化");
    }
}

// 抽象工厂
interface PlatformFactory {
    CPU createCPU();
    Memory createMemory();
}

// ARM平台工厂
class ARMFactory implements PlatformFactory {
    public CPU createCPU() {
        return new ARMCPU();
    }

    public Memory createMemory() {
        return new ARMMemory();
    }
}

// RISC-V平台工厂
class RISCVFactory implements PlatformFactory {
    public CPU createCPU() {
        return new RiscvCPU();
    }

    public Memory createMemory() {
        return new RISCVMemory();
    }
}

public class Main {
    public static void main(String[] args) {

        PlatformFactory factory = new ARMFactory();

        CPU cpu = factory.createCPU();
        Memory memory = factory.createMemory();

        cpu.run();
        memory.init();
    }
}
```

## 5. 运行结果

```text
ARM CPU 运行
ARM 内存初始化
```

如果切换到 RISC-V 平台：

```java
PlatformFactory factory = new RISCVFactory();
```

CPU 和 Memory 都会自动切换到 RISC-V 产品族。

## 6. 优缺点

| 优点 | 缺点 |
|---|---|
| 保证同一产品族的兼容性 | 新增产品类型比较困难 |
| 隔离具体产品的创建过程 | 类的数量较多 |
| 便于切换整个产品族 | 扩展工厂接口可能影响所有实现 |

## 7. 应用场景

- 不同 CPU 架构的平台适配
- 不同硬件型号的驱动组合
- 不同操作系统平台的组件创建
- 不同数据库产品族的创建

## 8. 总结

抽象工厂模式的核心思想：

**一个工厂负责创建一组相关产品，保证产品之间的兼容性。**