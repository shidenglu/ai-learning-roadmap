import java.util.HashMap;
import java.util.Map;

// 享元对象
class DeviceType {

    private String typeName;

    public DeviceType(String typeName) {
        this.typeName = typeName;
    }

    public void show(int deviceId) {
        System.out.println(
                "设备编号：" + deviceId +
                "，设备类型：" + typeName
        );
    }
}

// 享元工厂
class DeviceTypeFactory {

    private static Map<String, DeviceType> pool =
            new HashMap<>();

    public static DeviceType getDeviceType(String type) {

        if (!pool.containsKey(type)) {
            pool.put(type, new DeviceType(type));
        }

        return pool.get(type);
    }
}

public class Main {
    public static void main(String[] args) {

        DeviceType uart1 =
                DeviceTypeFactory.getDeviceType("UART");

        DeviceType uart2 =
                DeviceTypeFactory.getDeviceType("UART");

        uart1.show(1);
        uart2.show(2);

        System.out.println(uart1 == uart2);
    }
}