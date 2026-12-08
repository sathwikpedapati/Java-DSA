import java.util.HashMap;
import java.util.*;
public class SecondHighestFrequency {
    public static void main(String [] args) {
        int [] nums={1, 2, 2, 3, 3, 3};
        // Here Finding the second most  frequent element having the same frequency then find out lowest one
        System.out.println(BruteForce(nums));
        System.out.println(Better(nums));
        System.out.println(Hashing(nums));
    }
    static int BruteForce(int [] nums){
        // Time Complexity is O(n2)
        // Space Complexity is O(1)
        if(nums.length<=1){
            return -1;
        }
        int maxFreq=0;
        int secondmaxFreq=0;
        int maxElement=-1;
        int secondmaxElement=-1;
        for(int i=0;i<nums.length;i++){
            int currFreq=0;
            for(int j=0;j<nums.length;j++){
                if(nums[i]==nums[j]){
                    currFreq++;
                }
            }
            if(currFreq>maxFreq){
                secondmaxElement=maxElement;
                secondmaxFreq=maxFreq;
                maxElement=nums[i];
                maxFreq=currFreq;
            }
            else if(currFreq==maxFreq){
                maxElement=Math.min(maxElement,nums[i]);
            }
            else if(currFreq<maxFreq && currFreq>secondmaxFreq){
                secondmaxElement=nums[i];
                secondmaxFreq=currFreq;
            }
            else if(currFreq==secondmaxFreq){
                secondmaxElement=Math.min(secondmaxElement,nums[i]);
            }
        }
        return  secondmaxElement;
    }
    static  int Better(int [] nums){
        // Time Complexity is O(nlogn) and o(nlogn) for Sorting and O(n) for subsquence
        // Space Complexity is O(1)
        Arrays.sort(nums);
//        System.out.println(Arrays.toString(nums));
        int maxElement =-1;
        int secondmaxElement =-1;
        int maxFreq=0;
        int secondmaxFreq=0;
        int start=0;
        while(start<nums.length){
            int end=start;
            while(end<nums.length && nums[start]==nums[end]){
                end++;
            }
            int currElement =nums[start];
            int currFreq=end-start;
            if(currFreq>maxFreq){
                secondmaxElement=maxElement;
                secondmaxFreq=maxFreq;
                maxFreq=currFreq;
                maxElement=currElement;
            }
            else if(currFreq==maxFreq){
                maxElement=Math.min(currElement,maxElement);
            }
            else if(currFreq<maxFreq && currFreq>secondmaxFreq){
                secondmaxFreq=currFreq;
                secondmaxElement=currElement;
            }
            else if(currFreq== secondmaxFreq){
                secondmaxElement=Math.min(secondmaxElement,currElement);
            }
            start=end;
        }
//        System.out.println("Max Freq"+" "+maxFreq);
//        System.out.println("Second Max Freq"+" "+secondmaxFreq);
//        System.out.println("Second Element"+" "+secondmaxElement);
//        System.out.println("Max Element"+" "+maxElement);
        return secondmaxElement;
    }
    static  int Hashing(int [] nums){
        // Time Complexity is O(n)
        // Space Complexity is O(k) for Hashmap Storage
        HashMap<Integer,Integer> a = new HashMap<>();
        for(int n:nums){
            a.put(n,a.getOrDefault(n,0)+1);
        }
        int maxElement =-1;
        int secondmaxElement=-1;
        int maxFreq=0;
        int secondmaxFreq=0;
        for(int val:a.keySet()){
            if(a.get(val)>maxFreq){
                secondmaxElement=maxElement;
                secondmaxFreq=maxFreq;
                maxFreq=a.get(val);
                maxElement=val;
            }
            else if(a.get(val)==maxFreq){
                maxElement=Math.min(maxElement,val);
            }
            else if(a.get(val)>secondmaxFreq && a.get(val)<maxFreq){
                secondmaxElement=val;
                secondmaxFreq=a.get(val);
            }
            else if(a.get(val)==secondmaxFreq){
                secondmaxElement=Math.min(secondmaxElement,val);
            }
        }
        return secondmaxElement;
    }
}
