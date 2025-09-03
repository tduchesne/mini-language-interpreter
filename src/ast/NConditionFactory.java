package ast;

import exceptions.SyntaxErrorException;
import tokens.Token;
import tokens.TokenFactory;

import java.util.ArrayList;

public class NConditionFactory {
    private final TokenFactory tf = new TokenFactory();
    private final NExpressionFactory nef = new NExpressionFactory();
    private final ArrayList<Token> tokens;

    public NConditionFactory(ArrayList<Token> tokens) {
        this.tokens = tokens;
    }


    public NCondition createNCondition() {
        String msg = "in createNCondition(): Missing";
        ArrayList<Token> list = new ArrayList<>();
        NExpression nExprLeft;
        NExpression nExprRight;
        NCondition nCondition = null;

        if(tf.isTLeftPar(tokens.removeFirst())) {
            while(!tokens.isEmpty()) {
                Token current = tokens.removeFirst();

                if(tf.isTDoubleEqual(current)){
                    nCondition = new ACondEquals();
                    nExprLeft = nef.createAdvancedNExpression(null, list);
                    nCondition.setLeft(nExprLeft);
                    list.clear();
                }
                else if(tf.isTNotEqual(current)) {
                    nCondition = new ACondNotEquals();
                    nExprLeft = nef.createAdvancedNExpression(null, list);
                    nCondition.setLeft(nExprLeft);
                    list.clear();
                }
                else if(tf.isTThen(current) || tf.isTLeftBrace(current)) {
                    if(nCondition != null && tf.isTRightPar(list.removeLast())) {
                        tokens.addFirst(current);
                        nExprRight = nef.createAdvancedNExpression(null, list);
                        nCondition.setRight(nExprRight);
                        return nCondition;
                    }
                    else {
                        throw new SyntaxErrorException(msg + "')'.");
                    }
                }
                else {
                    list.add(current);
                }
            }
        }
        else {
            throw new SyntaxErrorException(msg + "'('.");
        }
        return nCondition;
    }
}
