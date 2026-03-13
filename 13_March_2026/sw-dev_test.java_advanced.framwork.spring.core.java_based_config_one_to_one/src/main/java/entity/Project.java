package entity;

public class Project {

    private int projectId;
    private String projectName;

    public Project() {
    }

    public Project(int projectId, String projectName) {
        this.projectId = projectId;
        this.projectName = projectName;
    }

    public String toString() {
        return "Project[id=" + projectId + ", name=" + projectName + "]";
    }
}