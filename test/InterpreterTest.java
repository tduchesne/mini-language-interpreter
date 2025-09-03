package test;

import org.junit.Assert;
import org.junit.Test;

public class InterpreterTest {
    @Test
    public void testStringSplit(){
        String codeLine = "read(\"La taille : \" , x) ;";
        String[] expected = {"read(", "\"La taille : \"", " , x) ;"};

        String[] result = codeLine.splitWithDelimiters("\"(.)*\"", 0);

        Assert.assertArrayEquals(expected, result);
    }

    @Test
    public void testStringSplitWithMultipleQuotes(){
        String codeLine = "read(\"La taille : \"\"\"\" , x) ;";
        String[] expected = {"read(", "\"La taille : \"\"\"\"", " , x) ;"};

        String[] result = codeLine.splitWithDelimiters("\"(.)*\"", 0);

        Assert.assertArrayEquals(expected, result);
    }
}
