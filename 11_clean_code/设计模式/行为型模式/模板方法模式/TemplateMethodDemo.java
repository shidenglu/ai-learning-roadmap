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