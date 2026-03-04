import fei.tuke.sk.CalculatorException;
import fei.tuke.sk.Lexer;
import fei.tuke.sk.Parser;
import org.junit.jupiter.api.Test;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.StringReader;

import static org.junit.jupiter.api.Assertions.*;

public class ParserTest {

    @Test
    public void testValidExpressionAddition() {
        Reader reader = new StringReader("3+5");
        BufferedReader buffreader = new BufferedReader(reader);
        Lexer lexer = new Lexer(buffreader);
        Parser parser = new Parser(lexer);
        assertEquals(8, parser.statement());
    }

    @Test
    public void testValidExpressionSubtraction() {
        Reader reader = new StringReader("10-5-3");
        BufferedReader buffreader = new BufferedReader(reader);
        Lexer lexer = new Lexer(buffreader);
        Parser parser = new Parser(lexer);
        assertEquals(2, parser.statement());
    }

    @Test
    public void testValidExpressionSubtractionToGetNegativeResult() {
        Reader reader = new StringReader("10-5-3-8");
        BufferedReader buffreader = new BufferedReader(reader);
        Lexer lexer = new Lexer(buffreader);
        Parser parser = new Parser(lexer);
        assertEquals(-6, parser.statement());
    }

    @Test
    public void testValidExpressionMultiplication() {
        Reader reader = new StringReader("2*3");
        BufferedReader buffreader = new BufferedReader(reader);
        Lexer lexer = new Lexer(buffreader);
        Parser parser = new Parser(lexer);
        assertEquals(6, parser.statement());
    }

    @Test
    public void testValidExpressionMultipleMultiplication() {
        Reader reader = new StringReader("2*3*4");
        BufferedReader buffreader = new BufferedReader(reader);
        Lexer lexer = new Lexer(buffreader);
        Parser parser = new Parser(lexer);
        assertEquals(24, parser.statement());
    }

    @Test
    public void testValidExpressionDivision() {
        Reader reader = new StringReader("20/5");
        BufferedReader buffreader = new BufferedReader(reader);
        Lexer lexer = new Lexer(buffreader);
        Parser parser = new Parser(lexer);
        assertEquals(4, parser.statement());
    }
    @Test
    public void testValidExpressionMultipleDivision() {
        Reader reader = new StringReader("20/5/2");
        BufferedReader buffreader = new BufferedReader(reader);
        Lexer lexer = new Lexer(buffreader);
        Parser parser = new Parser(lexer);
        assertEquals(2, parser.statement());
    }

    @Test
    public void testValidExpressionPower() {
        Reader reader = new StringReader("2^3");
        BufferedReader buffreader = new BufferedReader(reader);
        Lexer lexer = new Lexer(buffreader);
        Parser parser = new Parser(lexer);
        assertEquals(8, parser.statement());
    }

    @Test
    public void testValidExpressionMixedOperators() {
        Reader reader = new StringReader("3+4*2-5/1");
        BufferedReader buffreader = new BufferedReader(reader);
        Lexer lexer = new Lexer(buffreader);
        Parser parser = new Parser(lexer);
        assertEquals(6, parser.statement());
    }

    @Test
    public void testValidExpressionParentheses() {
        Reader reader = new StringReader("(3+4)*(2-1)");
        BufferedReader buffreader = new BufferedReader(reader);
        Lexer lexer = new Lexer(buffreader);
        Parser parser = new Parser(lexer);
        assertEquals(7, parser.statement());
    }

    @Test
    public void testInvalidExpressionExtraOperators() {
        Reader reader = new StringReader("3+4*/2");
        BufferedReader buffreader = new BufferedReader(reader);
        Lexer lexer = new Lexer(buffreader);
        Parser parser = new Parser(lexer);
        assertThrows(CalculatorException.class, () -> parser.statement());
    }

    @Test
    public void testInvalidExpressionUnbalancedParentheses() {
        Reader reader = new StringReader("(3+4*2");
        BufferedReader buffreader = new BufferedReader(reader);
        Lexer lexer = new Lexer(buffreader);
        Parser parser = new Parser(lexer);
        assertThrows(CalculatorException.class, () -> parser.statement());
    }

    @Test
    public void testInvalidExpressionDivisionByZero() {
        Reader reader = new StringReader("5/0");
        BufferedReader buffreader = new BufferedReader(reader);
        Lexer lexer = new Lexer(buffreader);
        Parser parser = new Parser(lexer);
        assertThrows(CalculatorException.class, () -> parser.statement());
    }

    @Test
    public void testExpressionWithSingleNumber() {
        Reader reader = new StringReader("5");
        BufferedReader buffreader = new BufferedReader(reader);
        Lexer lexer = new Lexer(buffreader);
        Parser parser = new Parser(lexer);
        assertEquals(5, parser.statement());
    }

    @Test
    public void testValidExpressionMultiplePower() {
        Reader reader = new StringReader("2^3^2");
        BufferedReader buffreader = new BufferedReader(reader);
        Lexer lexer = new Lexer(buffreader);
        Parser parser = new Parser(lexer);
        assertEquals(512, parser.statement());
    }
}
