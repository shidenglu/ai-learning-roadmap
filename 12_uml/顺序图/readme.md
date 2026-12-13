# 嵌入式设备启动时序图

## 1. 概述

嵌入式设备启动时序图（Sequence Diagram）用于描述设备从接收到启动请求，到完成底层硬件初始化并返回启动结果的完整交互过程。

本案例以嵌入式操作系统中的设备启动为例，展示应用层、设备管理模块、驱动模块、DMA 控制器、中断控制器、硬件设备以及日志模块之间的交互关系。

通过时序图可以直观地了解：

- 各模块之间的调用关系。
- 设备启动过程中的执行顺序。
- DMA 和中断控制器的初始化过程。
- 硬件状态检查与使能过程。
- 初始化失败时的异常处理流程。

## 2. 参与对象

| 参与对象 | 职责说明 |
|---|---|
| 用户（User） | 发起设备启动请求 |
| 应用层（Application） | 接收用户请求，调用设备管理接口 |
| 设备管理模块（DeviceManager） | 检查设备状态，协调设备启动流程 |
| 驱动模块（Driver） | 负责底层驱动初始化及硬件操作 |
| DMA 控制器（DMA） | 完成 DMA 控制器初始化 |
| 中断控制器（GIC） | 完成中断配置 |
| 硬件设备（Hardware） | 执行硬件状态检查和设备使能 |
| 日志模块（Logger） | 记录设备启动结果和异常信息 |

## 3. 启动流程说明

### 3.1 用户发起启动请求

用户通过应用层接口调用：

```c
startDevice(deviceId);
```

应用层接收到请求后，将设备 ID 传递给设备管理模块。

### 3.2 检查设备状态

设备管理模块调用内部接口：

```c
checkDeviceStatus();
```

判断当前设备是否处于允许启动的状态。

- 状态正常：进入驱动初始化流程。
- 状态异常：直接返回 `invalidState()`，终止启动流程。

### 3.3 驱动初始化

设备管理模块调用驱动模块的初始化接口：

```c
Driver.init();
```

驱动模块依次完成以下操作：

**（1）DMA 初始化**

```c
DMA.init();
```

完成 DMA 控制器初始化，并返回初始化结果。

**（2）GIC 中断配置**

```c
GIC.configure();
```

完成中断控制器配置，并返回配置结果。

**（3）初始化结果判断**

- DMA 和 GIC 均初始化成功：进入硬件检查阶段。
- 任意一项初始化失败：记录驱动初始化失败日志，并返回 `initFailed()`。

### 3.4 硬件状态检查

驱动初始化成功后，调用硬件检查接口：

```c
Hardware.checkHardware();
```

根据硬件返回的状态判断设备是否正常。

- 硬件状态正常：进入设备使能阶段。
- 硬件状态异常：记录硬件异常日志，并返回 `hardwareError()`。

### 3.5 使能硬件设备

硬件状态正常时，驱动模块调用：

```c
Hardware.enable();
```

使能实际硬件设备，完成设备启动操作。

### 3.6 记录启动结果

设备启动成功后，驱动模块调用：

```c
Logger.writeLog("设备启动成功");
```

记录设备启动成功日志，并向设备管理模块返回：

```c
initSuccess();
```

设备管理模块进一步向应用层返回：

```c
startSuccess();
```

最终由应用层向用户反馈启动结果。

## 4. 异常处理流程

本案例包含三种主要异常路径：

| 异常场景 | 触发条件 | 处理方式 | 返回结果 |
|---|---|---|---|
| 设备状态异常 | 设备不满足启动条件 | 终止启动流程 | invalidState() |
| 驱动初始化失败 | DMA 或 GIC 初始化失败 | 记录日志，终止初始化 | initFailed() |
| 硬件状态异常 | 硬件检查未通过 | 记录异常日志，终止启动 | hardwareError() |

注意：当前图中没有单独描述 `Hardware.enable()` 执行失败的处理分支，实际工程中建议补充该异常处理。

## 5. PlantUML 源码

```plantuml
@startuml
title 嵌入式设备启动时序图

actor 用户

participant Application as 应用层
participant DeviceManager as 设备管理模块
participant Driver as 驱动模块
participant DMA as DMA控制器
participant GIC as 中断控制器
participant Hardware as 硬件设备
participant Logger as 日志模块

用户 -> 应用层 : startDevice(deviceId)

activate 应用层

应用层 -> 设备管理模块 : startDevice(deviceId)
activate 设备管理模块

设备管理模块 -> 设备管理模块 : checkDeviceStatus()

alt 设备状态正常

    设备管理模块 -> 驱动模块 : init()
    activate 驱动模块

    驱动模块 -> DMA : init()
    activate DMA
    DMA --> 驱动模块 : initResult
    deactivate DMA

    驱动模块 -> 中断控制器 : configure()
    activate 中断控制器
    中断控制器 --> 驱动模块 : configureResult
    deactivate 中断控制器

    alt DMA和中断初始化成功

        驱动模块 -> 硬件设备 : checkHardware()
        硬件设备 --> 驱动模块 : hardwareStatus

        alt 硬件状态正常

            驱动模块 -> 硬件设备 : enable()
            硬件设备 --> 驱动模块 : enableResult

            驱动模块 -> 日志模块 : writeLog("设备启动成功")
            驱动模块 --> 设备管理模块 : initSuccess()

            设备管理模块 --> 应用层 : startSuccess()

        else 硬件状态异常

            驱动模块 -> 日志模块 : writeLog("硬件异常")
            驱动模块 --> 设备管理模块 : hardwareError()
            设备管理模块 --> 应用层 : startFailed()

        end

    else 初始化失败

        驱动模块 -> 日志模块 : writeLog("驱动初始化失败")
        驱动模块 --> 设备管理模块 : initFailed()
        设备管理模块 --> 应用层 : startFailed()

    end

    deactivate 驱动模块

else 设备状态异常

    设备管理模块 --> 应用层 : invalidState()

end

deactivate 设备管理模块

应用层 --> 用户 : 返回启动结果

deactivate 应用层

@enduml
```

## 6. 时序图设计要点

### 6.1 执行顺序

时序图按照从上到下的方向描述时间顺序，越靠上的消息越早发生。

### 6.2 模块职责

各参与对象负责不同的工作，避免应用层直接操作底层硬件，提高软件模块之间的独立性。

### 6.3 条件分支

使用 `alt / else / end` 表示条件判断，描述不同情况下的执行路径。

### 6.4 生命周期

使用 `activate / deactivate` 描述对象的执行激活过程，帮助理解模块调用期间的执行状态。

## 7. 总结

本案例展示了一个典型的嵌入式设备启动流程：

**用户请求 → 应用层 → 设备管理 → 驱动初始化 → DMA/GIC 配置 → 硬件检查 → 硬件使能 → 返回启动结果。**

通过时序图，可以分析模块之间的调用关系、执行顺序和异常处理路径，为嵌入式操作系统中的设备管理模块和驱动框架设计提供参考。