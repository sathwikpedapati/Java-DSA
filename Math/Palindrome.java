import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int n= sc.nextInt();
        System.out.println(method(n));
        System.out.println(BruteForce(n));
        System.out.println(Optimal(n));
    }
    // O(log10N)
    // n-n/10-n/100-....-1
    // n/10**k=1
    // k=log10(n)
    // Time Complexity is O(logn)
    // Space Complexity is O(1)
    static boolean method(int num){
      int r=0;
      int temp=num;
      while(temp>0){
        int last =temp%10;
        r=r*10+last;
        temp=temp/10;
      }
      return num==r;
    }
    // Time Complexity O(logn)+o(logn) = o(logn)
    // Space Complexity O(logn)
    static  boolean BruteForce(int num){
        if(num<0){
            return  false;
        }
        // For this Conversion O(logn)
        String s= Integer.toString(num);
        System.out.println(s);
        int l=0;
        int r=s.length()-1;
        // For this divison then d/2 then O(logn)
        while(l<=r){
            if(s.charAt(l)!=s.charAt(r)){
                return false;
            }
            l++;
            r--;
        }
        return true;
    }
    // Time Complexity is O(logn)
    // Space Complexity is O(1)
    // In this Approach comparing the reverse the secondhalf and compare with first half and if num and reverse num digits count are same num==revnum and or else odd digits then num == revnum/10
    static  boolean Optimal(int num){
        if(num<0 || num%10==0 && num!=0){
            return  false;
        }
        int revnum=0;
        while(num>revnum){
            int last =num%10;
            revnum=revnum*10+last;
            num/=10;
        }
        return  num==revnum||num==revnum/10;
    }
}
