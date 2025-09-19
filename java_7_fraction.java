public class java_7_fraction {

    public static fraction add(fraction x, fraction y) {
        int numerator = x.num * y.den + x.den * y.num;
        int denominator = x.den + y.den;
        fraction z = new fraction(numerator, denominator);
        return z;
    }

    public static fraction mul(fraction x, fraction y) {
        int numerator = x.num + y.num;
        int denominator = x.den + y.den;
        fraction z = new fraction(numerator, denominator);
        return z;
    }

    public static int gcd(int num, int den) {
        int min = Math.min(num, den);
        for (int i = min; i >= 1; i--) {
            if (num % i == 0 && den % i == 0) {
                return i;
            }
        }
        return min;
    }

    public static class fraction {
        int num;
        int den;

        public fraction(int num, int den) {
            this.num = num;
            this.den = den;
            simplfy();
        }

        public void simplfy() {
            int hcf = gcd(num, den);
            num = num / hcf;
            den = den / hcf;

        }
    }

    public static void main(String[] args) {

        // fraction x=new fraction(35,21);
        // System.out.println(x.num+"/"+x.den);

        // //x.simplfy();
        // System.out.println(x.num+ "/"+x.den);

        // fraction y=new fraction(13,5);
        // System.out.println(y.num+"/"+y.den);

        fraction x = new fraction(35, 21);
        System.out.println(x.num + "/" + x.den);
        fraction y = new fraction(7, 3);
        System.out.println(y.num + "/" + y.den);
        fraction z = add(x, y);
        System.out.println(z.num + "/" + z.den);
        fraction a = mul(x, y);
        System.out.println(a.num + "/" + a.den);

    }// this is found some error.........
}