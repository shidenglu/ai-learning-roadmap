// 抽象主题
interface Driver {
    void start();
}

// 真实对象
class RealDriver implements Driver {

    public void start() {
        System.out.println("真实驱动启动");
    }
}

// 代理对象
class DriverProxy implements Driver {

    private RealDriver driver = new RealDriver();

    public void start() {

        // 访问前处理
        System.out.println("检查设备访问权限");

        // 调用真实对象
        driver.start();

        // 访问后处理
        System.out.println("记录设备启动日志");
    }
}

public class Main {
    public static void main(String[] args) {

        Driver driver = new DriverProxy();

        driver.start();
    }
}