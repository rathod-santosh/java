// import java.util.Scanner;

public class java_6{

   //this for constructor...
    public static void main(String[] args) {
       
        //Student2 x =new Student2();
        // System.out.println(x.name);
        // System.out.println(x.percent);
        // System.out.println(x.rno);

        // //
        //  Student2 y =new Student2("santosh",145,935);
        // System.out.println(y.name);
        // System.out.println(y.percent);
        // System.out.println(y.rno);

// error found if not made defaulter function
        // x.name="om";
        // x.percent=95;
        // x.rno=45;

      
        // System.out.println(x.name);
        // System.out.println(x.rno);
        // System.out.println(x.percent);
        // // System.out.println();
        // System.out.println(x.getRno());
        // System.out.println();

        //this is for final...
        // Student2 x =new Student2();
        //   x.name="om";
        // x.percent=95;
        // x.rno=45;
        // // x.schoolName="abs";  if we final in the class we cant be change its name...
        // System.out.println(x.schoolName);

      
        // System.out.println(x.name);
        // System.out.println(x.rno);
        // System.out.println(x.percent);
        // // System.out.println();
        // System.out.println(x.getRno());
        // System.out.println();
       
        //static function
        //System.out.println(Student2.numberofstudents);

    //      Student2 x =new Student2("santosh",145,935);
    //      System.out.println(x.numberofstudents);
    //      Student2 y =new Student2("om",13,93);
    //    System.out.println(y.numberofstudents);//error not effect
        
    //    Student2 z =new Student2("ram",133,3);
    //    System.out.println(z.numberofstudents);//error not effect
        System.out.println(Student2.getNumberofstudents());
    Student2 x =new Student2("santosh",145,935);
         System.out.println(x.getNumberofstudents());
         Student2 y =new Student2("om",13,93);
       System.out.println(y.getNumberofstudents());//error not effect
        
    
    }
}



