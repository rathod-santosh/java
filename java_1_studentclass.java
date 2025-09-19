import java.util.Scanner;

public class java_1_studentclass {

    //creating a new data type it same as struct classs in int main function
    // public static class student {
    //     // this is class...
    //  String name;
    //  int rno;
    //  double percent;
        
    // }
    // object are real life entities
    // classes are blueprints
    public static void main(String[] args) {
        // this is object...x and y are objects
        // student x=new student();
        // x.name="om";
        // x.percent=95;
        // x.rno=45;
        // System.out.println(x.name);
        // System.out.println(x.rno);
        // System.out.println(x.percent);
        // System.out.println();

        // student y = new student();
        // y.name="Ram";
        // y.percent=90;
        // y.rno=50;
        // System.out.println(y.name);
        // System.out.println(y.percent);
        // System.out.println(y.rno);

        // red light not effect alll..............

        Scanner sc= new Scanner(System.in);
        Student z=new Student();

        //for string use nextLine()
        System.out.println("My name:");
        z.name = sc.nextLine();
        System.out.println(z.name);

        //for double use nextDouble
        System.out.println("My percentage:");
        z.percent = sc.nextDouble();
        System.out.println(z.percent);

        //for int use nextInt
        System.out.println("My roll number:");
        z.rno = sc.nextInt();
        System.out.println(z.rno);
        
    }
}