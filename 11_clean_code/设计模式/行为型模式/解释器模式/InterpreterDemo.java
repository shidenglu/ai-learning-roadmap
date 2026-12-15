interface Expression {
    int interpret();
}

class NumberExpression implements Expression {
    private final int value;

    NumberExpression(int value) { this.value = value; }

    public int interpret() { return value; }
}

class AddExpression implements Expression {
    private final Expression left;
    private final Expression right;

    AddExpression(Expression left, Expression right) {
        this.left = left;
        this.right = right;
    }

    public int interpret() {
        return left.interpret() + right.interpret();
    }
}

public class InterpreterDemo {
    public static void main(String[] args) {
        // 表达式：(10 + 20) + 5
        Expression expression = new AddExpression(
            new AddExpression(new NumberExpression(10),
                              new NumberExpression(20)),
            new NumberExpression(5)
        );

        System.out.println(expression.interpret());
    }
}