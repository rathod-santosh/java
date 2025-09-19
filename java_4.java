public class java_4 {
    public static class Student {
        // this is class...
        String name;
        private int rno;
        double percent;
     
     }
     
//int the same their is no problem for private but class in different file its problems..........
   
    public static void main(String[] args) {
        // this is object...x and y are objects
        Student x=new Student();
        x.name="om";
        x.percent=95;
        x.rno=45;

       
        System.out.println(x.name);
        System.out.println(x.rno);
        System.out.println(x.percent);
        System.out.println();
        
    }
}

