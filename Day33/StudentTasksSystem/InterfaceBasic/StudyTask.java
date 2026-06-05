package Day33.StudentTasksSystem.InterfaceBasic;

public class StudyTask implements Task{
    
    private String description;

    public StudyTask(){
        this.description = "学习任务";
    }

    public StudyTask(String description){
        this.description = description;
    }

    @Override
    public void execute(){
        System.out.println("学习任务执行中…");
    }

    @Override
    public String getDescription(){
        return description;
    }
}