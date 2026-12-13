class DeviceManager {

    // 1. 创建唯一实例
    private static final DeviceManager instance =
            new DeviceManager();

    // 2. 私有构造方法
    private DeviceManager() {
        System.out.println("DeviceManager 初始化");
    }

    // 3. 提供全局访问入口
    public static DeviceManager getInstance() {
        return instance;
    }

    public void startDevice() {
        System.out.println("启动设备");
    }
}

public class Main {
    public static void main(String[] args) {

        DeviceManager manager1 =
                DeviceManager.getInstance();

        DeviceManager manager2 =
                DeviceManager.getInstance();

        manager1.startDevice();

        System.out.println(manager1 == manager2);
    }
}