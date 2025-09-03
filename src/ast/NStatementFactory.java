package ast;

import exceptions.SyntaxErrorException;
import tokens.TIdentifier;
import tokens.Token;
import tokens.TokenFactory;

import java.util.ArrayList;

public class NStatementFactory {
    private final ArrayList<Token> tokens;
    private final TokenFactory tf = new TokenFactory();
    private final ArrayList<Token> list = new ArrayList<>();
    private final NExpressionFactory nef = new NExpressionFactory();

    public NStatementFactory(ArrayList<Token> tokens) {
        this.tokens = tokens;
    }

    public NStatement createNstatement(Scope currentScope) {
        Token current = tokens.removeFirst();

        // stop collecting when current is specific token
        while(!tokens.isEmpty()) {
            if(tf.isTEqual(current)){
                return createAStmtAssign();
            }
            else if(tf.isTIf(current)) {
                return createAStmtIf(currentScope);
            }
            else if(tf.isTWhile(current)) {
                return createAStmtWhile(currentScope);
            }
            else if(tf.isTPrint(current)) {
                return createAStmtPrint();
            }
            else if(tf.isTRead(current)) {
                return createAStmtRead();
            }
            else {
                list.add(current);
            }

            if(tf.isTRightBrace(tokens.getFirst()))
                return null;
            current = tokens.removeFirst();
        }

        return null;
    }

    private AStmtAssign createAStmtAssign() {
        Token tIdentifier = list.removeFirst();
        String msg = "in createAStmtAssign: ";

        if(tIdentifier instanceof TIdentifier) {
            AStmtAssign assign = new AStmtAssign();
            assign.setIdentifier((AExprIdentifier) nef.createBasicNExpression(tIdentifier));

            Token current = tokens.removeFirst();
            // collect expressions until TSemiColon reached
            while(!tf.isTSemicolon(current)) {
                list.add(current);
                current = tokens.removeFirst();
            }

            NExpression nExpr = nef.createAdvancedNExpression(null, list);
            assign.setExpr(nExpr);
            return assign;
        }
        else {
            throw new SyntaxErrorException(msg + "Missing identifier.");
        }
    }

    private AStmtIf createAStmtIf(Scope currentScope) {
        NConditionFactory ncf = new NConditionFactory(tokens);
        String msg = "in createAStmtIf(): Missing ";
        AStmtIf stmt = new AStmtIf();
        NCondition nCondition = ncf.createNCondition();

        if(nCondition != null){
            if(!tf.isTThen(tokens.removeFirst())){
                throw new SyntaxErrorException(msg + "then.");
            }

            NBlock thenBlock = new NBlock(tokens, currentScope);

            if(tf.isTElse(tokens.getFirst())) {
                tokens.removeFirst();
                NBlock elseBlock = new NBlock(tokens, currentScope);
                stmt.setElseBlock(elseBlock);
            }

            stmt.setCondition(nCondition);
            stmt.setThenBlock(thenBlock);
        }

        return stmt;
    }

    private AStmtWhile createAStmtWhile(Scope currentScope) {
        NConditionFactory ncf = new NConditionFactory(tokens);
        String msg = "in createAStmtWhile(): Missing ";
        AStmtWhile stmt = new AStmtWhile();
        NCondition nCondition = ncf.createNCondition();
        NBlock block = new NBlock(tokens, currentScope);

        if(nCondition != null){
            stmt.setCondition(nCondition);
            stmt.setBlock(block);
        }
        else {
            throw new SyntaxErrorException(msg + "condition.");
        }
        return stmt;
    }

    private AStmtRead createAStmtRead() {
        Token current = tokens.removeFirst();
        String msg = "in createAStmtRead(): Missing";

        if(tf.isTLeftPar(current)) {
            AStmtRead read = new AStmtRead();
            current = tokens.removeFirst();
            if(tf.isTText(current)){
                NExpression expr = nef.createBasicNExpression(current);
                read.setLabel((AExprLiteralString) expr);
                if(tf.isTComma(tokens.removeFirst())){
                    current = tokens.removeFirst();
                    if(tf.isTIdentifier(current)){
                        expr = nef.createBasicNExpression(current);
                        read.setIdentifier((AExprIdentifier) expr);
                        if(tf.isTRightPar(tokens.removeFirst()) &&
                                tf.isTSemicolon(tokens.removeFirst())) {
                            return read;
                        }
                        else msg += "')' or ';'";
                    } else msg += " identifier";
                } else msg += " ','";
            } else msg += " label text";
        }
        else msg += " '('.";


        throw new SyntaxErrorException(msg);
    }

    private AStmtPrint createAStmtPrint() {
        Token current = tokens.removeFirst();
        String msg = "in createAStmtPrint() : ";

        if(tf.isTLeftPar(current)) {
            ArrayList<Token> list = new ArrayList<>();

            while(!tokens.isEmpty()) {
                current = tokens.removeFirst();
                if(tf.isTSemicolon(current)) {
                    break;
                }
                list.add(current);
            }

            if(!list.isEmpty() && tf.isTRightPar(list.removeLast())) {
                NExpression nExpr = nef.createAdvancedNExpression(null, list);
                AStmtPrint print = new AStmtPrint();
                print.setExpr(nExpr);
                return print;
            }
            else {
                msg += "Missing ')' or tokens.";
            }
        }
        else {
            msg += "Missing '('.";
        }

        throw new SyntaxErrorException(msg);
    }
}
