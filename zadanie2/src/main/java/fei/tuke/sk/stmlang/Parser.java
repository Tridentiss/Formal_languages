package fei.tuke.sk.stmlang;

import java.io.IOException;
import java.util.Set;

public class Parser {
    private final Lexer lexer;
    private Token symbol;
    private StateMachineDefinition definition;

    public Parser(Lexer lexer) throws IOException {
        this.lexer = lexer;
    }

    public StateMachineDefinition stateMachine() throws IOException {
        definition = new StateMachineDefinition();
        var first = Set.of(
                TokenType.COMMANDS,
                TokenType.EVENTS,
                TokenType.RESET_COMMANDS,
                TokenType.STATE);
        consume();
        while (first.contains(symbol.tokenType())) {
            switch (symbol.tokenType()) {
                case COMMANDS -> commands();
                case EVENTS -> events();
                case RESET_COMMANDS -> resetCommands();
                case STATE -> state();
            }
        }
        match(TokenType.EOF);
        return definition;
    }


    private void state() throws IOException {

        System.out.println(symbol);

        match(TokenType.STATE);
        String stateName;
        StateDefinition stateDefinition;
        stateName = symbol.attribute();
        match(TokenType.IDENTIFIER);
        match(TokenType.OPEN_BRACE);
        System.out.println(symbol);
        stateDefinition = new StateDefinition();

        if (symbol.tokenType() == TokenType.ACTIONS) {

            System.out.println(symbol);
            consume();
            match(TokenType.SQARE_OPEN_BRACE);

            // Spracovanie akcií pre daný stav
            while (symbol.tokenType().equals(TokenType.IDENTIFIER)) {
                stateDefinition.addAction(symbol.attribute());
                consume();
            }

            match(TokenType.SQUARE_CLOSE_BRACE);
            System.out.println("////////////////" + stateDefinition.getActions());
        }

        // Spracovanie prechodov pre daný stav
        while (symbol.tokenType() == TokenType.IDENTIFIER) {
            String transitionCommand = symbol.attribute();

            System.out.println(transitionCommand);

            consume();
            match(TokenType.ARROW); // Očakávame šípku '-->'
            String targetState = symbol.attribute();

            System.out.println(targetState);
            consume();

            stateDefinition.addTransition(new TransitionDefinition(transitionCommand, targetState));
        }

        System.out.println(stateDefinition.getTransitions());

        match(TokenType.CLOSE_BRACE); // Očakávame zatváraciu zátvorku '}'
        // Pridanie stavu do definície stavového automatu
        definition.addState(stateName, stateDefinition);
    }

    private void commands() throws IOException {
        match(TokenType.COMMANDS);
        consume();
        while (symbol.tokenType() != TokenType.CLOSE_BRACE) {
            String commandName = symbol.attribute();
            if (symbol.tokenType() == TokenType.IDENTIFIER) {
                consume();
                Character commandValue = symbol.attribute().charAt(0);
                match(TokenType.CHAR_LITERAL);
                definition.addCommand(commandName, commandValue); // Pridáme príkaz s hodnotou
            }else{
                // add
            }
        }
        match(TokenType.CLOSE_BRACE);
        System.out.println(definition.getCommands());
    }

    private void events() throws IOException {
        match(TokenType.EVENTS); // Očakávame token EVENTS
        match(TokenType.OPEN_BRACE);
        // Prechádzanie obsahu sekcie udalostí
        while (symbol.tokenType() != TokenType.CLOSE_BRACE) {
            // Očakávame názov udalosti
            if (symbol.tokenType() == TokenType.IDENTIFIER) {
                String eventName = symbol.attribute();
                consume();
                match(TokenType.EQUALS); // Očakávame rovná sa '='
                char eventValue = symbol.attribute().charAt(0);
                match(TokenType.CHAR_LITERAL);
                definition.addEvent(eventName, eventValue);
                System.out.println("Event name: " + eventName + "Event value: " + eventValue);
                if (symbol.tokenType() == TokenType.CLOSE_BRACE ){
                    break;
                }
            }
        }
        match(TokenType.CLOSE_BRACE);
        System.out.println(definition.getEvents());
    }


    private void resetCommands() throws IOException {
        match(TokenType.RESET_COMMANDS);
        consume();
        while (symbol.tokenType() != TokenType.CLOSE_BRACE) {
            String resetCommandName = symbol.attribute();
            consume(); // Prejdeme na nasledujúci token
            definition.addResetCommands(resetCommandName);
        }
        match(TokenType.CLOSE_BRACE);
        System.out.println(definition.getResetCommands());
    }



    private void match(TokenType expectedSymbol) throws IOException {
        if (symbol.tokenType() == expectedSymbol) {
            consume(); // Zavolanie consume iba v prípade, že symbol zodpovedá očakávanému symbolu
        } else {
            throw new StateMachineException("Syntax error: Expected " + expectedSymbol + ", but found " + symbol.tokenType());
        }
    }

    private void consume() throws IOException {
        symbol = lexer.nextToken();
        if (symbol == null) { // Ak sme dosiahli koniec súboru, nezabudnime to ošetriť
            throw new IOException("Unexpected end of file");
        }
        //System.out.println("Current token: " + symbol);
    }

}
