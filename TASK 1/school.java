import java.util.*;

class student 
{
    int studentId;
    String name;
    char grade;
    double marks;

    public student(int studentId, String name, char grade, double marks) 
    {
        this.studentId=studentId;
        this.name=name;
        this.grade=grade;
        this.marks=marks;
    }

    @Override
    public String toString() 
    {
        return studentId+" - "+name+"- Grade: "+grade+" - Marks: "+marks;
    }
}

public class school 
{
    public static void main(String[] args) 
    {

        // Store 10 students
        ArrayList<student> students = new ArrayList<>();
        students.add(new student(101, "Menaga", 'A', 92));
        students.add(new student(102, "Rahul", 'B', 75));
        students.add(new student(103, "Aishu", 'A', 88));
        students.add(new student(104, "Karthik", 'C', 55));
        students.add(new student(105, "Sanjay", 'D', 38));
        students.add(new student(106, "Priya", 'A', 95));
        students.add(new student(107, "Vijay", 'F', 20));
        students.add(new student(108, "Nithya", 'B', 67));
        students.add(new student(109, "Thomas", 'C', 57));
        students.add(new student(110, "Devi", 'A', 90));

        
        System.out.println("\nStudents with Grade A:");  // displaying students with grade 'A'
        for (student s:students) 
        {
            if (s.grade=='A') 
            {
                System.out.println(s);
            }
        }

        
        students.removeIf(s->s.marks<40);  // Removing students with marks less than 40

        
        students.sort(Comparator.comparing(s -> s.name)); // Displaying students sorted by name

        System.out.println("\nStudents Sorted by Name:");
        for (student s : students) 
        {
            System.out.println(s);
        }

       
        HashMap<Character, Integer> gradeCount = new HashMap<>(); // Counting frequency of each grade

        for (student s:students) 
        {
            gradeCount.put(s.grade, gradeCount.getOrDefault(s.grade, 0)+1);
        }

        System.out.println("\nGrade Frequency:");
        System.out.println("A : " + gradeCount.getOrDefault('A', 0));
        System.out.println("B : " + gradeCount.getOrDefault('B', 0));
        System.out.println("C : " + gradeCount.getOrDefault('C', 0));
        System.out.println("D : " + gradeCount.getOrDefault('D', 0));
        System.out.println("F : " + gradeCount.getOrDefault('F', 0));
    }
}