import java.util.*;
class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
      int[]count = new int[1001];
        for(int x: nums1){
            count[x]++;
        }
        List<Integer> ans =new ArrayList<>();
        for(int x: nums2){
            if(count[x]>0){
                ans.add(x);
                count[x]=0;
            }
        }
        int[]result =new int[ans.size()];
        for(int i=0;i<ans.size();i++){
            result[i]=ans.get(i);
        }
        return result;
    }
}