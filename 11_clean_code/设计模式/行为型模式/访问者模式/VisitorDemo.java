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