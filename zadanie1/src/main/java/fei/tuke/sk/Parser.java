package fei.tuke.sk;

import java.io.IOException;

public class Parser {
    private final Lexer lexer;
    private Token symbol;

    public Parser(Lexer lexer) {
        this.lexer = lexer;
        consume(); // Initialize the first token
    }

    public long statement() {
        long result = expr();

        // Consume tokens until Token.EOF is encountered
        while (symbol != Token.EOF) {
            consume();
        }

        return result;
    }

    private long expr() {
        long value = mul(); // Start with the highest precedence operator

        while (symbol == Token.PLUS || symbol == Token.MINUS) {
            Token op = symbol;
            consume(); // Consume the operator token

            if (op == Token.PLUS) {
                value += mul();
            } else {
                value -= mul();
            }
        }

        return value;
    }

    private long pow() {
        long value = term(); // Start with the next precedence level

        while (symbol == Token.POW) {
            consume(); // Consume the power operator
            value = (long) Math.pow(value, pow()); // Apply the power operation
        }

        return value;
    }

    private long mul() throws CalculatorException{
        long value = pow(); // Start with the next precedence level

        while (symbol == Token.MUL || symbol == Token.DIV) {
            Token op = symbol;
            consume(); // Consume the operator token

            if (op == Token.MUL) {
                value *= pow();
            } else {
                //value /= pow();
                long divisor = pow();
                if (divisor == 0) {
                    throw new CalculatorException("Division by zero is not allowed");
                }
                value /= divisor;
            }
        }

        return value;
    }

    private long term() {
        long value;
        if (symbol == Token.LPAR) {
            consume(); // Consume the left parenthesis
            value = expr(); // Parse the expression inside the parentheses
            match(Token.RPAR); // Ensure that a right parenthesis follows
        } else if (symbol == Token.NUMBER) {
            value = lexer.getValue(); // Get the value from the lexer
            consume(); // Consume the number token
        } else {
            throw new CalculatorException("Error parsing statement: " + symbol);
        }
        return value;
    }

    private void match(Token expectedSymbol) {
        if (symbol == expectedSymbol) {
            consume(); // Consume the expected token
        } else {
            throw new CalculatorException("Error parsing statement: " + symbol);
        }
    }

    private void consume() {
        try {
            symbol = lexer.nextToken(); // Consume the next token from the lexer
        } catch (IOException e) {
            throw new CalculatorException("Error parsing statement: " + symbol, e);
        }
    }
}
