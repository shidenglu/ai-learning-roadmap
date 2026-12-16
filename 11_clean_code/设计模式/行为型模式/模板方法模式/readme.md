# 模板方法模式（Template Method）

## 1. 定义
在父类中定义算法的固定步骤，将部分步骤延迟到子类实现，使子类可以改变特定步骤而不改变算法整体结构。

## 2. 核心角色
- **AbstractClass**：抽象类，定义模板方法和可变步骤。
- **ConcreteClass**：具体子类，实现模板中的可变步骤。

## 3. 适用场景
- 固定流程但部分步骤不同的业务。
- 数据导入、文件处理、测试流程。
- 框架定义流程，业务子类补充细节。

## 4. Java Demo
```java
abstract class DataProcessor {
    // 模板方法：固定处理顺序
    public final void process() {
        readData();
        transformData();
        saveData();
    }

    protected abstract void readData();
    protected abstract void transformData();

    protected void saveData() {
        System.out.println("保存处理结果");
    }
}

class CsvProcessor extends DataProcessor {
    protected void readData() {
        System.out.println("读取 CSV 文件");
    }

    protected void transformData() {
        System.out.println("解析 CSV 数据");
    }
}

class JsonProcessor extends DataProcessor {
    protected void readData() {
        System.out.println("读取 JSON 文件");
    }

    protected void transformData() {
        System.out.println("解析 JSON 数据");
    }
}

public class TemplateMethodDemo {
    public static void main(String[] args) {
        DataProcessor processor = new CsvProcessor();
        processor.process();
    }
}
```

## 5. 执行结果
```text
读取 CSV 文件
解析 CSV 数据
保存处理结果
```

## 6. 优缺点
- 优点：复用固定流程；将变化点交给子类实现。
- 缺点：依赖继承；父类流程调整可能影响所有子类。

## 7. 一句话总结
**父类规定算法骨架，子类实现其中可变化的步骤。**
