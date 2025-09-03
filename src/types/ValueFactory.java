package types;

public class ValueFactory {

    public Value createIntValue(int value) {
        return new IntValue(value);
    }

    public Value createBooleanValue(boolean value) {
        return new BooleanValue(value);
    }

    public Value createIdentifierValue(String varName) {
        return new IdentifierValue(varName);
    }

    public Value createStringValue(String value) {
        return new StringValue(value);
    }

    public boolean isIntValue(Value value) {
        return value instanceof IntValue;
    }

    public boolean isBooleanValue(Value value) {
        return value instanceof BooleanValue;
    }
}
