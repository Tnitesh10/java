import java.util.*;

public class DSA353 {
    public static void main(String args[]){
        //create hash map--
        HashMap<String,Integer>hm=new HashMap<>();
        
        //insert
        hm.put("India",100);
        hm.put("China",150);
        hm.put("US",200);

        System.out.println(hm);


        // get
        int population=hm.get("India");
        System.out.println(population);

        System.out.println(hm.get("Indonesia"));

        //ContainsKey

        System.out.println(hm.containsKey("India"));

        //remove

        System.out.println(hm.remove("China"));
        System.out.println(hm);


        //size 
        System.out.println(hm.size());

        //Is Empty

        System.out.println(hm.isEmpty());
    }
}
