import java.util.Arrays;
import java.util.HashMap;

public class MajorityElement {
    public static  void main(String[] args){
       int [] nums={3,2,3};
        System.out.println(BruteForceApproach(nums));
        System.out.println(MyHashingApproach(nums));
        System.out.println(HashingApproach(nums));
        System.out.println(BitManipulationApproach(nums));
        System.out.println(BoyerMooreVotingApproach(nums));
    }
    static  int BruteForceApproach(int [] nums){
        // Time Complexity is o(n)
        // Space Complexity is O(1)
        int res=0;
        for(int i=0;i<nums.length;i++){
            int c=1;
            for(int j=i+1;j<nums.length;j++){
                if(nums[i]==nums[j]){
                    c++;
                }
            }
            if(c>nums.length/2){
                res=nums[i];
            }
        }
        return res;
    }
    static  int MyHashingApproach(int [] nums){
        // Time Complexity is O(n)
        // Space Complexity is O(n) for HashMap
        HashMap<Integer,Integer> a= new HashMap<>();
        for(int n:nums){
            if(a.containsKey(n)){
                a.put(n,a.get(n)+1);
            }else{
                a.put(n,1);
            }
        }
        System.out.println(a);
        for(int val:a.keySet()){
            if(a.get(val)>nums.length/2){
                return  val;
            }
        }
        return -1;
    }
    static  int SortingApproach(int [] nums){
        // Time Complexity is O(nlog(n)) for Sorting Approach
        // Space Complexity is O(1)
        // After Sorting the Array then Majority of elements are present at the middle
        Arrays.sort(nums);
        return nums[nums.length/2];
    }
    static  int HashingApproach(int [] nums){
        // Time Complexity is O(n)
        // Space Complexity is O(n) 
        int res=0;
        int maxCount =0;
        HashMap<Integer,Integer> a= new HashMap<>();
        for(int n:nums){
            a.put(n,a.getOrDefault(n,0)+1);
            if(a.get(n)>maxCount){
                res=n;
                maxCount=a.get(n);
            }
        }
        return res;
    }
    static int BitManipulationApproach(int [] nums){
        // Time Complexity is O(n*32)
        // Space Complexity is O(32)
        int [] bit = new int [32];
        for(int n:nums){
            for(int i=0;i<32;i++){
                bit[i]+=(n>>i)&1;
            }
        }
        int res=0;
        for(int i=0;i<bit.length;i++){
            if(bit[i]>nums.length/2){
                res|=(1<<i);
            }
        }
        return res;
    }
    static  int BoyerMooreVotingApproach(int [] nums){
        // In this Approach count  intial is 0 then if count is 0 then assign the res= element then if not mateches like res!=n then decrease the count and if matches then count increases
        // Time Complexity is O(n)
        // Space Complexity is O(1)
        int res =0;
        int count=0;
        for(int n:nums){
            if(count==0){
                res=n;
            }
            count+=(n==res)?1:-1;
        }
        return  res;
    }
}
