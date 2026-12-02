import java.util.*;
class prefSumDiv{
    public int prefSumDiv(int[] nums,int k){
        HashMap<Integer,Integer>map=new HashMap<>();
        map.put(0,1);
        int pref_sum=0;
        int count=0;
        for(int i=0;i<nums.length;i++){
            pref_sum+=nums[i];
            int rem=pref_sum%k;
            if(rem<0){
                rem=(rem+k);
            }
            if(map.containsKey(rem)){
    count += map.get(rem);
}
        

map.put(rem, map.getOrDefault(rem, 0) + 1);
            }
        
        
        return count;
    }
    public static void main(String[] args) {

        prefSumDiv obj = new prefSumDiv();

        int[] nums = {4, 5, 0, -2, -3, 1};
        int k = 5;

        int result = obj.prefSumDiv(nums, k);

        System.out.println("Answer: " + result);
    }

}