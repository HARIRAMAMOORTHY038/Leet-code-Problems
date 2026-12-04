class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        Map<Character,Integer> rn=new HashMap<>();
        Map<Character,Integer> mg=new HashMap<>();
        int lenR=ransomNote.length();
        int lenM=magazine.length();
        boolean flag=true;
        for(int i=0;i<lenR;i++)
        {
            rn.put(ransomNote.charAt(i),rn.getOrDefault(ransomNote.charAt(i),0)+1);
        }
        for(int i=0;i<lenM;i++)
        {
            mg.put(magazine.charAt(i),mg.getOrDefault(magazine.charAt(i),0)+1);
        }
        for(int i=0;i<lenR;i++)
        {
            if((rn.get(ransomNote.charAt(i)))>(mg.getOrDefault(ransomNote.charAt(i),0))) 
            {
                flag=false;
                break;
            }
        }
return flag;
    }
}