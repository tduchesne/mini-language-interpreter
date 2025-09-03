package types;

public class IdentifierValue implements Value {
    private final String identifier;
    private Value value;

    protected IdentifierValue(String identifier) {
        this.identifier = identifier;
    }

    public String getIdentifier(){
        return identifier;
    }

    @Override
    public void setValue(Object value) {
        this.value = (Value) value;
    }

    @Override
    public boolean equals(Value value) {
        return identifier.equals(((IdentifierValue) value).getIdentifier());
    }
}
