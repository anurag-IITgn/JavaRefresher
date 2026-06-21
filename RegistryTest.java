public class RegistryTest
{
    public static void main(String[] args)
    {
        StudentRegistry sr = new StudentRegistry();

        sr.addStudent("Anurag",95);
        sr.addStudent("Rahul",88);
        sr.addStudent("Virat",99);

       // System.out.println(sr.getMarks("Rahul"));

        sr.printStudent();
    }
}
