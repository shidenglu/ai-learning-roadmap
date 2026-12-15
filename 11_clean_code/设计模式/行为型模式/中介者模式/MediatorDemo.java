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