public class Contact {
    private int id;
    private String name;
    private String phone;
    private String category;

    public Contact(int id, String name, String phone, String category) {
        this.id = id;
        this.name = name.trim();
        this.phone = phone.trim();
        this.category = category.trim();
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getCategory() {
        return category;
    }

    public String toCsvLine() {
        return id + "," + cleanComma(name) + "," + cleanComma(phone) + "," + cleanComma(category);
    }

    public static Contact fromCsvLine(String line) {
        String[] parts = line.split(",", -1);
        if (parts.length < 4) {
            return null;
        }
        try {
            int id = Integer.parseInt(parts[0].trim());
            return new Contact(id, parts[1], parts[2], parts[3]);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private String cleanComma(String value) {
        return value == null ? "" : value.replace(",", " ");
    }

    @Override
    public String toString() {
        return String.format("[ID: %d] %-20s | Phone: %-15s | Tag: %s",
                id, name, phone, category.isEmpty() ? "General" : category);
    }
}