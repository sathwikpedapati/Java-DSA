import java.util.Scanner;

public class Armstrong {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println(method(n));
        System.out.println(Optimal(n));
    }
    static boolean method(int num){
        int c=0;
        int t1=num;
        int t2=num;
        int res=0;
        // Counting Digits
        while(t1>0){
           c++;
           t1/=10;
        }
        // Summation
        // O(log10N)
        // n-n/10-n/100-....-1
        // n/10**k=1
        // k=log10(n)
        while(t2>0){
            int last=t2%10;
            int powerval=1;
            for(int i=0;i<c;i++){
                powerval=powerval*last;
            }
            System.out.println(powerval);
            res=res+powerval;
            t2/=10;
        }
        return res==num;
    }
    // Time Complexity is O(dlogd) d is count and power calculation is O(logd) where d =log10(n)
    // Space Complexity is O(1)
    static  boolean Optimal(int num){
        if(num<0){
            return false;
        }
        int digits=count(num);
        System.out.println(digits);
        int output=0;
        int temp =num;
        while(num>0){
            int digit = num%10;
            output=output+fastpowerExponention(digit,digits);
            System.out.println(output);
            num/=10;
        }
        return temp==output;
    }
    static  int count(int num){
        int c=0;
        while(num>0){
            c++;
            num/=10;
        }
        return  c;
    }
    static  int fastpowerExponention(int base,int exponent){
        int res=1;
        while(exponent>0){
            if((exponent&1)==1){
                res*=base;
            }
            base*=base;
            exponent>>=1;
        }
        return res;
    }
}
