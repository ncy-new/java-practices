package Day33.StudentTasksSystem.Lambda;

import java.util.List;

public class Test {
    public static void main(String[] args) {

        Task s = new StudyTask();
        Task e = new ExerciseTask();

        //创建一个taskmanager的实例

        TaskManager manager = new TaskManager();

        manager.addTask(s);
        manager.addTask(e);

        List<Task> studyTasks = manager.filterTasks(new TaskFilter(){
            @Override
            public boolean filter(Task task){
                return task.getDescription().contains("学习");
            }
        });

        for (Task task : studyTasks) {
            System.out.println(task.getDescription());
        }
        
    }
    
}
