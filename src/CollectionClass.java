import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class CollectionClass {
    public static void main(String[] args){
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        Collections.addAll(list,4,5,6,7);
        System.out.println(Collections.max(list));
        System.out.println(Collections.min(list));
        ArrayList<Integer> list2 = new ArrayList<>(list);
        Collections.copy(list2, list);
        System.out.println(list2);
        //sort method
        ArrayList<Integer> li = new ArrayList<>();
        Collections.addAll(li, 21, 56, 1, 3, 24, 25, 19);
        System.out.println(li);
        Collections.sort(li);
        System.out.println(li);
        Collections.sort(li,Collections.reverseOrder());
        System.out.println("In reverse order : " + li);
        //user defined objects sort
        ArrayList<Student> al = new ArrayList<>();
        al.add(new Student("Pranathi"));
        al.add(new Student("Sai"));
        al.add(new Student("Kalavagunta"));
        Collections.sort(al);
        System.out.println(al);
        Iterator<Student> it = al.iterator();
        while(it.hasNext()){
            System.out.println(it.next());
        }

    }
}
class Student implements Comparable<Student>{
    public String name;
    public Student(String name) {
        this.name = name;
    }
    public int compareTo(Student person){
        return name.compareTo(person.name);
    }
    public String toString(){
        return name;
    }
}
