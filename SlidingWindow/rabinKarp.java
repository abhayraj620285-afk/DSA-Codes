package SlidingWindow;
import java.util.*;
public class rabinKarp {
    public List<String> findRepeatedDnaSequences(String s){
        ArrayList<String> ans = new ArrayList<>();
        int n = s.length();
        HashMap<String,Integer> mp = new HashMap<>();
        mp.put("A",0);
        mp.put("C",1);
        mp.put("G",2);
        mp.put("T",3);
        HashSet<Double> seen = new HashSet<>();
        int k = 10;
        double rep = 0;
        for(int i=0;i<k;i++){
            int pow = k-i-1;
            rep+=(Math.pow(4,pow)*mp.get(s.charAt(i)));
        }
        seen.add(rep);
        for(int i=k;i<n;i++){
            rep-=(Math.pow(4,k-1)*mp.get(s.charAt(i-k)));
            rep*=4;
            rep+=mp.get(s.charAt(i));
            if(seen.contains(rep)) ans.add(s.substring(i-k-1));
            seen.add(rep);
        }
        return ans;
    }
}
