package test;

import exceptions.TokenNotFoundException;
import org.junit.*;
import tokens.*;


public class TokenTest {
    private TokenFactory factory;
    private Token token;
    private Class<?> tokenClass;
    String expected;
    String actual;

    @Before
    public void setUp() {
        factory = new TokenFactory();
    }

    // Default tokens
    @Test
    public void testIsBlank() {
        token = factory.createToken(" ", 0, 0);
        expected = " ";
        actual = token.getText();
        Assert.assertEquals(expected, actual);

        tokenClass = token.getClass();
        Assert.assertEquals("tokens.TBlank", tokenClass.getName());
    }

    @Test
    public void testIsIdentifier() {
        token = factory.createToken("1", 0, 0);
        expected = "1";
        actual = token.getText();
        Assert.assertEquals(expected, actual);
        Assert.assertTrue(token instanceof TNumber);
    }

    @Test
    public void testGetText() {
        token = factory.createToken("variable", 0, 0);
        expected = "variable";
        actual = token.getText();
        Assert.assertEquals(expected, actual);
        Assert.assertTrue(token instanceof TIdentifier);
    }

    @Test
    public void testIsStringLiteral() {
        token = factory.createToken("\"test\"", 0, 0);
        expected = "\"test\"";
        actual = token.getText();
        Assert.assertEquals(expected, actual);
        Assert.assertTrue(token instanceof TText);
    }

    @Test
    public void testTException() {
        Assert.assertThrows(TokenNotFoundException.class, () -> {
            factory.createToken(".", 0, 0);
        });
    }

    //  if then else while read print
    @Test
    public void testGetPosition() {
        token = factory.createToken("if", 0, 0);
        expected = "line : " + 0 + ", " + "col : " + 0;
        actual = token.getPosition();
        Assert.assertEquals(expected, actual);

        tokenClass = token.getClass();
        Assert.assertEquals("tokens.TIf", tokenClass.getName());
    }

    @Test
    public void testTThen() {
        token = factory.createToken("then", 0, 0);
        expected = "then";
        actual = token.getText();
        Assert.assertEquals(expected, actual);

        tokenClass = token.getClass();
        Assert.assertEquals("tokens.TThen", tokenClass.getName());
    }

    @Test
    public void testTElse() {
        token = factory.createToken("else", 0, 0);
        expected = "else";
        actual = token.getText();
        Assert.assertEquals(expected, actual);

        tokenClass = token.getClass();
        Assert.assertEquals("tokens.TElse", tokenClass.getName());
    }

    @Test
    public void testTWhile(){
        token = factory.createToken("while", 0, 0);
        expected = "while";
        actual = token.getText();
        Assert.assertEquals(expected, actual);

        tokenClass = token.getClass();
        Assert.assertEquals("tokens.TWhile", tokenClass.getName());
    }

    @Test
    public void testTRead(){
        token = factory.createToken("read", 0, 0);
        expected = "read";
        actual = token.getText();
        Assert.assertEquals(expected, actual);

        tokenClass = token.getClass();
        Assert.assertEquals("tokens.TRead", tokenClass.getName());
    }

    @Test
    public void testTPrint(){
        token = factory.createToken("print", 0, 0);
        expected = "print";
        actual = token.getText();
        Assert.assertEquals(expected, actual);

        tokenClass = token.getClass();
        Assert.assertEquals("tokens.TPrint", tokenClass.getName());
    }

    // { } ( )
    @Test
    public void testTBraces(){
        token = factory.createToken("{", 0, 0);
        expected = "{";
        actual = token.getText();
        Assert.assertEquals(expected, actual);

        tokenClass = token.getClass();
        Assert.assertTrue(token instanceof TLeftBrace);

        token = factory.createToken("}", 0, 0);
        expected = "}";
        actual = token.getText();
        Assert.assertEquals(expected, actual);

        tokenClass = token.getClass();
        Assert.assertTrue(token instanceof TRightBrace);
    }

    @Test
    public void testTParentheses(){
        token = factory.createToken("(", 0, 0);
        expected = "(";
        actual = token.getText();
        Assert.assertEquals(expected, actual);
        tokenClass = token.getClass();
        Assert.assertTrue(token instanceof TLeftPar);

        token = factory.createToken(")", 0, 0);
        expected = ")";
        actual = token.getText();
        Assert.assertEquals(expected, actual);
        tokenClass = token.getClass();
        Assert.assertTrue(token instanceof TRightPar);
    }

    // + - * /
    @Test
    public void testTPlus(){
        token = factory.createToken("+", 0, 0);
        expected = "+";
        actual = token.getText();
        Assert.assertEquals(expected, actual);

        tokenClass = token.getClass();
        Assert.assertEquals("tokens.TPlus", tokenClass.getName());

    }

    @Test
    public void testTDash(){
        token = factory.createToken("-", 0, 0);
        expected = "-";
        actual = token.getText();
        Assert.assertEquals(expected, actual);

        tokenClass = token.getClass();
        Assert.assertEquals("tokens.TDash", tokenClass.getName());
    }

    @Test
    public void testTStar(){
        token = factory.createToken("*", 0, 0);
        expected = "*";
        actual = token.getText();
        Assert.assertEquals(expected, actual);
        tokenClass = token.getClass();
        Assert.assertEquals("tokens.TStar", tokenClass.getName());
    }

    @Test
    public void testTSlash(){
        token = factory.createToken("/", 0, 0);
        char characterExpected = (char) 47; // slash ascii
        actual = token.getText();
        Assert.assertEquals(Character.toString(characterExpected), actual);

        tokenClass = token.getClass();
        Assert.assertEquals("tokens.TSlash", tokenClass.getName());
    }

    // == !=
    @Test
    public void testTDoubleEqual(){
        token = factory.createToken("==", 0, 0);
        expected = "==";
        actual = token.getText();
        Assert.assertEquals(expected, actual);

        tokenClass = token.getClass();
        Assert.assertEquals("tokens.TDoubleEqual", tokenClass.getName());
    }

    @Test
    public void testNotEqual(){
        token = factory.createToken("!=", 0, 0);
        expected = "!=";
        actual = token.getText();
        Assert.assertEquals(expected, actual);

        tokenClass = token.getClass();
        Assert.assertEquals("tokens.TNotEqual", tokenClass.getName());
    }

    // = ! ; : , \
    @Test
    public void testTEqual(){
        token = factory.createToken("=", 0, 0);
        expected = "=";
        actual = token.getText();
        Assert.assertEquals(expected, actual);

        tokenClass = token.getClass();
        Assert.assertEquals("tokens.TEqual", tokenClass.getName());
    }

    @Test
    public void testTExclm(){
        token = factory.createToken("!", 0, 0);
        expected = "!";
        actual = token.getText();
        Assert.assertEquals(expected, actual);

        tokenClass = token.getClass();
        Assert.assertEquals("tokens.TExclm", tokenClass.getName());
    }

    @Test
    public void testTSemiColon(){
        token = factory.createToken(";", 0, 0);
        expected = ";";
        actual = token.getText();
        Assert.assertEquals(expected, actual);
        tokenClass = token.getClass();
        Assert.assertEquals("tokens.TSemiColon", tokenClass.getName());
    }

    @Test
    public void testTColon(){
        token = factory.createToken(":", 0, 0);
        expected = ":";
        actual = token.getText();
        Assert.assertEquals(expected, actual);
        tokenClass = token.getClass();
        Assert.assertEquals("tokens.TColon", tokenClass.getName());
    }

    @Test
    public void testTComma(){
        token = factory.createToken(",", 0, 0);
        expected = ",";
        actual = token.getText();
        Assert.assertEquals(expected, actual);
        tokenClass = token.getClass();
        Assert.assertEquals("tokens.TComma", tokenClass.getName());
    }

    @Test
    public void testTQuote(){
        token = factory.createToken("\"", 0, 0);
        expected = "\"";
        actual = token.getText();
        Assert.assertEquals(expected, actual);

        tokenClass = token.getClass();
        Assert.assertEquals("tokens.TQuote", tokenClass.getName());
    }

}

