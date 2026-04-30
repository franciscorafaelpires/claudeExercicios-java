
class CPU {
    public void start() { System.out.println("CPU started"); }
    public void freeze() { System.out.println("CPU frozen"); }
}

class Memory {
    public void load() { System.out.println("Memory loaded"); }
    public void dump() { System.out.println("Memory dumped"); }
}

class HardDrive {
    public void read() { System.out.println("Hard Drive read"); }
    public void write() { System.out.println("Hard Drive write"); }
}

class ComputerFacade {
    private CPU cpu = new CPU();
    private Memory memory = new Memory();
    private HardDrive hd = new HardDrive();

    public void start() {
        cpu.start();
        memory.load();
        hd.read();
    }

    public void stop() {
        hd.write();
        memory.dump();
        cpu.freeze();
    }
}

public class FacadeExample {
    public static void main(String[] args) {
        ComputerFacade computer = new ComputerFacade();
        computer.start();
        System.out.println("---");
        computer.stop();
    }
}
