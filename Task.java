import java.util.Scanner;
public class Task {
    private int id;
    private String description;
    private boolean isCompleted;
    

    public Task(int id , String description) {
        this.id=id;
        this.description = description;
        this.isCompleted = false; 
        
    }

    public int getid(){
        return id;
    }

    public String getDescription() {
        return description;
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    public void markComplete() {
        this.isCompleted = true;
    }

    public String toString() {
        return "[" + (isCompleted ? "✔" : "✘") + "] Task " + id + ": " + description;
    }
}


    