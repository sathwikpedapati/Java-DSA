import java.util.Scanner;

public class Euclidean{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        result(a, b);   
    }
    // Time Complexity is O(log(min(a,b))
    // Space Complexity is O(1)
    // Formula is a=bq+r
    static void result(int m,int n){
        while(n!=0){
            int temp=m;
            m=n;
            n=temp%n;
        }
        System.out.println("GCD "+m);
    }
}