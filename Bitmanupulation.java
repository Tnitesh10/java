import java.util.*;
public class Bitmanupulation {
    public static void oddOrEven(int n){
        int bitMask=1;
        if((n& bitMask)==0){
            System.out.println("even number");
        }else{
            System.out.println("odd number");
        }
    }


    public static int getIthBit(int n,int i){
        int bitMask=1<<i;
        if((n&bitMask)==0){
            return 0;
        }else{
            return 1;
        }
    }

    public static int setIthBit(int n,int i){
        int bitMask=1<<i;
        return n|bitMask;
    }

    public static int clearIthBit(int n,int i){
        int bitMask=~(1<<i);
        
        
      return n&bitMask;
    }

    public static int updateIthBit(int n,int i,int newBit){
        n=clearIthBit(n,i);
        int bitMask= newBit<<i;
        return n|bitMask;
    }

    public static int clearIBits(int n,int i){
        int bitMask=(~0)<<i;
        return n & bitMask;

    }


    public static int clearBitsinRange(int n,int i,int j){
        int a=((~0)<<(j+1));
        int b=(1<<i)-1;
        int bitMask=a|b;
        return n &bitMask;
    }


    public static boolean isPowerofTwo(int n){
        return(n&(n-1))==0;
    }

    //countset bits
    public static int countSetBits(int n){
        int count=0;
        while(n>0){
            if((n&1)!=0){
                count++;
            }
            n=n>>1;
        }
        return count;
    }

    public static int fastExpo(int a,int n){
        int ans=1;
        while(n>0){
            if((n&1)!=0){
                ans=ans*a;
            }
            a=a*a;
            n=n>>1;
        }
        return ans;
    }

    // 
    // public static void main (String args[]){
    //     int x=3,y =4;
    //     System.out.println("Before swap:x = "+ x +" and y= "+y);
    //     x=x^y;
    //     y=x^y;
    //     x=x^y;
    //     System.out.println("After swap:x=" + x +" and y= "+y);
    // }






    //prctic question.3
    // public static void main(String args[]){
    //     int x=6;
    //     System.out.println(x +" +"+1 +" is "+ -~x);
    //      x=-4;
    //     System.out.println(x +" +"+1 +" is "+ -~x);

    //      x=8;
    //     System.out.println(x +" +"+1 +" is "+ -~x);
    // }

     
      //PRACTCE QUESTION 4....
      public static void main(String args[]){
        for(char ch='A'; ch <='Z';ch++){
            System.out.println((char)(ch |' '));
        }
      }











        //System.out.println(fastExpo(7,5));
        //System.out.println(countSetBits(16));                                     
        // oddOrEven(7);
        // oddOrEven(1998);
        // oddOrEven(40);

        // System.out.println((5 & 6));/
        // System.out.println((5 | 6));
        // System.out.println((5 ^ 6));
        //System.out.println((~5));
        //System.out.println(5<<2);
        //System.out.println(6>>1);
    

    
}
