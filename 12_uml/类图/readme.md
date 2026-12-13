# UML 类图关系（Class Diagram Relationships）

## 1. 概述

UML（Unified Modeling Language，统一建模语言）类图用于描述系统中类、接口之间的结构关系。

类图中常见的关系有六种：

1. 泛化关系（Generalization）
2. 实现关系（Realization）
3. 关联关系（Association）
4. 依赖关系（Dependency）
5. 聚合关系（Aggregation）
6. 组合关系（Composition）

## 2. 六种关系介绍

### 2.1 泛化关系（Generalization）

**含义：** 表示继承关系，子类继承父类的属性和方法。

- 线条：实线
- 箭头：空心三角形
- 箭头方向：指向父类

PlantUML 语法：

```plantuml
Parent <|-- Child
```

示例：

```plantuml
class BaseDriver {
    +init(): int
}

class UARTDriver

BaseDriver <|-- UARTDriver
```

对应 C++：

```cpp
class BaseDriver {
public:
    virtual int init() = 0;
};

class UARTDriver : public BaseDriver {
public:
    int init() override;
};
```

### 2.2 实现关系（Realization）

**含义：** 表示一个类实现某个接口，提供接口定义的方法。

- 线条：虚线
- 箭头：空心三角形
- 箭头方向：指向接口

PlantUML 语法：

```plantuml
Interface <|.. Class
```

示例：

```plantuml
interface IDriver {
    +init(): int
}

class UARTDriver {
    +init(): int
}

IDriver <|.. UARTDriver
```

对应 C++：

```cpp
class IDriver {
public:
    virtual int init() = 0;
};

class UARTDriver : public IDriver {
public:
    int init() override;
};
```

### 2.3 关联关系（Association）

**含义：** 表示两个类之间存在稳定的业务联系，一个类可以关联另一个类。

- 线条：实线
- 箭头：可以没有，也可以有方向箭头
- 可以通过数量描述对象之间的关系

PlantUML 语法：

```plantuml
A -- B
A --> B
```

示例：

```plantuml
class DriverManager
class Device

DriverManager "1" -- "0..*" Device
```

表示一个 DriverManager 可以关联多个 Device。

### 2.4 依赖关系（Dependency）

**含义：** 表示一个类在某个操作中使用另一个类，通常属于临时使用关系。

- 线条：虚线
- 箭头：普通箭头
- 箭头方向：指向被依赖的类

PlantUML 语法：

```plantuml
A ..> B
```

示例：

```plantuml
class DriverManager
interface IDriver

DriverManager ..> IDriver
```

对应 C++：

```cpp
void registerDriver(IDriver* driver)
{
    driver->init();
}
```

### 2.5 聚合关系（Aggregation）

**含义：** 表示整体与部分的关系，部分对象可以独立于整体存在。

- 线条：实线
- 箭头：空心菱形
- 菱形方向：指向整体

PlantUML 语法：

```plantuml
Whole o-- Part
```

示例：

```plantuml
class DriverManager
class Device

DriverManager o-- Device
```

表示 DriverManager 包含 Device，但 Device 可以独立存在。

对应 C++：

```cpp
class DriverManager {
private:
    Device* devices[10];
};
```

### 2.6 组合关系（Composition）

**含义：** 表示强整体与部分关系，部分对象的生命周期依附于整体对象。

- 线条：实线
- 箭头：实心菱形
- 菱形方向：指向整体

PlantUML 语法：

```plantuml
Whole *-- Part
```

示例：

```plantuml
class UARTDriver
class DriverConfig

UARTDriver *-- DriverConfig
```

表示 UARTDriver 拥有 DriverConfig，DriverConfig 的生命周期依附于 UARTDriver。

对应 C++：

```cpp
class UARTDriver {
private:
    DriverConfig config;
};
```

## 3. 六种关系对比

| 关系 | 英文 | 线条 | 箭头或符号 | 核心含义 |
|---|---|---|---|---|
| 泛化 | Generalization | 实线 | 空心三角形 | 继承 |
| 实现 | Realization | 虚线 | 空心三角形 | 实现接口 |
| 关联 | Association | 实线 | 可选普通箭头 | 存在联系 |
| 依赖 | Dependency | 虚线 | 普通箭头 | 临时使用 |
| 聚合 | Aggregation | 实线 | 空心菱形 | 弱整体与部分 |
| 组合 | Composition | 实线 | 实心菱形 | 强整体与部分 |

## 4. 关联关系中的数量表示

UML 可以通过数量描述两个类之间的对象关系。

| 表达式 | 含义 |
|---|---|
| 1 | 一个 |
| 0..1 | 零个或一个 |
| 0..* | 零个或多个 |
| 1..* | 一个或多个 |
| 2..5 | 两个到五个 |
| * | 多个 |

示例：

```plantuml
DriverManager "1" o-- "0..*" Device
```

表示一个 DriverManager 可以包含零个或多个 Device。

## 5. 其他常用 PlantUML 连线语法

| PlantUML 语法 | 含义 |
|---|---|
| `A -- B` | 双向关联 |
| `A --> B` | 有向关联 |
| `A .. B` | 虚线 |
| `A ..> B` | 依赖 |
| `A --|> B` | 泛化（继承） |
| `A ..|> B` | 实现 |
| `A o-- B` | 聚合 |
| `A *-- B` | 组合 |
| `A <--> B` | 双向有向关联 |

## 6. 完整 PlantUML 示例

以下示例通过嵌入式驱动框架展示常见 UML 关系。

```plantuml
@startuml

title Embedded Driver Framework

interface IDriver {
    +init(): int
    +read(): int
    +write(): int
}

abstract class BaseDriver {
    #driverName: String
}

class UARTDriver
class SPIDriver

class DriverManager
class Device
class DriverConfig

' 泛化：驱动类继承基类
BaseDriver <|-- UARTDriver
BaseDriver <|-- SPIDriver

' 实现：基类实现驱动接口
IDriver <|.. BaseDriver

' 依赖：管理器使用驱动接口
DriverManager ..> IDriver

' 关联：管理器关联设备
DriverManager -- Device

' 聚合：管理器聚合设备
DriverManager o-- Device

' 组合：UART 驱动拥有配置对象
UARTDriver *-- DriverConfig

@enduml
```

注意：上述示例中的关联和聚合是两种关系的语法演示，实际设计时应根据对象所有权选择合理的关系，通常不需要同时表达同一对类的这两种关系。

## 7. 核心区别与记忆方法

| 关系 | 记忆方式 | 关键问题 |
|---|---|---|
| 泛化 | 是什么（is-a） | 子类是什么？ |
| 实现 | 实现什么 | 类实现哪个接口？ |
| 关联 | 有什么联系 | 两个对象是否存在联系？ |
| 依赖 | 使用什么 | 是否临时使用其他对象？ |
| 聚合 | 包含什么（弱拥有） | 部分是否可以独立存在？ |
| 组合 | 拥有什么（强拥有） | 部分生命周期是否依附整体？ |

**总结：**

- 泛化和实现：描述类与父类、接口之间的关系。
- 关联和依赖：描述类与其他类之间的联系和使用关系。
- 聚合和组合：描述整体与部分之间的关系。

这六种关系是 UML 类图中最常用的建模基础，适用于面向对象设计、软件架构设计、操作系统内核设计和嵌入式驱动框架设计。