package tokens;

/**
 * Represents String literal
 */
public class TText extends Token{
    public TText(String text, int line, int column) {
        super(text, line, column);
    }
}
