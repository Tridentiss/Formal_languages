package fei.tuke.sk;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;


public class Lexer {
    private Reader input;
    private int value;
    private int current;

    public Lexer(BufferedReader reader) {
        this.input = reader;
        consume();
    }

    private void consume() {
        try {
            current = input.read();
        } catch (IOException e) {
            throw new CalculatorException("Error reading input", e);
        }
    }

    public Token nextToken() throws IOException {
        int characterCurrent = current;
        //input.mark(1);
        //input.reset();

        if (characterCurrent == '\n' || characterCurrent == -1) {
            return Token.EOF;
        } else {
            //char characterCurrent = (char) current;
            switch (current) {
                case '(':
                    consume();
                    return Token.LPAR;
                case ')':
                    consume();
                    return Token.RPAR;
                case '+':
                    consume();
                    return Token.PLUS;
                case '-':
                    consume();
                    return Token.MINUS;
                case '*':
                    consume();
                    return Token.MUL;
                case '/':
                    consume();
                    return Token.DIV;
                case '^':
                    consume();
                    return Token.POW;
                default:
                    if (Character.isDigit((char) current)) {
                        // Read the entire number and return it as a token
                        StringBuilder sb = new StringBuilder();
                        do {
                            sb.append((char) current);
                            consume();
                        } while (Character.isDigit((char) current));
                        value = Integer.parseInt(sb.toString());
                        return Token.NUMBER;
                    } else {
                        throw new RuntimeException("Invalid character: " + (char) current);
                    }
            }
        }
    }

    public int getValue() {
        return value;
    }


}
