import java.util.HashSet;

public class LongestSubstringWithoutRepeatingCharacter{
    public static void main(String args[]){
        // String s = "abcabmqwertycbb";
        // String s = "abcabcbb";
        String s = "pwwkew";

        int i=0,j=0,ans=0;
        HashSet<Character>hs=new HashSet<>();
       
        while(j<s.length()){
            if(hs.contains(s.charAt(j))){
                hs.remove(s.charAt(i));
                i++;
            }else{
                hs.add(s.charAt(j));
                ans=Math.max(ans,j-i+1);
                j++;
            }
        }
        
        System.out.println(ans);


        

        // for(int i=0;i<s.length();i++){
        //     if(!hm.containsKey(s.charAt(i))){
        //         hm.put(s.charAt(i), i);
        //     }
        // }

        // for(char c:s.toCharArray()){
        //     if(!hm.containsKey(c)){
        //         hm.put(c, hm.getOrDefault(c, 0)+1);
        //         cur++;
        //         ans = Math.max(ans, cur);
        //     }else{
        //         cur--;
        //     }
        // }
    }
}