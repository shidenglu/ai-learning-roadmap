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