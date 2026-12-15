# 备忘录模式（Memento）

## 1. 定义
在不破坏对象封装性的前提下，捕获并保存对象某一时刻的内部状态，以便之后恢复。

## 2. 核心角色
- **Originator**：发起人，创建备忘录并根据备忘录恢复状态。
- **Memento**：备忘录，保存状态；通常限制外部直接访问其内容。
- **Caretaker**：管理备忘录的保存与取用，不修改备忘录内容。

## 3. 适用场景
- 文本编辑器撤销、游戏存档。
- 配置快照、流程状态回滚。
- 需要恢复对象历史状态的功能。

## 4. Java Demo
```java
class Memento {
    private final String text;

    Memento(String text) { this.text = text; }

    String getText() { return text; }
}

class Editor {
    private String text = "";

    void write(String value) { text += value; }
    String getText() { return text; }

    Memento save() { return new Memento(text); }

    void restore(Memento memento) {
        text = memento.getText();
    }
}

public class MementoDemo {
    public static void main(String[] args) {
        Editor editor = new Editor();
        editor.write("Hello");
        Memento snapshot = editor.save();

        editor.write(" World");
        System.out.println(editor.getText());

        editor.restore(snapshot);
        System.out.println(editor.getText());
    }
}
```

## 5. 执行结果
```text
Hello World
Hello
```

## 6. 优缺点
- 优点：支持状态恢复；不必向外暴露对象内部状态。
- 缺点：频繁快照会占用较多内存；复杂对象的深拷贝成本较高。

## 7. 一句话总结
**把对象某一时刻的状态保存下来，需要时再恢复。**
