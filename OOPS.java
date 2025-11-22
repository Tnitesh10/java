public class OOPS {
//     public static void main(String args[]){
//         Pen p1=new Pen();
//         p1.setColor("Blue");
//         System.out.println(p1.getColor());
//         p1.setTip(5);
//         System.out.println(p1.getTip());


//     //  BankAccount myAcc=new BankAccount();
//     //  myAcc.username=" Nitesh tiwari";
//     //  myAcc.setPassword="akku";
//     }
    
// }

// class Pen{
//     private String color;
//     private int tip;

//     String getColor(){
//         return this.color;
//     }


//     int getTip(){
//         return this.tip;
//     }

//     void setColor(String newColor){
//        this.color= newColor;
//     }
//     void setTip(int tip){
//         this.tip=tip;
//     }



// class BankAccount{
//     public String username;
//     public String password;
//     public void setPassword(String pwd){
//         password=pwd;
//     }
// }
// class Student{
//     String name;
//     int age;
//     float percentage;


//     void calcPercentage(int phy,int chem,int maths){
//         percentage=(phy+chem+maths)/3;
//     }
// }


    public static void main(String args[]){
    // Student s1=new Student("Nitesh");
    // Student s2=new Student();
    // Student s3=new Student(100220135);
    // System.out.println(s1.name);
    // System.out.println(s3);
       Student s1= new Student();
       s1.name="Nitesh";
       s1.roll= 35;
       s1.password="abvd";
       s1.marks[0]=89;
       s1.marks[1]=95;
       s1.marks[2]=100;

       Student s2= new Student(s1);
       s2.password="xyz";
       for(int i=0;i<3;i++){
        System.out.println(s2.marks[i]);
       }
    }
}
class Student{
    String name;
    int roll;
    String password;
    int marks[];

    // shallow copy constructor
    // Student(Student s1){
    //     marks=new int[3];
    //     this.name=s1.name;
    //     this.roll=s1.roll;
    //     for(int i=0;i<marks.length;i++){
    //         this.marks[i]=s1.marks[i];
    //     }




    //deep copy constructor
    Student(Student s1){
        marks=new int[3];
        this.name=s1.name;
        this.roll=s1.roll;
        for(int i=0;i<marks.length;i++){
            this.marks[i]=s1.marks[i];
        }
    }

    Student(){
        marks=new int[3];
        System.out.println("constructor is called...");
    }
    Student(String name){
        marks=new int[3];
        this.name=name;
    }
    Student(int roll){
        marks=new int[3];
        this.roll=roll;
    }
}