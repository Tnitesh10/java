import java.util.*;
public class DSA2 {
    
        //     System.out.println();
        // }  
// // public static void main(String args[]){
//         ArrayList<ArrayList<Integer>>mainList=new ArrayList<>();
//         ArrayList<Integer>list1= new ArrayList<>();
//         ArrayList<Integer>list2= new ArrayList<>();
//         ArrayList<Integer>list3= new ArrayList<>();

//         for(int i=1;i<=5;i++){
//             list1.add(i*1);
//             list2.add(i*2);
//             list3.add(i*3);
//         }


//         mainList.add(list1);
//         mainList.add(list2);
//         mainList.add(list3);
       
//         System.out.println(mainList);



//         for(int i=0;i<mainList.size();i++){
//             ArrayList<Integer>currList=mainList.get(i);
//             for(int j=0;j<currList.size();j++){
//                 System.out.print(currList.get(j)+" ");
//             }





//brute force
    
   
    //public static int storeWater(ArrayList<Integer>height){
    //     int maxWater=0;
    //     //bruteforce -
    //     for(int i=0;i<height.size();i++){
    //         for(int j=i+ 1;j<height.size();j++){
    //             int ht=Math.min(height.get(i),height.get(j));
    //             int width=j-1;
    //             int currWater=ht*width;
    //             maxWater=Math.max(maxWater,currWater);

    //         }
    //     }return maxWater;
    // }




    // 2 pointer approach
    // public static int storeWater(ArrayList<Integer>height){
    //     int maxWater =0;
    //     int lp=0;
    //     int rp=height.size()-1;

    //     while(lp<rp){
    //         // calculator water area 
    //         int ht =Math.min(height.get(lp),height.get(rp));
    //         int width= rp - lp;
    //         int currWater = ht*width;
    //         maxWater=Math.max(maxWater,currWater);

    //         //update ptr
    //         if(height.get(lp)<height.get(rp)){
    //             lp++;
    //         }else{
    //             rp--;
    //         }
    //     }
    //     return maxWater;
    // }

    public static    boolean pairSum1(ArrayList<Integer>list,int target){
        int lp=0;
        int rp=list.size()-1;
        while(lp!=rp){
            //case1
            if(list.get(lp)+list.get(rp)==target){
                return true;
            }
            //case2
            if(list.get(lp)+list.get(rp)<target){
                lp++;
            }else{
                rp--;
            }
        }
        return false;
    }

    public static boolean pairSum2(ArrayList<Integer>list,int target){
       int bp=-1;
       int n= list.size();
       for(int i=0;i<list.size();i++){
        if(list.get(i)>list.get(i+1)){
              bp = i;
            break;
        }
      }
      int lp=bp+1;
      int rp=bp;

      while(lp!=rp){
        //case1
        if(list.get(lp)+list.get(rp)==target){
            return true;
        }
        // case 2
        if(list.get(lp)+list.get(rp)<target){
            lp=(lp+1)%n;
        }else{
            //case3
            rp=(n+rp-1)%n;
        }
      }
      return false;



    }
    public static void main(String args[]){
        ArrayList<Integer>list=new ArrayList<>();
      //11,15,6,8,9,10;
        list.add(11);
        list.add(15);
        list.add(6);
        list.add(8);
        list.add(10);
    
        int target=16;

        System.out.println(pairSum2(list,target));





    }
    
}
