package taskmaster;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Project implements Manageable {
    private String name;
    private List<Task> tasks = new ArrayList<>();

    public Project(String name) {
        this.name = name;
    }

    public void addTask(Task task) {
        tasks.add(task);
    }

    @Override
    public void assign() {
        System.out.println("Project " + name + " assigned to team.");
    }

    @Override
    public void start() {
        System.out.println("Project " + name + " started.");
        for (Task task : tasks) {
            if (task.getStatus() == TaskStatus.TODO) {
                task.setStatus(TaskStatus.IN_PROGRESS);
            }
        }
    }

    @Override
    public void complete() {
        System.out.println("Project " + name + " completed.");
        for (Task task : tasks) {
            task.setStatus(TaskStatus.DONE);
        }
    }

    public void sortTasks(String criteria) {
        tasks.sort(new TaskComparator(criteria));
    }

    public List<Task> getTasks() {
        return new ArrayList<>(tasks);
    }

    public static class TaskComparator implements Comparator<Task> {
        private final String criteria;

        public TaskComparator(String criteria) {
            this.criteria = criteria;
        }

        @Override
        public int compare(Task t1, Task t2) {
            switch (criteria.toLowerCase()) {
                case "title":
                    return t1.getTitle().compareTo(t2.getTitle());
                case "duedate":
                    return t1.getDueDate().compareTo(t2.getDueDate());
                case "status":
                    return t1.getStatus().compareTo(t2.getStatus());
                default:
                    return 0;
            }
        }
    }

    @Override
    public String toString() {
        return "Project{" +
                "name='" + name + '\'' +
                ", tasks=" + tasks.size() +
                '}';
    }
}
