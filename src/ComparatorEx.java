import java.util.*;

public class ComparatorEx {
    public static void main(String[] args) {
        ArrayList<Student2> al = new ArrayList<>();
        al.add(new Student2(101, "Pranathi", 21));
        al.add(new Student2(102, "Sai", 24));
        al.add(new Student2(103,"Kalavagunta",20));

        System.out.println("Sorting by age");
        Collections.sort(al, new AgeComparator());
        Iterator it1 = al.iterator();
        while(it1.hasNext()) {
            Student2 s = (Student2)it1.next();
            System.out.println(s.rollno + " " + s.name + " " + s.age);
        }
        System.out.println("Sorting by Name");
        Collections.sort(al, new nameComparator());
        Iterator it2 = al.iterator();
        while(it2.hasNext()) {
            Student2 s = (Student2)it2.next();
            System.out.println(s.rollno + " " + s.name + " " + s.age);
        }
    }
}
class Student2{
    int rollno;
    String name;
    int age;
    Student2(int rollno, String name, int age){
        this.rollno = rollno;
        this.name = name;
        this.age = age;
    }
}
//Age comparator
class AgeComparator implements Comparator{
    public int compare(Object o1, Object o2){
        Student2 s1 = (Student2) o1;
        Student2 s2 = (Student2) o2;

        if(s1.age == s2.age) return 0;
        else if(s1.age > s2.age) return 1;
        else return -1;
    }
}
// name Comparator
class nameComparator implements Comparator{
    public int compare(Object o1, Object o2){
        Student2 s1 = (Student2) o1;
        Student2 s2 = (Student2) o2;

        return s1.name.compareTo(s2.name);
    }
}