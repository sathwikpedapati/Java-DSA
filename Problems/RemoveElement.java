import java.util.ArrayList;
import java.util.Arrays;

public class RemoveElement {
    public static  void main(String [] args){
      int [] num={3,2,2,3};
      int val=2;
      int [] two={3,2,2,3};
      int v=2;
      System.out.println(BruteForceApproach(num,val));
      System.out.println(TwoPointerApproach(two,v));
    }
    static int BruteForceApproach(int [] nums,int val){
        // Time Complexity is O(n) for ArrayList
        // Space Complexity is O(n)
        ArrayList<Integer> a= new ArrayList<>();
        for(int n:nums){
            if(n!=val){
                a.add(n);
            }
        }
        for(int i=0;i<a.size();i++){
            nums[i]=a.get(i);
        }
        System.out.println(a);
        return  a.size();
    }
    static  int TwoPointerApproach(int [] nums,int val){
        // Time Complexity is O(n)
        // Space Complexity is O(1)  for Single Variable
        int slow=0;
        int fast=0;
        int c=0;
        while(slow<nums.length && fast<nums.length){
            if(nums[fast]!=val){
                nums[slow++]=nums[fast];
                c++;
            }
            fast++;
        }
        System.out.println(Arrays.toString(nums));
        return  c;
    }
}
