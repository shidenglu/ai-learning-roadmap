interface Command {
    void execute();
}

class Light {
    void turnOn() { System.out.println("灯已打开"); }
    void turnOff() { System.out.println("灯已关闭"); }
}

class TurnOnCommand implements Command {
    private final Light light;

    TurnOnCommand(Light light) { this.light = light; }

    public void execute() { light.turnOn(); }
}

class TurnOffCommand implements Command {
    private final Light light;

    TurnOffCommand(Light light) { this.light = light; }

    public void execute() { light.turnOff(); }
}

class RemoteControl {
    private Command command;

    void setCommand(Command command) { this.command = command; }
    void pressButton() { command.execute(); }
}

public class CommandDemo {
    public static void main(String[] args) {
        Light light = new Light();
        RemoteControl remote = new RemoteControl();

        remote.setCommand(new TurnOnCommand(light));
        remote.pressButton();

        remote.setCommand(new TurnOffCommand(light));
        remote.pressButton();
    }
}