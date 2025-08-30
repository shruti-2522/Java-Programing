import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ArrayListEx2 {
    public static void main(String[] args) {

        List<String> l1=new ArrayList<String>();
        List<String> l2=new ArrayList<String>();

        l1.add("Shruti");
        l1.add("Manish");
        l1.add("Pratik");
        System.out.println("ArrayList l1"+l1);

        l2.addAll(l1);
        System.out.println("ArrayList l2:"+l2);

        l2.removeAll(l1);
        System.out.println("Remove all:"+l2);

        System.out.println("Using for each loop:");
        for(String s:l1){
            System.out.println(s);
        }
        System.out.println("Using for loop:");
        for(int i=0;i<l1.size();i++){
            System.out.println(""+l1.get(i));
        }

        System.out.println("Using Iterator::");
        Iterator i1= l1.iterator();
        if(i1.hasNext()){
            System.out.println(i1.next());
        }
    }

}
