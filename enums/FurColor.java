package enums;

public enum FurColor {
    SOLID_WHITE(1, "Solid White"),
    SOLID_BLACK(2, "Solid Black"),
    TABBY_STRIPED(3, "Tabby Striped"),
    TORTOISESHELL(4, "Tortoiseshell"),
    COLORPOINT(5, "Colorpoint"),
    BICOLOR(6, "Bicolor"),
    TICKED(7, "Ticked");

    private final int id;
    private final String label;

    FurColor(int id, String label) {
        this.id = id;
        this.label = label;
    }

    public int getCode() {
        return id;
    }

    public String getDisplayName() {
        return label;
    }

    public static FurColor fromCode(int id) {
        for (FurColor f : values()) {
            if (f.id == id) return f;
        }
        throw new IllegalArgumentException("No fur color found for code: " + id);
    }
}