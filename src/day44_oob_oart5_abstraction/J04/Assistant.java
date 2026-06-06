package day44_oob_oart5_abstraction.J04;

public abstract class Assistant extends Manager {
    public abstract void DoNotSmoke();

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Assistant{");
        sb.append('}');
        return sb.toString();
    }
}

