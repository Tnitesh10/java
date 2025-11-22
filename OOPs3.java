// public class OOPs3 {

    //method overloading 
//     public static void main(String args[]){
//         Calculator calc =new Calculator();
//         System.out.println(calc.sum(1,2));
//         System.out.println(calc.sum((float)1.5,(float)2.5));
//         System.out.println(calc.sum(1,4,9));


//     }
    
// }

// class Calculator{
//     int sum(int a,int b){
//         return a+b;
//     }

//     float sum(float a,float b){
//         return a+b;
//     }

//     int sum(int a,int b,int c){
//         return a+b+c;
//     }
//METHOD OVERRIDING
//     public static void main(String args[]){
//         Deer d=new Deer();
//         d.eat();

//     }
// }
// class Animal{
//     void eat(){
//         System.out.println("eats anything");
//     }
// }

// class Deer{
//     void eat(){
//         System.out.println("eats grass");
//     }
// }

// public class OOPs3{
//     public static void main(String args[]){
//         Queen q = new Queen();
//         q.moves();
//     }
// }

// interface ChessPlayer{
//     void moves();
// }
// class Queen implements ChessPlayer{
//     public void moves(){
//         System.out.println("up,down,left,right,diagonal(in all direction)");
//     }
// }
// class Rook implements ChessPlayer{
//     public void moves(){
//         System.out.println("up,down,left,right");
//     }
// }

// class King implements ChessPlayer{
//     public void moves(){
//         System.out.println("up,down,left,right,diagonal_(by 1 step)");
//     }
// }


public class OOPs3{
    public static void main(String args[]){
        Horse h=new Horse();
        System.out.println(h.color);
    }
}
class Animal{
    String color;
    Animal(){
        System.out.println("animal constructor is called");
    }
}

class Horse extends Animal{
    Horse(){
        super.color="brown";
        System.out.println("horse constructor is called");
    }
}