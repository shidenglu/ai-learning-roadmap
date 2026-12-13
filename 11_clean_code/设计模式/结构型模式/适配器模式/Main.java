// 目标接口
interface Power5V {
    void output5V();
}

// 已有设备：输出12V
class Power12V {
    public void output12V() {
        System.out.println("输出 12V 电压");
    }
}

// 适配器
class PowerAdapter implements Power5V {

    private Power12V power12V;

    public PowerAdapter(Power12V power12V) {
        this.power12V = power12V;
    }

    public void output5V() {
        power12V.output12V();
        System.out.println("适配器将 12V 转换为 5V");
    }
}

public class Main {
    public static void main(String[] args) {

        Power5V power =
                new PowerAdapter(new Power12V());

        power.output5V();
    }
}