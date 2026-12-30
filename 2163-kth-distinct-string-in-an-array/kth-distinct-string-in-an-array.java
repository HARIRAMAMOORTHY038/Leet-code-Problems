class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String,Integer> hm= new LinkedHashMap<>();
        int cnt=0;
        for(String word:arr)
        {
            hm.put(word,hm.getOrDefault(word,0)+1);
        }
        for(Map.Entry<String,Integer> es:hm.entrySet())
        {
            if(es.getValue()==1)
            {
                cnt++;
                if(cnt==k)
                {
                    return es.getKey();
                }
            }
        }
        return "";
    }
}
















//         int cnt=0;
//         String ans=" ";
//         for(int i=0;i<arr.length;i++)
//         {
//             boolean flag=true;
//             for(int j=0;j<arr.length;j++)
//             {
//                 if(i==j) continue;
//                 if(arr[i].equals(arr[j]))
//                 {
//                     flag=false;
//                     break;
//                 }
//             }
//             if(flag)
//             {
//                 ans=arr[i];
//                 cnt++;
//             }
//             if(cnt==k)break;
//         }
//         if(cnt==k)
//         return ans;
//         else return "";
//     }
// }