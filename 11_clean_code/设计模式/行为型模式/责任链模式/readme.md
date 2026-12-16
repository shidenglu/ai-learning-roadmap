# 责任链模式（Chain of Responsibility）

## 1. 定义
将多个处理者连成一条处理链，请求沿链传递，直到某个处理者处理它，或链结束。发送者不需要知道最终由谁处理。

## 2. 核心角色
- **Handler**：处理者抽象，保存下一个处理者的引用。
- **ConcreteHandler**：具体处理者，判断是否处理请求；不能处理时交给下一个节点。
- **Client**：组装处理链并发起请求。

## 3. 适用场景
- 请假、报销、审批等逐级处理。
- HTTP 过滤器、中间件、日志处理链。
- 多个规则依次尝试处理同一请求。

## 4. Java Demo
```java
abstract class Approver {
    protected Approver next;

    public Approver setNext(Approver next) {
        this.next = next;
        return next;
    }

    public abstract void approve(int days);
}

class TeamLeader extends Approver {
    public void approve(int days) {
        if (days <= 2) System.out.println("组长批准：" + days + "天");
        else if (next != null) next.approve(days);
        else System.out.println("无人可处理");
    }
}

class Manager extends Approver {
    public void approve(int days) {
        if (days <= 5) System.out.println("经理批准：" + days + "天");
        else if (next != null) next.approve(days);
        else System.out.println("无人可处理");
    }
}

class Director extends Approver {
    public void approve(int days) {
        if (days <= 10) System.out.println("总监批准：" + days + "天");
        else System.out.println("申请天数过长，拒绝");
    }
}

public class ChainDemo {
    public static void main(String[] args) {
        Approver leader = new TeamLeader();
        leader.setNext(new Manager()).setNext(new Director());
        leader.approve(4);
    }
}
```

## 5. 执行结果
```text
经理批准：4天
```

## 6. 优缺点
- 优点：请求发送者与处理者解耦；可动态调整链路；新增处理者较方便。
- 缺点：请求可能无人处理；链过长会增加排查难度；处理顺序影响结果。

## 7. 一句话总结
**把多个处理者串起来，让请求沿着链逐个寻找合适的处理者。**
