import java.util.HashMap;

public class SumofMaxandMinFrequency {
    public static  void main(String[] args){
        int [] nums ={1,1,2,2,3,4,5,5,5,5};
        int min=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;
        HashMap<Integer,Integer> a = new HashMap<>();
        for(int n:nums){
            int currVal=a.getOrDefault(n,0)+1;
            a.put(n,currVal);
        }
        for(int val :a.keySet()){
           max=Math.max(max,a.get(val));
           min=Math.min(min,a.get(val));
        }
        System.out.println(min);
        System.out.println(max);
        System.out.println("Sum"+" "+(max+min));
    }
}
