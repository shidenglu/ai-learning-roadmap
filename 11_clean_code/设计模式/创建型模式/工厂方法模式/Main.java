// 抽象产品
interface Device {
    void start();
}

// 具体产品：UART设备
class UARTDevice implements Device {
    public void start() {
        System.out.println("启动 UART 设备");
    }
}

// 具体产品：SPI设备
class SPIDevice implements Device {
    public void start() {
        System.out.println("启动 SPI 设备");
    }
}

// 抽象工厂
interface DeviceFactory {
    Device createDevice();
}

// UART工厂
class UARTFactory implements DeviceFactory {
    public Device createDevice() {
        return new UARTDevice();
    }
}

// SPI工厂
class SPIFactory implements DeviceFactory {
    public Device createDevice() {
        return new SPIDevice();
    }
}

public class factoryMethod {
    public static void main(String[] args) {

        DeviceFactory factory = new UARTFactory();

        Device device = factory.createDevice();

        device.start();
    }
}