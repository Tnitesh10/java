import java.util.*;
public class DSA34VI {
    static class Heap{
        ArrayList<Integer>arr=new ArrayList<>();
        public void add(int data){
            // add at last idx
            arr.add(data);
            int x=arr.size()-1;//x is child index
            int par=(x-1)/2; //par index
            while(arr.get(x)< arr.get(par)){
                //swap 
                int temp=arr.get(x);
                arr.set(x,arr.get(par));
                arr.set(par,temp);
            }
        }
    }

    public static insertNode(int[]arr,int n,int key){
        n=n+1;
        arr[n-1]=key;
        
    }

    public static void main(String args[]){
        int arr[]={2,3,4,5,10};
        int n=arr.length;
        n=insertRoot(arr,1)
        printArray(arr,1)
    }
    
}
