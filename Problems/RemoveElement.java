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
      int [] optimal={3,2,2,3};
      int value=3;
        System.out.println(OptimalTwoPointerApproach(optimal,value));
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
        while(slow<nums.length && fast<nums.length){
            if(nums[fast]!=val){
                nums[slow++]=nums[fast];
            }
            fast++;
        }
        System.out.println(Arrays.toString(nums));
        return  slow;
    }
    static int OptimalTwoPointerApproach(int [] nums,int val){
        int i=0;
        int j=nums.length-1;
        // under while(left<=right)
        // Approach is left and right are equal to val then right--
        // if left element is not equal to val then left ++
        // remaining two conditions are not satisified then swap(left,right) and left++ and right--
        // Time Complexity is O(n)
        // Space Complexity is O(1)
        while(i<=j){
            if(nums[i]!=val){
                i++;
            }else if(nums[j]==val){
                j--;
            }else{
                int temp=nums[i];
                nums[i]=nums[j];
                nums[j]=temp;
                i++;
                j--;
            }
        }
        System.out.println(Arrays.toString(nums));
        return i;
    }
}
