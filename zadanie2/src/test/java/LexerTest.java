import fei.tuke.sk.stmlang.*;

import org.junit.Test;

import java.io.IOException;
import java.io.StringReader;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

public class LexerTest {

    @Test
    public void testNextTokenCommandKeyword() throws IOException {
        StringReader reader = new StringReader("commands");
        Lexer lexer = new Lexer(reader);
        Token token = lexer.nextToken();
        assertEquals(TokenType.COMMANDS, token.tokenType());
    }

    @Test
    public void testNextTokenIdentifier() throws IOException {
        StringReader reader = new StringReader("airConditioning");
        Lexer lexer = new Lexer(reader);
        Token token = lexer.nextToken();
        assertEquals(TokenType.IDENTIFIER, token.tokenType());
    }

    @Test
    public void testNextTokenOpenBrace() throws IOException {
        StringReader reader = new StringReader("{");
        Lexer lexer = new Lexer(reader);
        Token token = lexer.nextToken();
        assertEquals(TokenType.OPEN_BRACE, token.tokenType());
    }

    @Test
    public void testNextTokenCloseBrace() throws IOException {
        StringReader reader = new StringReader("}");
        Lexer lexer = new Lexer(reader);
        Token token = lexer.nextToken();
        assertEquals(TokenType.CLOSE_BRACE, token.tokenType());
    }

    @Test
    public void testNextTokenCharLiteral() throws IOException {
        StringReader reader = new StringReader("'A'");
        Lexer lexer = new Lexer(reader);
        Token token = lexer.nextToken();
        assertEquals(TokenType.CHAR_LITERAL, token.tokenType());
    }

    @Test
    public void testNextTokenArrow() throws IOException {
        StringReader reader = new StringReader("-->");
        Lexer lexer = new Lexer(reader);
        Token token = lexer.nextToken();
        assertEquals(TokenType.ARROW, token.tokenType());
    }

    @Test
    public void testNextTokenEOF() throws IOException {
        StringReader reader = new StringReader("");
        Lexer lexer = new Lexer(reader);
        Token token = lexer.nextToken();
        assertEquals(TokenType.EOF, token.tokenType());
    }

    @Test
    public void testNextTokenInvalidCharacter() throws IOException {
        StringReader reader = new StringReader("@");
        Lexer lexer = new Lexer(reader);
        assertThrows(IOException.class, () -> lexer.nextToken());
    }


    @Test
    public void testNextTokenSquareBraces() throws IOException {
        StringReader reader = new StringReader("[]");
        Lexer lexer = new Lexer(reader);
        Token token1 = lexer.nextToken();
        Token token2 = lexer.nextToken();
        assertEquals(TokenType.SQARE_OPEN_BRACE, token1.tokenType());
        assertEquals(TokenType.SQUARE_CLOSE_BRACE, token2.tokenType());
    }

    @Test
    public void testNextTokenIdentifierWithNumbers() throws IOException {
        StringReader reader = new StringReader("variable123");
        Lexer lexer = new Lexer(reader);
        Token token = lexer.nextToken();
        assertEquals(TokenType.IDENTIFIER, token.tokenType());
        assertEquals("variable123", token.attribute());
    }


}
