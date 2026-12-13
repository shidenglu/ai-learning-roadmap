// 抽象产品：CPU
interface CPU {
    void run();
}

// 抽象产品：内存
interface Memory {
    void init();
}

// ARM CPU
class ARMCPU implements CPU {
    public void run() {
        System.out.println("ARM CPU 运行");
    }
}

// ARM Memory
class ARMMemory implements Memory {
    public void init() {
        System.out.println("ARM 内存初始化");
    }
}

// RISC-V CPU
class RiscvCPU implements CPU {
    public void run() {
        System.out.println("RISC-V CPU 运行");
    }
}

// RISC-V Memory
class RISCVMemory implements Memory {
    public void init() {
        System.out.println("RISC-V 内存初始化");
    }
}

// 抽象工厂
interface PlatformFactory {
    CPU createCPU();
    Memory createMemory();
}

// ARM平台工厂
class ARMFactory implements PlatformFactory {
    public CPU createCPU() {
        return new ARMCPU();
    }

    public Memory createMemory() {
        return new ARMMemory();
    }
}

// RISC-V平台工厂
class RISCVFactory implements PlatformFactory {
    public CPU createCPU() {
        return new RiscvCPU();
    }

    public Memory createMemory() {
        return new RISCVMemory();
    }
}

public class Main {
    public static void main(String[] args) {

        PlatformFactory factory = new ARMFactory();

        CPU cpu = factory.createCPU();
        Memory memory = factory.createMemory();

        cpu.run();
        memory.init();
    }
}