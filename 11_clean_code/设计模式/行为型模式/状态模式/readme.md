# 状态模式（State）

## 1. 定义
允许对象在内部状态改变时改变其行为，使对象看起来像修改了所属类。

## 2. 核心角色
- **Context**：上下文，持有当前状态，并把请求委托给状态对象。
- **State**：状态接口，定义不同状态下的行为。
- **ConcreteState**：具体状态，实现该状态允许的行为。

## 3. 适用场景
- 订单、设备、连接的生命周期管理。
- 状态较多且不同状态行为差异明显的对象。
- 避免大量 `if-else` 或 `switch` 状态判断。

## 4. Java Demo
```java
interface PlayerState {
    void pressPlay(Player player);
}

class PlayingState implements PlayerState {
    public void pressPlay(Player player) {
        System.out.println("暂停播放");
        player.setState(new PausedState());
    }
}

class PausedState implements PlayerState {
    public void pressPlay(Player player) {
        System.out.println("继续播放");
        player.setState(new PlayingState());
    }
}

class Player {
    private PlayerState state = new PausedState();

    void setState(PlayerState state) { this.state = state; }
    void pressPlay() { state.pressPlay(this); }
}

public class StateDemo {
    public static void main(String[] args) {
        Player player = new Player();
        player.pressPlay();
        player.pressPlay();
    }
}
```

## 5. 执行结果
```text
继续播放
暂停播放
```

## 6. 优缺点
- 优点：状态相关行为集中在状态类中；状态转换更清晰。
- 缺点：状态较多时类数量增加；状态转换关系需要统一管理。

## 7. 一句话总结
**把不同状态下的行为拆到不同状态类中，由上下文委托执行。**
