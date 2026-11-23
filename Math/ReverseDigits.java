import java.util.Scanner;

public class ReverseDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(method(n));
        System.out.println(StringMethod(n));
    }
    // O(log10N)
    // n-n/10-n/100-....-1
    // n/10**k=1
    // k=log10(n)
    static int method(int num){
        boolean isNegative =(num<0);
        int r=0;
        int n=Math.abs(num);
        while(n>0){
            int last =n%10;
            r=r*10+last;
            n=n/10;
        }
        if(isNegative){
            return - r;
        }
        return r;
    }
    // Time Complexity is O(d)  // Where d is number of digits is processed twice
    // Space Complexity is O(d)
    static  int StringMethod(int num){
        boolean isNegative=(num<0);
        String s=String.valueOf(Math.abs(num));
        String reverse=new StringBuilder(s).reverse().toString();
        int revNum= Integer.parseInt(reverse);
        return isNegative ? -revNum:revNum;
    }
}
