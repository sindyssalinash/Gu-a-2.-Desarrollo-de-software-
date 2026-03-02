public enum TipoUso {
    PARTICULAR("Particular"),
    PUBLICO("Público");

    private final String displayName;

    TipoUso(String displayName) {
        this.displayName = displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }

    public static TipoUso fromString(String text) {
        for (TipoUso t : TipoUso.values()) {
            if (t.displayName.equalsIgnoreCase(text)) {
                return t;
            }
        }
        throw new IllegalArgumentException("Uso desconocido: " + text);
    }
}