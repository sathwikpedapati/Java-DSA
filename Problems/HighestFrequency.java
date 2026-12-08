import java.util.Arrays;
import java.util.HashMap;

public class HighestFrequency {
    public static  void main(String [] args){
        int [] nums={1,2,2,1,3};
        System.out.println(BruteForce(nums));
        System.out.println(Better(nums));
        System.out.println(Optimal(nums));
    }
    static  int BruteForce(int [] nums){
        // Time Complexity is O(n*n)
        // Space Complexity is O(1)
        int maxFreq=0;
        int res=nums[0];
        for(int i=0;i<nums.length;i++){
            int currfreq=0;
            for(int j=0;j<nums.length;j++){
                if(nums[i]==nums[j]){
                    currfreq++;
                }
            }
            if(maxFreq>currfreq || currfreq==maxFreq && nums[i]<res){
                maxFreq=currfreq;
                res=nums[i];
            }
        }
        return  res;
    }
    static  int Better(int [] nums){
        // Time Complexity is O(nlogn)  for O(nlogn) for sorting and O(n) for subsquence
        // Space Complexity is O(1)
        int start =0;
        int maxFreq=0;
        int res=nums[0];
        Arrays.sort(nums);
        while (start<nums.length){
            int end=start;
            while (end<nums.length && nums[start]==nums[end]){
                end++;
            }
            int currval=nums[start];
            int currFreq=end-start;
            if(maxFreq<currFreq || currFreq==maxFreq && currval<res){
                res=currval;
                maxFreq=currFreq;
            }
            start=end;
        }
        return  res;
    }
    static  int Optimal (int [] nums){
        // Time Complexity is O(n)
        // Space Complexity is O(k) for Hashmap Storage
        int maxFreq=0;
        int res=nums[0];
        HashMap<Integer,Integer> a= new HashMap<>();
        for(int n:nums){
            int currFreq=a.getOrDefault(n,0)+1;
            a.put(n,currFreq);
//            System.out.println(currFreq);
            if(maxFreq<currFreq || currFreq==maxFreq && n<res){
                maxFreq=currFreq;
                res=n;
            }
        }
        System.out.println(Arrays.toString(nums));
        return  res;
    }
}
