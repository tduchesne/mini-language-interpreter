package ast;

import tokens.Token;
import tokens.TokenFactory;
import types.ValueFactory;

import java.util.ArrayList;

public class NExpressionFactory {
    private final TokenFactory tf = new TokenFactory();

    public NExpression createBasicNExpression(Token token) {
        ValueFactory vf = new ValueFactory();
        NExpression nExpr = null;
        if(tf.isTIdentifier(token)) {
            nExpr = new AExprIdentifier();
            nExpr.setValue(vf.createIdentifierValue(token.getText()));
        }
        else if(tf.isTNumber(token)) {
            nExpr = new AExprLiteralNumber();
            int value = Integer.parseInt(token.getText());
            nExpr.setValue(vf.createIntValue(value));
        }
        else if(tf.isTText(token)) {
            nExpr = new AExprLiteralString();
            String value = token.getText();
            nExpr.setValue(vf.createStringValue(value));
        }
        return nExpr;
    }

    public NExpression createAdvancedNExpression(NExpression currentExpr, ArrayList<Token> list) {
        while(!list.isEmpty()) {
            Token current = list.removeFirst();
            // find parenthesis
            if(tf.isTLeftPar(current)) {
                NExpression tmp = createAdvancedNExpression(null, list);
                if(currentExpr == null) {
                    currentExpr = tmp;
                }
                else if(currentExpr instanceof AExprUnaryOperation) {
                    ((AExprUnaryOperation) currentExpr).setNExpr(tmp);
                }
                else if(currentExpr instanceof AExprBinaryOperation) {
                    ((AExprBinaryOperation) currentExpr).setRight(tmp);
                }
            }
            else if(tf.isTRightPar(current)) {
                return currentExpr;
            }
            else if(tf.isTText(current) || tf.isTNumber(current) ||
                    tf.isTIdentifier(current)) {
                NExpression tmp = createBasicNExpression(current);
                 if(currentExpr == null) {
                     currentExpr = tmp;
                 }
                 else if(currentExpr instanceof AExprUnaryOperation) {
                     ((AExprUnaryOperation) currentExpr).setNExpr(tmp);
                 }
                 else if(currentExpr instanceof AExprBinaryOperation) {
                     ((AExprBinaryOperation) currentExpr).setRight(tmp);
                 }
            }
            else {
                // Multiplication
                if(tf.isTStar(current)) {
                    AExprBinaryOperation result = new AExprMulOperation();
                    result.setLeft(currentExpr);
                    currentExpr = createAdvancedNExpression(result, list);
                }
                // Division
                else if(tf.isTSlash(current)) {
                    AExprBinaryOperation result = new AExprDivOperation();
                    result.setLeft(currentExpr);
                    currentExpr = createAdvancedNExpression(result, list);
                }
                // find add or sub
                else if(tf.isTPlus(current) || tf.isTDash(current)) {
                    // unary operation
                    if(currentExpr == null){
                        if(tf.isTPlus(current)) {
                            currentExpr = new AExprPosOperation();
                        }
                        else {
                            currentExpr = new AExprNegOperation();
                        }
                    }
                    // unary operation after binary operator
                    else if( currentExpr instanceof AExprBinaryOperation &&
                            !((AExprBinaryOperation)currentExpr).hasRight()) {
                        if(tf.isTPlus(current)) {
                            ((AExprBinaryOperation) currentExpr).setRight( new AExprPosOperation());
                        }
                        else {
                            ((AExprBinaryOperation) currentExpr).setRight( new AExprPosOperation());
                        }
                    }
                    // binary operation
                    else {
                        AExprBinaryOperation result = new AExprAddOperation();
                        if(tf.isTDash(current)) {
                            result = new AExprSubOperation();
                        }
                        result.setLeft(currentExpr);
                        currentExpr = result;
                    }
                }
            }
        }

        return currentExpr;
    }
}
