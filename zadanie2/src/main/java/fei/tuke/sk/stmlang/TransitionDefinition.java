package fei.tuke.sk.stmlang;

public class TransitionDefinition {
    private final String commandName;
    private final String targetName;

    public TransitionDefinition(String commandName, String targetName) {
        this.commandName = commandName;
        this.targetName = targetName;
    }

    public String getCommandName() {
        return commandName;
    }

    public String getTargetName() {
        return targetName;
    }
}
