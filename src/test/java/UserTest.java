import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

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
}
