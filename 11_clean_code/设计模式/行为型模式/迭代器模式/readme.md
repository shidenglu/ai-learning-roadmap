# 迭代器模式（Iterator）

## 1. 定义
提供一种统一方式顺序访问聚合对象中的元素，而不暴露集合内部的存储结构。

## 2. 核心角色
- **Iterator**：迭代器接口，定义遍历操作。
- **ConcreteIterator**：具体迭代器，记录当前位置。
- **Aggregate**：聚合对象接口，负责创建迭代器。
- **ConcreteAggregate**：具体集合，保存元素。

## 3. 适用场景
- 需要统一遍历不同类型的集合。
- 希望隐藏集合内部结构。
- 自定义容器或树结构的遍历。

## 4. Java Demo
```java
import java.util.ArrayList;
import java.util.List;

interface MyIterator<T> {
    boolean hasNext();
    T next();
}

class NameCollection {
    private final List<String> names = new ArrayList<>();

    void add(String name) { names.add(name); }

    MyIterator<String> iterator() {
        return new MyIterator<String>() {
            private int index = 0;

            public boolean hasNext() {
                return index < names.size();
            }

            public String next() {
                return names.get(index++);
            }
        };
    }
}

public class IteratorDemo {
    public static void main(String[] args) {
        NameCollection collection = new NameCollection();
        collection.add("Alice");
        collection.add("Bob");

        MyIterator<String> it = collection.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }
}
```

## 5. 执行结果
```text
Alice
Bob
```

## 6. 优缺点
- 优点：遍历逻辑与集合结构分离；统一访问接口。
- 缺点：简单集合中可能显得冗余；并发修改时需要定义一致性策略。

## 7. 一句话总结
**用迭代器遍历集合，不必知道集合内部如何组织数据。**
