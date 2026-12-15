# 观察者模式（Observer）

## 1. 定义
定义对象之间的一对多依赖关系。当主题对象状态变化时，会自动通知所有订阅者。

## 2. 核心角色
- **Subject**：主题，维护观察者列表并负责通知。
- **Observer**：观察者接口，定义更新方法。
- **ConcreteObserver**：具体观察者，收到通知后执行相应行为。

## 3. 适用场景
- 消息订阅、事件通知。
- GUI 事件监听。
- 设备状态变化通知多个业务模块。

## 4. Java Demo
```java
import java.util.ArrayList;
import java.util.List;

interface Observer {
    void update(String message);
}

class Subscriber implements Observer {
    private final String name;

    Subscriber(String name) { this.name = name; }

    public void update(String message) {
        System.out.println(name + " 收到通知：" + message);
    }
}

class NewsPublisher {
    private final List<Observer> observers = new ArrayList<>();

    void subscribe(Observer observer) { observers.add(observer); }
    void unsubscribe(Observer observer) { observers.remove(observer); }

    void publish(String news) {
        for (Observer observer : observers) {
            observer.update(news);
        }
    }
}

public class ObserverDemo {
    public static void main(String[] args) {
        NewsPublisher publisher = new NewsPublisher();
        publisher.subscribe(new Subscriber("用户A"));
        publisher.subscribe(new Subscriber("用户B"));
        publisher.publish("系统将于今晚维护");
    }
}
```

## 5. 执行结果
```text
用户A 收到通知：系统将于今晚维护
用户B 收到通知：系统将于今晚维护
```

## 6. 优缺点
- 优点：主题与观察者松耦合；可动态订阅和取消订阅。
- 缺点：观察者过多时通知成本较高；复杂事件链可能难以追踪。

## 7. 一句话总结
**一个对象状态变化，自动通知所有关心它的对象。**
