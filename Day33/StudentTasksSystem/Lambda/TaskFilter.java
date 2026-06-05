package Day33.StudentTasksSystem.Lambda;

@FunctionalInterface
interface TaskFilter {
    boolean filter(Task task);
    
}
