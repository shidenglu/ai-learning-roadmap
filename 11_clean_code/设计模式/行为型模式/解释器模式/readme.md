# 解释器模式（Interpreter）

## 1. 定义
为某种语言定义文法表示，并提供解释器来解释该语言中的句子。通常用于规模较小、规则相对稳定的表达式语言。

## 2. 核心角色
- **AbstractExpression**：表达式抽象，定义解释接口。
- **TerminalExpression**：终结符表达式，处理基本元素。
- **NonterminalExpression**：非终结符表达式，由其他表达式组合而成。
- **Context**：解释过程所需的上下文。
- **Client**：构建表达式语法树并调用解释接口。

## 3. 适用场景
- 简单规则引擎、条件表达式。
- 配置表达式、简单数学表达式。
- 领域专用语言（DSL）的轻量实现。

## 4. Java Demo
下面实现只包含数字和加法的简单表达式树：
```java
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
```

## 5. 执行结果
```text
35
```

## 6. 优缺点
- 优点：文法规则可用类表示；扩展简单语法较直观。
- 缺点：复杂文法会产生大量类；解释效率可能较低。复杂语言通常使用解析器生成工具。

## 7. 一句话总结
**把语法规则表示成对象，通过递归组合解释表达式。**
