import java.util.PriorityQueue;

class Task implements Comparable<Task> 
{
    int taskId;
    String description;
    int priority; // 1 = High, 2 = Medium, 3 = Low

    public Task(int taskId, String description, int priority) 
    {
        this.taskId=taskId;
        this.description=description;
        this.priority=priority;
    }

    @Override
    public int compareTo(Task other) 
    {
        return Integer.compare(this.priority, other.priority);
    }

    @Override
    public String toString() 
    {
        return "Task ID: " +taskId+", Description: "+description+", Priority: "+priority;
    }
}

public class TaskManager 
{
    public static void main(String[] args) 
    {

        PriorityQueue<Task>queue=new PriorityQueue<>();

        queue.add(new Task(1, "Fill timesheet", 1));
        queue.add(new Task(2, "Complete assigned work", 1));
        queue.add(new Task(3, "Reply to mentor emails", 2));
        queue.add(new Task(4, "Prepare daily work update", 2));
        queue.add(new Task(5, "Shadow senior developer for learning", 3));

        System.out.println("Processed Tasks (High Priority First):");

        while (!queue.isEmpty()) 
        {
            Task task=queue.poll();
            System.out.println(task);
        }
    }
}
