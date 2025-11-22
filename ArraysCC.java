// import java.util.*;
// public class ArraysCC {
//     public static void update(int marks[]){
//         for(int i=0;i<marks.length;i++){
//             marks[i]=marks[i] +1;
//         }
//     }
        
    
//     public static void main(String args[]){
//         int marks[]={96,97,89};
//         update(marks);

//         for(int i=0;i<marks.length;i++){
//             System.out.print(marks[i]+" ");
//         }
//         System.out.println();
       
//     }

// }

// import java.util.*;
// public class ArraysCC{
//     public static int linearSearch(int numbers[],int key){
//         for(int i=0;i<numbers.length;i++){
//             if(numbers[i]==key){
//                 return i;
//             }
//         }
//         return -1;
//     }

//     public static void main(String args[]){
//         int numbers[]={2,4,6,8,10,12,14,16,15};
//         int key=109;

//         int index = linearSearch(numbers,key);
//         if(index == -1){
//             System.out.println("Not found key");
//         }else{
//             System.out.println("key is at index "+index);
//         }
//     }
// }


// import java.util.*;
// public class ArraysCC{


//     public static int getLargest(int numbers[]){

//          int largest= Integer.MIN_VALUE;

//          for(int i=0;i<numbers.length;i++){
//              if(largest < numbers[i]){
//               largest = numbers[i];
//             }
//         }
//         return largest;
//     }

//       public static void main(String args[]){
//          int numbers[] = {1,6,9,8,74,52};
//          System.out.println("largest value is : "+getLargest(numbers));
//     }
// } 

//BINARY SEARCH

// import java.util.*;
// public class ArraysCC{
//     public static int binarySearch(int numbers[],int key){
//         int start=0, end = numbers.length-1;
//         while(start <= end){
//             int mid = (start+ end)/2;

//             if(numbers[mid]==key){
//                 return mid;
//             }
//             if(numbers[mid]>key){
//                 start= mid+1;
//             }else{
//                 end=mid-1;
//             }
//         }
//         return -1;
//     }
//     public static void main(String args[]){
//         int numbers[]={4,46,89,74,5,25};
//         int key=89;
//         System.out.println("index for key is: " +binarySearch(numbers ,key));
//     }
// }


//REVERSE AN ARRAY

// import java.util.*;
// public class ArraysCC{
//     public static void reverse(int numbers[]){
//         int first=0, last=numbers.length-1;
//         while(first<last){
//             int temp=numbers[last];
//             numbers[last]=numbers[first];
//             numbers[first]=temp;

//             first++;
//             last--;
//         }
//     }
//     public static void main(String args[]){
//         int numbers[]={2,4,6,8,10};

//         reverse(numbers);
//         for(int i=0;i<numbers.length; i++){
//             System.out.print(numbers[i]+" ");
//         }
//         System.out.println();
//     }
// }

// import java.util.*;
// public class ArraysCC{
//     public static void printPairs(int numbers[]){
//         for(int i=0;i<numbers.length;i++){
//             int curr=numbers[i];
//             for(int j=i+1;j<numbers.length;j++){
//                 System.out.print("(" +curr +"," +numbers[j] + ")");

//             }
//             System.out.println();
//         }
//     }
//     public static void main(String args[]){
//         int numbers[]={4,6,8,10,12};
//         printPairs(numbers);
//     }
// }

// import java.util.*;
// public class ArraysCC{
//     public static void printSubarrays(int numbers[]){
//         for(int i=0;i<numbers.length;i++){
//             int start=i;
//             for(int j=i;j<numbers.length;j++ ){
//                 int end=j;
//                 for(int k =start;k<=end;k++){
//                     System.out.print(numbers[k]+" ");
//                 }
//                 System.out.println();
//             }
//             System.out.println();
//         }
//     }
//     public static void main(String args[]){
//         int numbers[]={2,4,6,8,10}; 
//         printSubarrays(numbers);
//     }
// }

// import java.util.*;
// public class ArraysCC{
//     public static void maxSubarraysSum(int numbers[]){
//         int currSum=0;
//         int maxSum=Integer.MIN_VALUE;
//         for(int i=0;i<numbers.length;i++){
//             int start=i;
//             for(int j=i;j<numbers.length;j++ ){
//                 int end=j;
//                 currSum=0;
//                 for(int k =start;k<=end;k++){
//                     currSum +=numbers[k];
//                 }
//                 System.out.println(currSum);
//                 if(maxSum<currSum){
//                     maxSum = currSum;
//                 }
//             }
//         }
//         System.out.println("max sum = " + maxSum);
//     }
//     public static void main(String args[]){
//         int numbers[]={1,-2,6,-1,3}; 
//         maxSubarraysSum(numbers);
//     }
//  }

import java.util.*;
public class ArraysCC{
    public static void maxSubarraysSum(int numbers[]){
        int currSum=0;
        int maxSum=Integer.MIN_VALUE;
        int prefix[]=new int[numbers.length];
        prefix[0] = numbers[0];

        for(int i=1;i<prefix.length;i++){
            prefix[i]=prefix[i-1] +numbers[i];
        }


        for(int i=0;i<numbers.length;i++){
            int start=i;
            for(int j=i;j<numbers.length;j++ ){
                int end=j;
                currSum= start ==0?prefix[end]:prefix[end] -prefix[start-1];
                
                if(maxSum<currSum){
                    maxSum = currSum;
                }
            }
        }
        System.out.println("max sum = " + maxSum);
    }


    public static void kadanes(int numbers[]){
        int ms=Integer.MIN_VALUE;
        int cs = 0;
        for(int i=0;i<numbers.length;i++){
            cs=cs+numbers[i];
            if(cs <0){
                cs =0;
            }
            ms=Math.max(cs,ms);
        }
        System.out.println("our max subarray is: " +ms);
    }





    //TRAPPED RAINWATER


    public  static int trappedRainwater(int height[]){
        int n= height.length;
        int leftMax[]= new int[n];
        leftMax[0]=height[0];
        for(int i=1;i<n;i++){
            leftMax[i]=Math.max(height[i],leftMax[i-1]);
        }

        int rightMax[]=new int[n];
        rightMax[n-1]=height[n-1];
        for(int i=n-2;i>=0;i--){
            rightMax[i] = Math.max(height[i],rightMax[i+1]);
        }
        int trappedWater=0;
        for(int i=0;i<n;i++){
            int waterLevel = Math.min(leftMax[i],rightMax[i]);
            trappedWater += waterLevel-height[i];
        }
        return trappedWater;

    }



    public static int buyAndSellStocks(int prices[]){
        int buyPrice = Integer.MAX_VALUE;
        int maxProfit=0;

        for(int i=0;i<prices.length;i++){
            if(buyPrice<prices[i]){
                int profit=prices[i]-buyPrice;
                maxProfit=Math.max(maxProfit,profit);
            }else{
                buyPrice=prices[i];
            }
        }
        return maxProfit;
    }
    public static void main(String args[]){
        //int height[]={4,2,0,6,3,2,5}; 
        //System.out.println(trappedRainwater(height));
        int prices[]={7,1,5,3,6,4};
        System.out.println(buyAndSellStocks(prices));
    }
 }