import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class UserTest {

    @Test
    void shouldBeActiveWhenCreated() {
        User user = new User(
                "Marko",
                "Petrovic",
                "mp@example.com"
        );

        assertTrue(user.isActive());
    }

    @Test
    void shouldHaveMemberRoleByDefault() {
        User user = new User(
                "Marko",
                "Petrovic",
                "mp@example.com"
        );

        assertSame(
                UserRole.MEMBER,
                user.getRole()
        );
    }

    @Test
    void shouldDeactivateUser() {
        // Arrange
        User user = new User(
                "Marko",
                "Petrovic",
                "mp@example.com"
        );

        // Act
        user.deactivate();

        // Assert
        assertFalse(user.isActive());
    }

    @Test
    void shouldReactivateUser() {
        User user = new User(
                "Marko",
                "Petrovic",
                "mp@example.com"
        );

        user.deactivate();
        user.activate();

        assertTrue(user.isActive());
    }

    @Test
    void shouldChangeUserRole() {
        User user = new User(
                "Marko",
                "Petrovic",
                "mp@example.com"
        );

        user.setRole(UserRole.ADMIN);
        assertNotSame(
                UserRole.MEMBER,
                user.getRole()
        );

        user.setRole(UserRole.VIEWER);
        assertNotSame(
                UserRole.MEMBER,
                user.getRole()
        );
    }

    @Test
    void shouldReturnTrueWhenUserIsAdmin() {
        User user = new User(
                "Marko",
                "Petrovic",
                "mp@example.com"
        );

        user.setRole(UserRole.ADMIN);
        assertTrue(user.isAdmin());
    }

    @Test
    void shouldReturnFalseWhenUserIsNotAdmin() {
        User user = new User(
                "Marko",
                "Petrovic",
                "mp@example.com"
        );

        assertFalse(user.isAdmin());
    }

    @Test
    void shouldGenerateUserId() {
        User user = new User(
                "Marko",
                "Petrovic",
                "mp@example.com"
        );

        assertNotNull(user.getUserId());
    }

    @Test
    void shouldGenerateUniqueUserIds() {
        User user1 = new User(
                "Marko",
                "Petrovic",
                "mp@example.com"
        );

        User user2 = new User(
                "Marko",
                "Petrovic",
                "mp@example.com"
        );

        assertNotEquals(
                user1.getUserId(),
                user2.getUserId()
        );
    }
}
