import java.time.LocalDate;
import java.util.UUID;

public class Project {
    private final UUID projectId;
    private final String projectKey;
    private String name;
    private String description;
    private final User owner;
    private final LocalDate createdAt;
    private boolean archived = false;

    public Project(String projectKey, String name, String description, User owner) {
        this.projectId = UUID.randomUUID();
        this.projectKey = projectKey;
        this.name = name;
        this.description = description;
        this.owner = owner;
        this.createdAt = LocalDate.now();
    }

    public UUID getProjectId() {
        return projectId;
    }

    public String getProjectKey() {
        return projectKey;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public User getOwner() {
        return owner;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isArchived() {
        return archived;
    }

    public void archive() {
        this.archived = true;
    }

    public void restore() {
        this.archived = false;
    }

    @Override
    public String toString() {
        return "Project ID: " + getProjectId() + "\n"
                + "Project key: " + getProjectKey() + "\n"
                + "Name: " + getName() + "\n"
                + "Description: " + getDescription() + "\n"
                + "-----Owner Info:-----" + "\n"
                + "Owner: " + getOwner() + "\n"
                + "---------------------" + "\n"
                + "Created at: " + getCreatedAt() + "\n"
                + "Archived: " + isArchived();
    }
}
