import java.util.ArrayList;
import java.util.List;

// 统一组件接口
interface DeviceNode {
    void show();
}

// 叶子节点：具体设备
class Device implements DeviceNode {

    private String name;

    public Device(String name) {
        this.name = name;
    }

    public void show() {
        System.out.println("设备：" + name);
    }
}

// 组合节点：设备分组
class DeviceGroup implements DeviceNode {

    private String name;
    private List<DeviceNode> children = new ArrayList<>();

    public DeviceGroup(String name) {
        this.name = name;
    }

    public void add(DeviceNode node) {
        children.add(node);
    }

    public void show() {
        System.out.println("设备分组：" + name);

        for (DeviceNode node : children) {
            node.show();
        }
    }
}

public class Main {
    public static void main(String[] args) {

        DeviceGroup root = new DeviceGroup("嵌入式系统");

        DeviceGroup serial = new DeviceGroup("串口设备");

        serial.add(new Device("UART1"));
        serial.add(new Device("UART2"));

        DeviceGroup network = new DeviceGroup("网络设备");
        network.add(new Device("ETH0"));

        root.add(serial);
        root.add(network);

        root.show();
    }
}