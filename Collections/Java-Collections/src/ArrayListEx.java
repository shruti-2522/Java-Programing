import java.util.ArrayList;
import java.util.List;

public class ArrayListEx {

    public static void main(String[] args) {
        //Declare arraylist
       // ArrayList a1=new ArrayList();
        List<String> l1=new ArrayList<String>();

        //add
        l1.add("Shruti");
        l1.add("Nikita");
        l1.add("Hitesh");
        l1.add("Pradhunya");
        System.out.println("ArraysList:"+l1);
        l1.add(0,"Manish");
        System.out.println("Adding element into ArraysList:"+l1);
        l1.remove("Hitesh");
        System.out.println("removing element into ArraysList:"+l1);
        System.out.println("Size of List:"+l1.size());
        System.out.println("Get elements ::"+l1.get(0));
        l1.set(0,"Manish Shinde");
        System.out.println("Replace:"+l1);

    }
}

