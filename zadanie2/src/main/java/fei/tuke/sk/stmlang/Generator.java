package fei.tuke.sk.stmlang;

import java.io.IOException;
import java.io.Writer;

public class Generator {

    private final StateMachineDefinition stateMachine;
    private final Writer writer;

    public Generator(StateMachineDefinition stateMachine, Writer writer) {
        this.stateMachine = stateMachine;
        this.writer = writer;
    }

    public void generateCode() throws IOException {
        writeHeader();
        writeStateMethods();
        writeMainMethod();
        writer.flush();
    }

    private void writeHeader() throws IOException {
        writer.write("#include \"common.h\"\n\n");
        for (var stateName : stateMachine.getStates().entrySet()) {
            String string =  stateName.getKey();
            writer.write("void state_"+string+"();\n");
        }
        writer.write("\n");
    }

    private void writeStateMethods() throws IOException {
        for (String stateName : stateMachine.getStates().keySet()) {
            writeStateMethod(stateName);
        }
    }

    private void writeStateMethod(String stateName) throws IOException {
        writer.write("void state_" + stateName + "() {\n");
        StateDefinition state = stateMachine.getStates().get(stateName);
        Character vlaue_to_instill;
        for (String action : state.getActions()) {
            writer.write("\tsend_event('" + stateMachine.getEvents().get(action) + "');\n");
        }

        writer.write("\tchar ev;\n");
        writer.write("\twhile (ev = read_command()) {\n");
        writer.write("\t\tswitch (ev) {\n");
        for (TransitionDefinition transition : state.getTransitions()) {
            writer.write("\t\t\tcase '"+ stateMachine.getCommands().get(transition.getCommandName())+"':\n");
            writer.write("\t\t\t\treturn state_" + transition.getTargetName() + "();\n");
        }
        for (String resetCommand : stateMachine.getResetCommands()) {
            writer.write("\t\t\tcase '"+ stateMachine.getCommands().get(resetCommand)+"':\n");
            writer.write("\t\t\t\treturn state_" + stateMachine.getInitialStateName() + "();\n");
        }
        writer.write("\t\t}\n");
        writer.write("\t}\n");
        writer.write("}\n\n");
    }

    private void writeMainMethod() throws IOException {
        writer.write("void main() {\n");
        writer.write("\tstate_" + stateMachine.getInitialStateName() + "();\n");
        writer.write("}\n");
    }
}
