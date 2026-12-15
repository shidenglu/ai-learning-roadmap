# 中介者模式（Mediator）

## 1. 定义
使用一个中介者对象封装一组对象之间的交互，使对象不必彼此直接引用，从而降低耦合。

## 2. 核心角色
- **Mediator**：中介者接口，定义对象间通信方式。
- **ConcreteMediator**：具体中介者，协调各同事对象。
- **Colleague**：同事对象，持有中介者引用并通过它通信。

## 3. 适用场景
- 聊天室、消息协调中心。
- GUI 控件之间存在复杂联动。
- 多个模块需要协调，但不希望相互依赖。

## 4. Java Demo
```java
import java.util.ArrayList;
import java.util.List;

interface ChatRoom {
    void send(String message, User sender);
}

class User {
    private final String name;
    private final ChatRoom room;

    User(String name, ChatRoom room) {
        this.name = name;
        this.room = room;
    }

    void send(String message) {
        room.send(message, this);
    }

    void receive(String message) {
        System.out.println(name + " 收到：" + message);
    }

    String getName() { return name; }
}

class GroupChatRoom implements ChatRoom {
    private final List<User> users = new ArrayList<>();

    void add(User user) { users.add(user); }

    public void send(String message, User sender) {
        for (User user : users) {
            if (user != sender) {
                user.receive(sender.getName() + "：" + message);
            }
        }
    }
}

public class MediatorDemo {
    public static void main(String[] args) {
        GroupChatRoom room = new GroupChatRoom();
        User alice = new User("Alice", room);
        User bob = new User("Bob", room);
        room.add(alice);
        room.add(bob);

        alice.send("大家好");
    }
}
```

## 5. 执行结果
```text
Bob 收到：Alice：大家好
```

## 6. 优缺点
- 优点：减少对象之间的网状依赖；交互规则集中管理。
- 缺点：中介者可能变得臃肿，成为“上帝对象”。

## 7. 一句话总结
**对象不直接互相协调，而是统一通过中介者沟通。**
