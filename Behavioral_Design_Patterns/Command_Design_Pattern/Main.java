public class Main {
    public static void main(String[] args) {
        Tv tv = new Tv();
        Command turnOnCommand = new TurnOnCommand(tv);
        Command turnOffCommand = new TurnOffCommand(tv);
        Command changeChannelCommand = new ChangeChannelCommand(tv, 1);
        RemoteControl remoteControl = new RemoteControl();
        remoteControl.setCommand(turnOnCommand);
        remoteControl.pressButton();
        remoteControl.setCommand(turnOffCommand);
        remoteControl.pressButton();
        remoteControl.setCommand(changeChannelCommand);
        remoteControl.pressButton();
    }
}