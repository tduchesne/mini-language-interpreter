package ast;

import types.BooleanValue;

public abstract class NCondition extends Node {
    BooleanValue value;
    NExpression left;
    NExpression right;

    public void setLeft(NExpression left) {
        this.left = left;
    }

    public void setRight(NExpression right) {
        this.right = right;
    }
}

class ACondEquals extends NCondition {

}

class ACondNotEquals extends NCondition {

}