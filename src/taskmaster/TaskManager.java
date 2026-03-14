package taskmaster;

import java.util.ArrayList;
import java.util.List;

public class TaskManager {
    private List<Project> projects;

    public TaskManager() {
        this.projects = new ArrayList<>();
    }

    public void addProject(Project project) {
        projects.add(project);
        // Update stats
        long completedCount = project.getTasks().stream().filter(t -> t.getStatus() == TaskStatus.DONE).count();
        ProjectStats.addProject(project.getTasks().size(), (int) completedCount);
    }

    public void displayAllProjects() {
        System.out.println("All Projects:");
        for (int i = 0; i < projects.size(); i++) {
            System.out.println((i + 1) + ". " + projects.get(i));
        }
        System.out.println(ProjectStats.getStats());
    }

    public Project getProject(int index) {
        if (index >= 0 && index < projects.size()) {
            return projects.get(index);
        }
        return null;
    }

    public List<Project> getProjects() {
        return new ArrayList<>(projects);
    }
}
