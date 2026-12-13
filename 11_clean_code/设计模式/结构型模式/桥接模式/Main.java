// 实现接口
interface OS {
    void runDriver();
}

// 具体实现：Linux
class Linux implements OS {
    public void runDriver() {
        System.out.println("Linux 驱动运行");
    }
}

// 具体实现：RTOS
class RTOS implements OS {
    public void runDriver() {
        System.out.println("RTOS 驱动运行");
    }
}

// 抽象部分
abstract class Device {
    protected OS os;

    public Device(OS os) {
        this.os = os;
    }

    abstract void start();
}

// 扩展抽象：UART
class UART extends Device {

    public UART(OS os) {
        super(os);
    }

    public void start() {
        System.out.println("启动 UART 设备");
        os.runDriver();
    }
}

// 扩展抽象：SPI
class SPI extends Device {

    public SPI(OS os) {
        super(os);
    }

    public void start() {
        System.out.println("启动 SPI 设备");
        os.runDriver();
    }
}

public class Main {
    public static void main(String[] args) {

        Device device1 = new UART(new Linux());
        Device device2 = new SPI(new RTOS());

        device1.start();
        device2.start();
    }
}