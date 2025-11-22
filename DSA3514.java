import java.util.*;
public class DSA3514 {
    public static void main(String args[]){
        HashSet<String>cities=new HashSet<>();
        cities.add("delhi");
        cities.add("bengaluru");
        cities.add("lucknow");
        cities.add("mumbai");
        System.out.println(cities);

        LinkedHashSet<String>lhs=new LinkedHashSet<>();
        lhs.add("delhi");
        lhs.add("bengaluru");
        lhs.add("lucknow");
        lhs.add("Mumbai");

        System.out.println(lhs);

        //TreeSet

        TreeSet<String>ts=new TreeSet<>();
        ts.add("delhi");
        ts.add("bangaluru");
        ts.add("lucknow");
        ts.add("mumbai");

        System.out.println(ts);
    }
}
