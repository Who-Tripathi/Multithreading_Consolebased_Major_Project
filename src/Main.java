import sharedObject.BlackBoard;
import studentsThread.Student;
import teacherThread.Teacher;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        BlackBoard blackBoard = new BlackBoard();
        Teacher teacher=new Teacher(blackBoard);
        teacher.start();
        Student s1=new Student("Tripathi",blackBoard);
        Student s2=new Student("Ram",blackBoard);
        Student s3=new Student("Shyam",blackBoard);
        s2.start();
        s1.start();
        s3.start();
    }
}