package Day33.StudentTasksSystem.Lambda;

import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;

public class TaskManager implements Iterable<Task>{

    private List<Task> tasks = new ArrayList<>();

    public void addTask(Task task){
        tasks.add(task);
    }

    public List<Task> getList(){
        return tasks;
    }

    //成员内部
    class TaskIterator {
    
        private int index = 0;

        public boolean hasNext(){
            return index < tasks.size();
        }

        public Task nextTask(){
            return tasks.get(index++);
        }

    }

    //静态内部
    static class TaskUtils{
        static void printTaskCount(TaskManager manager){
            System.out.println("任务数量为" + manager.tasks.size());
        }
    }

    //重写Iterator方法
    @Override
    public Iterator<Task> iterator(){
        return tasks.iterator();
    }

    public List<Task> filterTasks(TaskFilter filter){
        
        List<Task> result = new ArrayList<>();

        for(Task task : tasks){
            if(filter.filter(task)){
                result.add(task);
            }
        }

        return result;
    }

}