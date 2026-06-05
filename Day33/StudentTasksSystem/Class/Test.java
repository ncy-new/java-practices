package Day33.StudentTasksSystem.Class;


public class Test {
    public static void main(String[] args) {

        Task s = new StudyTask();
        Task e = new ExerciseTask();

        //创建一个taskmanager的实例

        TaskManager manager = new TaskManager();

        manager.addTask(s);
        manager.addTask(e);

        TaskManager.TaskUtils.printTaskCount(manager);
        TaskManager.TaskIterator iterator = manager.new TaskIterator();

        System.out.println("自定义遍历器遍历");
        //用自定义的遍历器遍历        
        while(iterator.hasNext()){
            iterator.nextTask().execute();
        }

        System.out.println("for-each遍历");
        //for-each遍历
        for (Task task : manager.getList()) {
            task.execute();
        }

        System.out.println("Iterator遍历");
        for(Task t : manager){
            t.execute();
        }
        
    }
    
}
