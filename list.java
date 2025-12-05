import java.util.*;
public class list {
public static void main(String[] args) {
    List<String>l1=new ArrayList<>();
    l1.add("apple");
    l1.add("banana");
    List<String>l2=new ArrayList<>();
      l2.add("chery");
        l2.add("date");
    List<String>l3=new ArrayList<>();
    l3.addAll(l1);
     l3.addAll(l2);
     System.out.println("list1:"+l1);
     System.out.println("list2:"+l2);
     System.out.println("merged list(l3):"+l3);
}
    
}