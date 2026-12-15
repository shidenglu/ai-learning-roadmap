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