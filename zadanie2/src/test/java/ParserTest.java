import fei.tuke.sk.stmlang.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.StringReader;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ParserTest {
    private Lexer lexer;
    private Parser parser;

    @BeforeEach
    void setUp() throws IOException {
        StringReader reader = new StringReader("state A { }");
        lexer = new Lexer(reader);
        parser = new Parser(lexer);
    }

    @Test
    void testStateMachineParsing() throws IOException {
        StateMachineDefinition definition = parser.stateMachine();
        assertEquals(1, definition.getStates().size());
    }

    @Test
    void testStateParsing() throws IOException {
        StateMachineDefinition definition = parser.stateMachine();
        StateDefinition stateDefinition = definition.getStates().get("A");
        assertEquals(0, stateDefinition.getActions().size());
        assertEquals(0, stateDefinition.getTransitions().size());
    }

    @Test
    void testCommandParsing() throws IOException {
        StringReader reader = new StringReader("commands { cmdA 'a' }");
        lexer = new Lexer(reader);
        parser = new Parser(lexer);
        StateMachineDefinition definition = parser.stateMachine();
        assertEquals(1, definition.getCommands().size());
    }

    @Test
    void testEventParsing() throws IOException {
        StringReader reader = new StringReader("events { eventA = 'a' }");
        lexer = new Lexer(reader);
        parser = new Parser(lexer);
        StateMachineDefinition definition = parser.stateMachine();
        assertEquals(1, definition.getEvents().size());
    }

    @Test
    void testResetCommandParsing() throws IOException {
        StringReader reader = new StringReader("resetCommands { resetCmdA }");
        lexer = new Lexer(reader);
        parser = new Parser(lexer);
        StateMachineDefinition definition = parser.stateMachine();
        assertEquals(1, definition.getResetCommands().size());
    }

    @Test
    void testInvalidSyntaxThrowsException() throws IOException {
        StringReader reader = new StringReader("invalid syntax");
        lexer = new Lexer(reader);
        parser = new Parser(lexer);
        assertThrows(StateMachineException.class, () -> parser.stateMachine());
    }

    @Test
    void testMissingStateNameThrowsException() throws IOException {
        StringReader reader = new StringReader("state { }");
        lexer = new Lexer(reader);
        parser = new Parser(lexer);
        assertThrows(StateMachineException.class, () -> parser.stateMachine());
    }

    @Test
    void testMissingOpenBraceThrowsException() throws IOException {
        StringReader reader = new StringReader("state A }");
        lexer = new Lexer(reader);
        parser = new Parser(lexer);
        assertThrows(StateMachineException.class, () -> parser.stateMachine());
    }

    @Test
    void testInvalidTokenThrowsException() throws IOException {
        StringReader reader = new StringReader("&&%&*");
        lexer = new Lexer(reader);
        parser = new Parser(lexer);
        assertThrows(IOException.class, () -> parser.stateMachine());
    }

    @Test
    public void testStringLiteralCommandParsing() throws IOException {
        StringReader reader = new StringReader("commands { cmd 'h' }");
        Lexer lexer = new Lexer(reader);
        Parser parser = new Parser(lexer);
        StateMachineDefinition definition = parser.stateMachine();
        assertEquals('h', definition.getCommands().get("cmd"));
    }

}
