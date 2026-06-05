package Day33.StudentTasksSystem.Lambda;

import java.util.List;

public class TestLambda {
    public static void main(String[] args) {

        Task s = new StudyTask();
        Task e = new ExerciseTask();

        //创建一个taskmanager的实例

        TaskManager manager = new TaskManager();

        manager.addTask(s);
        manager.addTask(e);

        List<Task> studyTasks = manager.filterTasks(
                (task) -> {
                    return task.getDescription().contains("学习");
                }
        );

        for (Task task : studyTasks) {
            System.out.println(task.getDescription());
        }
        
    }
    
}
