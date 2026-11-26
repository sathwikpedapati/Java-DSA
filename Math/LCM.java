import java.util.Scanner;
// using the formula a*b = hcf*lcm
public class LCM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        System.out.println(Bruteforce(a, b));
        System.out.println(Optimal(a,b));
    }
    // Time Complexity is O(log(min(a,b)))
    // Space Complexity is O(1)
    static int Optimal(int m,int n){
        int k =Math.min(m, n);
        int gcd=1;
        for(int i=2;i<=k;i++){
            if(m%i==0 && n%i==0){
                gcd=i;
            }
        }
        return (m*n)/gcd;
    }
    // Time Complexity is O(min(a,b))
    // Space Complexity is O(1)
    static  int Bruteforce(int m,int n){
        int large =Math.max(m,n);
        int small=Math.min(m,n);
        int res=large;
        while((res % small) != 0){
            res+=large;
        }
        return res;
    }
}
