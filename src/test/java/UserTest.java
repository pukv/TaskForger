import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserTest {
    private User user;

    @BeforeEach
    void setUp() {
        user = new User(
                "Marko",
                "Petrovic",
                "mp@example.com"
        );
    }

    @Test
    void shouldBeActiveWhenCreated() {
        assertTrue(user.isActive());
    }

    @Test
    void shouldHaveMemberRoleByDefault() {
        assertSame(
                UserRole.MEMBER,
                user.getRole()
        );
    }

    @Test
    void shouldDeactivateUser() {
        user.deactivate();

        assertFalse(user.isActive());
    }

    @Test
    void shouldReactivateUser() {
        user.deactivate();
        user.activate();

        assertTrue(user.isActive());
    }

    @Test
    void shouldChangeUserRole() {
        user.setRole(UserRole.ADMIN);
        assertSame(
                UserRole.ADMIN,
                user.getRole()
        );

        user.setRole(UserRole.VIEWER);
        assertSame(
                UserRole.VIEWER,
                user.getRole()
        );
    }

    @Test
    void shouldReturnTrueWhenUserIsAdmin() {
        user.setRole(UserRole.ADMIN);

        assertTrue(user.isAdmin());
    }

    @Test
    void shouldReturnFalseWhenUserIsNotAdmin() {
        assertFalse(user.isAdmin());
    }

    @Test
    void shouldGenerateUserId() {
        assertNotNull(user.getUserId());
    }

    @Test
    void shouldGenerateUniqueUserIds() {
        User anotherUser = new User(
                "Marko",
                "Petrovic",
                "mp@example.com"
        );

        assertNotEquals(
                user.getUserId(),
                anotherUser.getUserId()
        );
    }
}
