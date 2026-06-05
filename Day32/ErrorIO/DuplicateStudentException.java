package Day32.ErrorIO;

public class DuplicateStudentException extends Exception{
    
    public DuplicateStudentException(){
        super();
    }

    public DuplicateStudentException(String message, Throwable cause){
        super(message, cause);
    }

    public DuplicateStudentException(String message){
        super(message);
    }

    public DuplicateStudentException(Throwable cause){
        super(cause);
    }
}
