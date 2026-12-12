class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int lft=0;
        int rgt=numbers.length-1;
        int[] ans= new int[2];
        int[] emp=new int[2];
        while(lft<rgt)
        {
            if((numbers[rgt]+numbers[lft])>target)
            {
                rgt--;
            }
            else if((numbers[rgt]+numbers[lft])<target)
            {
                lft++;
            }
            else
            {
                ans[0]=lft+1;
        ans[1]=rgt+1;
        return ans;
            }
        }
        return emp;
        
    }
}










        //Solution With HashMap Extra Space Complexity:
        // Map<Integer,Integer> hm= new HashMap<>();
        // int [] ans=new int[2];
        // for(int i=1;i<=numbers.length;i++)
        // {
        //     int dif=(target-numbers[i-1]);
        //     if(hm.containsKey(dif))
        //     {
        //      int j=hm.get(dif);
        //         ans[0]=i;
        //         ans[1]=j;
        //         break;
        //     }
        //      else
        //      {
        //         hm.put((numbers[i-1]),i);
        //      }
           
            
        // }
        // Arrays.sort(ans);
        // return ans;
//     }
// }