# 设备生命周期状态图（UML State Machine Diagram）

## 1. 状态图简介

设备生命周期状态图用于描述设备从注册、初始化、运行到停止或故障恢复的整个生命周期。

它主要关注：

- 设备当前处于什么状态。
- 什么事件会触发状态变化。
- 状态转换需要满足什么条件。
- 状态变化时需要执行什么动作。

例如，设备只有完成驱动初始化、硬件资源分配后，才能从 `READY` 状态进入 `RUNNING` 状态。

## 2. 业务场景

假设当前有一个设备管理系统，需要管理设备的完整生命周期。

设备的生命周期如下：

1. 设备尚未注册，处于 `UNREGISTERED` 状态。
2. 管理员注册设备，设备进入 `REGISTERED` 状态。
3. 系统开始初始化设备，进入 `INITIALIZING` 状态。
4. 初始化成功，设备进入 `READY` 状态。
5. 用户启动设备，设备进入 `RUNNING` 状态。
6. 用户可以正常停止设备，设备进入 `STOPPED` 状态。
7. 设备运行过程中可能发生故障，进入 `FAULT` 状态。
8. 故障修复后，可以重新初始化设备。
9. 如果初始化失败，则进入 `ERROR` 状态。

## 3. 状态定义

| 状态 | 含义 |
|---|---|
| `UNREGISTERED` | 设备尚未注册 |
| `REGISTERED` | 设备已注册，等待初始化 |
| `INITIALIZING` | 正在初始化驱动和硬件资源 |
| `READY` | 初始化完成，可以启动 |
| `RUNNING` | 设备正在运行 |
| `STOPPED` | 设备已停止 |
| `FAULT` | 设备运行过程中发生故障 |
| `ERROR` | 初始化或系统处理发生错误 |

## 4. 状态转换关系

| 当前状态 | 触发事件 | 目标状态 | 转换说明 |
|---|---|---|---|
| UNREGISTERED | register() | REGISTERED | 注册设备 |
| REGISTERED | initialize() | INITIALIZING | 开始初始化 |
| INITIALIZING | initSuccess() | READY | 初始化成功 |
| INITIALIZING | initFailed() | ERROR | 初始化失败 |
| READY | start() | RUNNING | 启动设备 |
| RUNNING | stop() | STOPPED | 正常停止 |
| RUNNING | faultDetected() | FAULT | 检测到故障 |
| FAULT | recover() | INITIALIZING | 开始故障恢复 |
| STOPPED | initialize() | INITIALIZING | 重新初始化 |
| ERROR | retry() | INITIALIZING | 重新尝试初始化 |
| REGISTERED | unregister() | UNREGISTERED | 注销设备 |
| STOPPED | unregister() | UNREGISTERED | 注销已停止设备 |

## 5. PlantUML 完整代码

```plantuml
@startuml
title 设备生命周期状态图

[*] --> UNREGISTERED

UNREGISTERED --> REGISTERED : register()
REGISTERED --> INITIALIZING : initialize()

INITIALIZING --> READY : initSuccess()
INITIALIZING --> ERROR : initFailed()

READY --> RUNNING : start()

RUNNING --> STOPPED : stop()
RUNNING --> FAULT : faultDetected()

FAULT --> INITIALIZING : recover()

STOPPED --> INITIALIZING : initialize()
ERROR --> INITIALIZING : retry()

REGISTERED --> UNREGISTERED : unregister()
STOPPED --> UNREGISTERED : unregister()

UNREGISTERED --> [*] : destroy()

@enduml
```

## 6. 状态图结构解析

### 6.1 初始状态

```plantuml
[*] --> UNREGISTERED
```

`[*]` 表示初始伪状态。

设备对象创建后，首先进入 `UNREGISTERED` 状态。

### 6.2 普通状态转换

```plantuml
UNREGISTERED --> REGISTERED : register()
```

表示：

- 当前状态：`UNREGISTERED`
- 触发事件：`register()`
- 目标状态：`REGISTERED`

当系统收到设备注册事件后，设备状态发生变化。

### 6.3 初始化成功与失败

```plantuml
INITIALIZING --> READY : initSuccess()
INITIALIZING --> ERROR : initFailed()
```

设备初始化过程中可能出现两种结果：

- 初始化成功：进入 `READY` 状态。
- 初始化失败：进入 `ERROR` 状态。

这体现了状态机根据不同事件选择不同状态转换路径的特点。

### 6.4 故障恢复

```plantuml
RUNNING --> FAULT : faultDetected()
FAULT --> INITIALIZING : recover()
```

设备运行过程中检测到故障，进入 `FAULT` 状态。

当系统完成故障处理并触发 `recover()` 事件后，重新进入初始化流程。

这里没有直接从 `FAULT` 进入 `RUNNING`，是为了确保设备恢复后重新检查驱动、硬件资源和配置。

### 6.5 终止状态

```plantuml
UNREGISTERED --> [*] : destroy()
```

`[*]` 在转换目标位置时表示终止伪状态。

设备对象销毁后，生命周期结束。

## 7. 状态转换语法

UML 状态机图中的状态转换可以表示为：

```text
源状态 --> 目标状态 : 事件 [守卫条件] / 执行动作
```

例如：

```plantuml
READY --> RUNNING : start() [driverReady] / enableDevice()
```

含义：

| 部分 | 含义 |
|---|---|
| `READY` | 当前状态 |
| `RUNNING` | 目标状态 |
| `start()` | 触发事件 |
| `[driverReady]` | 守卫条件，必须满足 |
| `/ enableDevice()` | 状态转换时执行的动作 |

只有 `driverReady` 条件成立时，设备才能进入 `RUNNING` 状态。

## 8. 状态图的核心特点

1. **状态驱动**：设备行为取决于当前所处的状态。
2. **事件触发**：外部事件或内部事件触发状态转换。
3. **条件约束**：可以通过守卫条件限制状态转换。
4. **生命周期管理**：描述对象从创建到销毁的完整过程。
5. **状态互斥**：在普通状态机模型中，同一时刻对象处于一个活动状态；复合状态和并行区域可以进一步描述更复杂的状态结构。

## 9. 在嵌入式系统中的应用

设备生命周期状态图可以应用于多个嵌入式模块：

| 模块 | 典型状态 |
|---|---|
| 设备驱动 | UNINIT、INIT、READY、RUNNING、ERROR |
| USB 设备 | DETACHED、ATTACHED、CONFIGURED、SUSPENDED |
| 网络连接 | DISCONNECTED、CONNECTING、CONNECTED、ERROR |
| DMA 控制器 | IDLE、PREPARED、RUNNING、COMPLETE、ERROR |
| SPI 控制器 | IDLE、BUSY、COMPLETE、ERROR |
| 电源管理 | ACTIVE、SLEEP、SUSPEND、SHUTDOWN |

例如，DMA 控制器可以使用状态机管理一次传输：

```plantuml
@startuml
title DMA 控制器状态图

[*] --> IDLE

IDLE --> PREPARED : prepare()
PREPARED --> RUNNING : start()
RUNNING --> COMPLETE : transferDone()
RUNNING --> ERROR : transferError()

COMPLETE --> IDLE : reset()
ERROR --> IDLE : clearError()

@enduml
```

## 10. 状态图与活动图的区别

| 对比项 | 状态图 | 活动图 |
|---|---|---|
| 关注重点 | 对象处于什么状态 | 业务流程如何执行 |
| 核心元素 | 状态、事件、状态转换 | 活动、决策、控制流 |
| 节点含义 | 对象的状态 | 执行的操作 |
| 箭头含义 | 事件触发状态转换 | 控制流程转移 |
| 典型场景 | 设备生命周期、驱动状态 | 设备初始化流程、故障处理流程 |

**简单理解：**

- 活动图：描述设备启动过程中需要执行哪些操作。
- 状态图：描述设备在整个生命周期中会经历哪些状态。

两者可以结合使用：活动图描述状态转换过程中具体执行的业务流程，状态图描述设备整体的状态变化。

## 11. 总结

设备生命周期状态图通过状态和事件转换，描述设备从注册、初始化、运行、停止到故障恢复的完整过程。

对于嵌入式系统而言，状态机是一种非常实用的设计方法，可以避免大量分散的状态判断逻辑，使设备驱动和系统模块的状态管理更加清晰、可维护。