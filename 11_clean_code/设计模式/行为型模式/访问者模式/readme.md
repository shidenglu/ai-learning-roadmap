# 访问者模式（Visitor）

## 1. 定义
在不改变元素类结构的前提下，为元素结构增加新的操作。把操作封装到访问者对象中。

## 2. 核心角色
- **Visitor**：访问者接口，为不同元素类型声明访问方法。
- **ConcreteVisitor**：具体访问者，实现具体操作。
- **Element**：元素接口，声明 `accept`。
- **ConcreteElement**：具体元素，在 `accept` 中调用访问者对应方法。
- **ObjectStructure**：对象结构，管理元素集合（可选）。

## 3. 适用场景
- 对固定对象结构执行多种独立操作。
- 编译器 AST 的类型检查、代码生成等操作。
- 报表、导出、统计等功能需要不断增加，而元素类型相对稳定。

## 4. Java Demo
```java
interface Visitor {
    void visit(Book book);
    void visit(Fruit fruit);
}

interface Element {
    void accept(Visitor visitor);
}

class Book implements Element {
    private final double price;

    Book(double price) { this.price = price; }
    double getPrice() { return price; }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}

class Fruit implements Element {
    private final double weight;
    private final double pricePerKg;

    Fruit(double weight, double pricePerKg) {
        this.weight = weight;
        this.pricePerKg = pricePerKg;
    }

    double getWeight() { return weight; }
    double getPricePerKg() { return pricePerKg; }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}

class PriceVisitor implements Visitor {
    public void visit(Book book) {
        System.out.println("图书价格：" + book.getPrice());
    }

    public void visit(Fruit fruit) {
        System.out.println("水果价格：" +
            fruit.getWeight() * fruit.getPricePerKg());
    }
}

public class VisitorDemo {
    public static void main(String[] args) {
        Visitor visitor = new PriceVisitor();
        Element[] elements = {
            new Book(58.0),
            new Fruit(2.0, 12.5)
        };

        for (Element element : elements) {
            element.accept(visitor);
        }
    }
}
```

## 5. 执行结果
```text
图书价格：58.0
水果价格：25.0
```

## 6. 优缺点
- 优点：新增操作方便；操作逻辑集中在访问者中。
- 缺点：新增元素类型困难，需要修改访问者接口及其实现；结构较复杂。

## 7. 一句话总结
**把对对象结构的操作抽离成访问者，在不修改元素类的情况下增加新操作。**
