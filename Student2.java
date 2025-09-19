// public class Student2 {
//     String name;
//     int rno;
//     double percent;

    // public Student2() {
    //     // this is know as defalter constructor
    // }

    // this is for constructor...
    // public Student2(String naam, int roll, double per) {
    //     name = naam;
    //     rno = roll;
    //     percent = per;
    // }
// for this
    // public Student2(String name, int rno, double percent) {
    //    this.name = name;
    //     this.rno = rno;
    //     this.percent = percent;
    // }
public class Student2 {
    String name;
    int rno;
    double percent;
    final String schoolName="PCCOE";
   // static int numberofstudents;
   private static int numberofstudents;

    public Student2(String naam, int roll, double per) {
        name = naam;
        rno = roll;
      percent = per;
      numberofstudents++;
    }
    public static int getNumberofstudents(){
        return numberofstudents;
    
        
    }
}
