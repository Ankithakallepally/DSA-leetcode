
import java.util.*;
class subArraySum {
    public int subArraySum(int[] nums, int k) {
        HashMap<Integer,Integer>map=new HashMap<>();
        map.put(0,1);
        int count=0;
        int sum=0;
        for(int i=0;i<nums.length;i++){
        sum=sum+nums[i];
        int prefixsum=sum-k;
        if(map.containsKey(prefixsum)){
            count=count+map.get(prefixsum);
        }
        map.put(sum,map.getOrDefault(sum,0)+1);

        }
        return count;
        }
        public static void main(String[] args) {

    subarraySum obj = new subarraySum();

    int[] nums = {1, 2, 3};
    int k = 3;

    System.out.println(obj.subarraySum(nums, k));
}

}


