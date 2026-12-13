// 抽象组件
interface Driver {
    void execute();
}

// 基础驱动
class UARTDriver implements Driver {
    public void execute() {
        System.out.println("UART 驱动执行");
    }
}

// 抽象装饰器
abstract class DriverDecorator implements Driver {

    protected Driver driver;

    public DriverDecorator(Driver driver) {
        this.driver = driver;
    }
}

// 日志装饰器
class LogDecorator extends DriverDecorator {

    public LogDecorator(Driver driver) {
        super(driver);
    }

    public void execute() {
        System.out.println("记录驱动日志");
        driver.execute();
    }
}

// DMA装饰器
class DMADecorator extends DriverDecorator {

    public DMADecorator(Driver driver) {
        super(driver);
    }

    public void execute() {
        System.out.println("初始化 DMA");
        driver.execute();
    }
}

public class Main {
    public static void main(String[] args) {

        Driver driver = new UARTDriver();

        // 动态增加日志功能
        driver = new LogDecorator(driver);

        // 动态增加DMA功能
        driver = new DMADecorator(driver);

        driver.execute();
    }
}