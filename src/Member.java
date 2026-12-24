// Represents a library member with an ID, name, email, and type.
public class Member {
    private final String id;
    private final String name;
    private final String email;
    private final String type;

    public Member(String id, String name, String email, String type) {
        this.id = id; this.name = name; this.email = email; this.type = type;
    }
    public String getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getType() { return type; }
    @Override public String toString() {
        return id + " | " + name + " | " + type + " | " + email;
    }
}
