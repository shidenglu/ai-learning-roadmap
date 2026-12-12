# 里氏替换原则（LSP）

## 1. 定义

Liskov Substitution Principle：程序中使用父类的地方，都应该可以 transparently（透明地）替换为其子类，而不改变程序原有的正确行为。

简单来说，子类必须遵守父类定义的行为约定。

## 2. 反例：子类改变父类行为

```java
class Rectangle {
    protected int width;
    protected int height;

    public void setWidth(int width) {
        this.width = width;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public int getArea() {
        return width * height;
    }
}

class Square extends Rectangle {
    @Override
    public void setWidth(int width) {
        this.width = width;
        this.height = width;
    }

    @Override
    public void setHeight(int height) {
        this.width = height;
        this.height = height;
    }
}
```

调用方依赖矩形的宽、高可以独立设置，但 `Square` 修改其中一个值时会同时改变另一个值，破坏了原有约定。

## 3. 推荐实现：合理设计抽象

```java
abstract class Shape {
    public abstract int getArea();
}

class Rectangle extends Shape {
    private final int width;
    private final int height;

    Rectangle(int width, int height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public int getArea() {
        return width * height;
    }
}

class Square extends Shape {
    private final int side;

    Square(int side) {
        this.side = side;
    }

    @Override
    public int getArea() {
        return side * side;
    }
}
```

矩形和正方形都实现 `Shape`，但不建立不合理的继承关系。

## 4. 核心思想

继承不仅是代码复用，更重要的是行为兼容。子类不能削弱父类的约定。

**应用场景：** 类继承设计、驱动接口、设备抽象层、模块替换。
