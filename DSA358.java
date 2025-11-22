import java.util.*;
public class DSA358 {
    public static void main(String args[]){
        LinkedHashMap<String,Integer>lhm=new LinkedHashMap<>();
        lhm.put("India",100);
        lhm.put("China",150);
        lhm.put("US",60);
        lhm.put("Nepal",180);
        
        System.out.println(lhm);


        // tree map--:--

        TreeMap<String,Integer>tm=new TreeMap<>();
        tm.put("India",100);
        tm.put("China",150);
        tm.put("Nepal",60);
        tm.put("Australia",200);

        System.out.println(tm);
    }
}
