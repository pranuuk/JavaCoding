import java.util.ArrayList;
import java.util.Collections;

public class ComparableEx {
    public static void main(String[] args) {
        ArrayList<Student1> al = new ArrayList<>();
        al.add(new Student1(101, "Pranathi", 21));
        al.add(new Student1(102, "Sai", 24));
        al.add(new Student1(103,"Kalavagunta",20));

        Collections.sort(al,Collections.reverseOrder());
        for(Student1 s: al){
            System.out.println(s.rollno + " " + s.name + " " + s.age);
        }
    }
}
class Student1 implements Comparable<Student1>{
    int rollno;
    String name;
    int age;
    Student1(int rollno, String name, int age){
        this.age = age;
        this.name = name;
        this.rollno = rollno;
    }
    public int compareTo(Student1 st){
        return this.name.compareTo(st.name);
    }
}