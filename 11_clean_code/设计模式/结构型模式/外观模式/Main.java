// 时钟子系统
class Clock {
    public void init() {
        System.out.println("初始化时钟");
    }
}

// 内存子系统
class Memory {
    public void init() {
        System.out.println("初始化内存");
    }
}

// DMA子系统
class DMA {
    public void init() {
        System.out.println("初始化 DMA");
    }
}

// 驱动子系统
class Driver {
    public void init() {
        System.out.println("初始化驱动");
    }
}

// 外观类
class DeviceFacade {

    private Clock clock = new Clock();
    private Memory memory = new Memory();
    private DMA dma = new DMA();
    private Driver driver = new Driver();

    public void startSystem() {

        clock.init();
        memory.init();
        dma.init();
        driver.init();

        System.out.println("系统启动完成");
    }
}

public class Main {
    public static void main(String[] args) {

        DeviceFacade facade = new DeviceFacade();

        // 客户端只需要调用一个接口
        facade.startSystem();
    }
}