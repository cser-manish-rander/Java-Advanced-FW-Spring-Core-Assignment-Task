package entity;

public class Project {

    private int projectId;
    private String name;

    public Project() {
    }

    public Project(int projectId, String name) {
        this.projectId = projectId;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Project[id=" + projectId + ", name=" + name + "]";
    }
}