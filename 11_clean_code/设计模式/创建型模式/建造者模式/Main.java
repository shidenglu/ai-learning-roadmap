class Device {

    private String name;
    private long address;
    private int dmaChannel;
    private int interrupt;

    private Device(Builder builder) {
        this.name = builder.name;
        this.address = builder.address;
        this.dmaChannel = builder.dmaChannel;
        this.interrupt = builder.interrupt;
    }

    public void show() {
        System.out.println("设备名称：" + name);
        System.out.println("寄存器地址：" + address);
        System.out.println("DMA通道：" + dmaChannel);
        System.out.println("中断号：" + interrupt);
    }

    // 建造者
    static class Builder {

        private String name;
        private long address;
        private int dmaChannel;
        private int interrupt;

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder address(long address) {
            this.address = address;
            return this;
        }

        public Builder dmaChannel(int dmaChannel) {
            this.dmaChannel = dmaChannel;
            return this;
        }

        public Builder interrupt(int interrupt) {
            this.interrupt = interrupt;
            return this;
        }

        public Device build() {
            return new Device(this);
        }
    }
}

public class Main {
    public static void main(String[] args) {

        Device device = new Device.Builder()
                .name("UART1")
                .address(0x40000000L)
                .dmaChannel(2)
                .interrupt(35)
                .build();

        device.show();
    }
}