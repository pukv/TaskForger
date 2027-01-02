import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProjectTest {
    private User owner;
    private Project project;

    @BeforeEach
    void setUp() {
        owner = new User(
                "Marko",
                "Kraljevic",
                "mk@example.com"
        );

        project = new Project(
                "TEST",
                "CoolProjectName",
                "This is a description of a test project",
                owner
        );
    }

    @Test
    void shouldInitializeProjectCorrectly() {
        assertEquals("TEST", project.getProjectKey());
        assertEquals("CoolProjectName", project.getName());
        assertEquals("This is a description of a test project", project.getDescription());
    }

    @Test
    void shouldGenerateProjectId() {
        assertNotNull(project.getProjectId());
    }

    @Test
    void shouldGenerateUniqueProjectIds() {
        Project anotherProject = new Project("TST", "Another Test", "Another test description", owner);

        assertNotEquals(project.getProjectId(), anotherProject.getProjectId());
    }

    @Test
    void shouldAssignProjectOwner() {
        assertSame(owner, project.getOwner());
    }

    @Test
    void shouldNotBeArchivedByDefault() {
        assertFalse(project.isArchived());
    }

    @Test
    void shouldUpdateProjectName() {
        project.setName("Changed project name");

        assertEquals("Changed project name", project.getName());
    }

    @Test
    void shouldUpdateProjectDescription() {
        project.setDescription("Changed project description");

        assertEquals("Changed project description", project.getDescription());
    }

    @Test
    void shouldArchiveProject() {
        project.archive();

        assertTrue(project.isArchived());
    }

    @Test
    void shouldRestoreArchivedProject() {
        project.archive();
        project.restore();

        assertFalse(project.isArchived());
    }
}
