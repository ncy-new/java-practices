package Day33.StudentTasksSystem.InterfaceBasic;

import java.util.List;
import java.util.ArrayList;

public class Test {
    public static void main(String[] args) {
        
        List<Task> list = new ArrayList<>();

        Task s = new StudyTask();
        Task e = new ExerciseTask();

        list.add(s);
        list.add(e);

        for (Task task : list) {
            task.execute();
        }
    }
    
}
