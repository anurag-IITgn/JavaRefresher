import java.util.HashMap;

public class StudentRegistry
{
   // String name;, int marks;
    HashMap<String,Integer> students;

    public StudentRegistry()
    {
        students = new HashMap<>();
    }
    public void addStudent(String name,int marks)
    {
        students.put(name,marks);
    }
    public Integer getMarks(String name)
    {
        return students.get(name);
    }
    public void printStudent()
    {
        for(String key : students.keySet())
        {
            System.out.println(key + "->"+students.get(key));
        }
    }
}
