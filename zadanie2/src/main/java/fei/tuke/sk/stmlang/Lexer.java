package fei.tuke.sk.stmlang;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.util.HashMap;
import java.util.Map;

public class Lexer {
    private static final Map<String, TokenType> keywords = new HashMap<>();
    static {
        // Inicializácia kľúčových slov
        keywords.put("commands", TokenType.COMMANDS);
        keywords.put("resetCommands", TokenType.RESET_COMMANDS);
        keywords.put("events", TokenType.EVENTS);
        keywords.put("state", TokenType.STATE);
        keywords.put("actions", TokenType.ACTIONS);
    }

    private final BufferedReader reader;
    private int peek = ' ';

    public Lexer(Reader reader) {
        this.reader = new BufferedReader(reader);
    }

    public Token nextToken() throws IOException {
        skipWhitespaceAndNewlines();

        if (peek == -1) {
            return new Token(TokenType.EOF);
        }

        if (Character.isLetter(peek)) {
            StringBuilder sb = new StringBuilder();
            while (Character.isLetterOrDigit(peek) || peek == '_') {
                sb.append((char) peek);
                //System.out.println((char) peek);
                peek = reader.read();
            }
            String name = sb.toString();

            TokenType tokenType = keywords.getOrDefault(name, TokenType.IDENTIFIER);
            //System.out.println(name + " " + tokenType);
            return new Token(tokenType, name);
        }

        switch (peek) {
            case '{':
                peek = reader.read();
                return new Token(TokenType.OPEN_BRACE, "{");
            case '}':
                peek = reader.read();
                return new Token(TokenType.CLOSE_BRACE, "}");
            case '[':
                peek = reader.read();
                return new Token(TokenType.SQARE_OPEN_BRACE, "[");
            case ']':
                peek = reader.read();
                return new Token(TokenType.SQUARE_CLOSE_BRACE, "]");
            case '=':
                peek = reader.read();
                return new Token(TokenType.EQUALS, "=");
            case '-':
                peek = reader.read();
                if (peek == '-') {
                    peek = reader.read();
                    if (peek == '>') {
                        peek = reader.read();
                        return new Token(TokenType.ARROW, "-->");
                    }
                }else {
                    throw new IOException("Unexpected character: '-'");
                }
            case '\'':
                peek = reader.read();
                if (Character.isLetterOrDigit(peek)) {
                    char value = (char) peek;
                    peek = reader.read();
                    if (peek == '\'') {
                        peek = reader.read();
                        return new Token(TokenType.CHAR_LITERAL, String.valueOf(value));
                    } else {
                        throw new IOException("Invalid character literal");
                    }
                } else {
                    throw new IOException("Invalid character literal");
                }
            default:
                throw new IOException("Unexpected character: " + (char) peek);
        }
    }



    private void skipWhitespaceAndNewlines() throws IOException {
        while (Character.isWhitespace(peek) || peek == '\n' || peek == '\r') {
            peek = reader.read();
        }
    }
}
