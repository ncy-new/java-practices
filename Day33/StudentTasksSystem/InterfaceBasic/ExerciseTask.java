package Day33.StudentTasksSystem.InterfaceBasic;

public class ExerciseTask implements Task{

    private String description;

    public ExerciseTask(){
        this.description = "锻炼任务";
    }

    public ExerciseTask(String description){
        this.description = description;
    }

    @Override
    public void execute(){
        System.out.println("锻炼任务执行中…");
    }

    @Override
    public String getDescription(){
        return description;
    }
}
