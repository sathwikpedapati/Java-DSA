import java.util.Scanner;

public class PerfectNumber {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int n = sc.nextInt();
        if(Optimal(n)){
            System.out.println(n+"is a Perfect Number");
        }else{
            System.out.println(n+" is not a perfect number");
        }
    }
    static boolean check(int num){
        int sum=1;
        for(int i=2;i<num;i++){
            if(num%i==0){
                sum=sum+i;
            }
        }
        return num==sum;
    }
    // Time Complexity is O(square root(n))
    // Space Complexity is O(1)
    static boolean Optimal(int num){
        int sum=1;
        for(int i=2;i*i<=num;i++){
            if(num%i==0){
                // For Perfect Square adding one time only
                if(i*i==num){
                    sum+=i;
                }else{
                //  If divide then add the i and num/i
                    sum=sum+i+(num/i);
                }
            }
        }
        System.out.println(sum);
        return  num==sum;
    }
}
