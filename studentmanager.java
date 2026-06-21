import java.sql.SQLOutput;
import java.util.ArrayList;
public class studentmanager {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();

        students.add("Anurag");
        students.add("Shahnaz");
        students.add("priya");
        System.out.println(students);
        System.out.println(students.get(0));
        System.out.println(students.size());
        System.out.println(students.remove(1));
        System.out.println(students.size());
    }
}

