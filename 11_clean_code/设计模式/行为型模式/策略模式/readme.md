# 策略模式（Strategy）

## 1. 定义
定义一组可互换的算法，将每种算法封装起来，使算法能够独立于使用它的客户端变化。

## 2. 核心角色
- **Strategy**：策略接口，定义统一算法入口。
- **ConcreteStrategy**：具体策略，实现不同算法。
- **Context**：上下文，持有策略并委托执行。

## 3. 适用场景
- 多种支付方式、排序方式、压缩算法。
- 根据配置或运行条件切换算法。
- 消除大量相似的条件分支。

## 4. Java Demo
```java
interface PayStrategy {
    void pay(int amount);
}

class AlipayStrategy implements PayStrategy {
    public void pay(int amount) {
        System.out.println("支付宝支付：" + amount + "元");
    }
}

class WechatPayStrategy implements PayStrategy {
    public void pay(int amount) {
        System.out.println("微信支付：" + amount + "元");
    }
}

class PaymentContext {
    private PayStrategy strategy;

    void setStrategy(PayStrategy strategy) {
        this.strategy = strategy;
    }

    void checkout(int amount) {
        strategy.pay(amount);
    }
}

public class StrategyDemo {
    public static void main(String[] args) {
        PaymentContext context = new PaymentContext();

        context.setStrategy(new AlipayStrategy());
        context.checkout(100);

        context.setStrategy(new WechatPayStrategy());
        context.checkout(200);
    }
}
```

## 5. 执行结果
```text
支付宝支付：100元
微信支付：200元
```

## 6. 优缺点
- 优点：算法可独立扩展和替换；避免条件分支膨胀。
- 缺点：策略类数量可能增加；客户端需要选择合适策略。

## 7. 一句话总结
**把算法封装成可替换的策略对象，运行时按需切换。**
