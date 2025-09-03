package types;


public class BooleanValue implements Value{
    private final boolean value;

    protected BooleanValue(boolean value) {
        this.value = value;
    }

    @Override
    public void setValue(Object value) {

    }

    @Override
    public boolean equals(Value value) {
        return false;
    }

}
