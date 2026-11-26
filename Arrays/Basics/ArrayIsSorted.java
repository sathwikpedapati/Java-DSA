import java.util.*;
public class ArrayIsSorted {
    public static void main(String args[]) {
        int [] nums={1,2,2,3,4};
        System.out.println(BruteForce(nums));
        System.out.println(Optimal(nums));
    }
    // Time Complexity is O(n2)
    // Space Complexity is O(1)
    static  boolean BruteForce(int [] nums){
        for(int i=0;i<nums.length-1;i++){
            for(int j=i+1;j<nums.length;j++){
                if(nums[i]>nums[j]){
                    return false;
                }
            }
        }
        return true;
    }
    // Time Complexity is O(n)
    // Space Complexity is O(1)
    static  boolean Optimal(int [] nums){
        for(int idx=1;idx<nums.length;idx++){
            if(nums[idx]<nums[idx-1]){
                return  false;
            }
        }
        return  true;
    }
}
