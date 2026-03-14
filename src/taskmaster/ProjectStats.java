package taskmaster;

public final class ProjectStats {
    private static int totalProjects = 0;
    private static int totalTasks = 0;
    private static int completedTasks = 0;

    public static void addProject(int taskCount, int completedCount) {
        totalProjects++;
        totalTasks += taskCount;
        completedTasks += completedCount;
    }

    public static void updateTaskStats(boolean isCompleted) {
        totalTasks++;
        if (isCompleted) {
            completedTasks++;
        }
    }

    public static String getStats() {
        double completionRate = totalTasks > 0 ? (double) completedTasks / totalTasks * 100 : 0;
        return String.format("Total Projects: %d, Total Tasks: %d, Completed: %d (%.2f%%)",
                totalProjects, totalTasks, completedTasks, completionRate);
    }
}
