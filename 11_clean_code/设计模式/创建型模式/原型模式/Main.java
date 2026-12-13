class Device implements Cloneable {

    private String name;
    private int baudRate;

    public Device(String name, int baudRate) {
        this.name = name;
        this.baudRate = baudRate;
    }

    // 克隆对象
    @Override
    public Device clone() {
        try {
            return (Device) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public void setName(String name) {
        this.name = name;
    }

    public void show() {
        System.out.println(
                "设备名称：" + name + "，波特率：" + baudRate
        );
    }
}

public class Main {
    public static void main(String[] args) {

        // 创建原型对象
        Device device1 = new Device("UART1", 115200);

        // 克隆对象
        Device device2 = device1.clone();

        // 修改克隆对象
        device2.setName("UART2");

        device1.show();
        device2.show();
    }
}