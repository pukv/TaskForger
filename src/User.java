import java.time.LocalDate;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

public class User {
    private final UUID userId;
    private String firstName;
    private String lastName;
    private String email;
    private final String username;
    private final LocalDate createdAt;
    private boolean isActive = true;
    private UserRole role = UserRole.MEMBER;

    public User(String firstName, String lastName, String email) {
        this.userId = UUID.randomUUID();
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.username = createUsername(firstName, lastName);
        this.createdAt = LocalDate.now();
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public UserRole getRole() {
        return role;
    }

    public void setRole(UserRole role) {
        this.role = role;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // Generate a username using the name prefix and a random numeric suffix
    private static String createUsername(String firstName, String lastName) {
        String firstNamePrefix = firstName
                .substring(0, Math.min(2, firstName.length()))
                .toLowerCase(Locale.ROOT);

        String lastNamePrefix = lastName
                .substring(0, Math.min(2, lastName.length()))
                .toLowerCase(Locale.ROOT);

        int suffix = ThreadLocalRandom.current().nextInt(1, 101);

        return firstNamePrefix + lastNamePrefix + "-tforge" + suffix;
    }

    public String getUsername() {
        return username;
    }

    public boolean isActive() {
        return isActive;
    }

    public boolean isAdmin() {
        return getRole() == UserRole.ADMIN;
    }

    public void activate() {
        this.isActive = true;
    }

    public void deactivate() {
        this.isActive = false;
    }

    public UUID getUserId() {
        return userId;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    @Override
    public String toString() {
        return "User ID: " + getUserId() + "\n"
                + "Role: " + getRole() + "\n"
                + "Username: " + getUsername() + "\n"
                + "First name: " + getFirstName() + "\n"
                + "Last name: " + getLastName() + "\n"
                + "Email: " + getEmail() + "\n"
                + "Created at: " + getCreatedAt() + "\n"
                + "Active: " + isActive();
    }
}