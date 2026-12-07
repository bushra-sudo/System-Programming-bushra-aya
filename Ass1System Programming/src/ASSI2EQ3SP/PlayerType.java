package ASSI2EQ3SP;

public enum PlayerType {
    X, O;

    public PlayerType other() {
        return this == X ? O : X;
    }
}
