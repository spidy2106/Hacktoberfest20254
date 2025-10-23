package DSA;

import java.util.HashMap;
import java.util.Map;

public class ExceptionalyOdd {
    public static void main(String[] args) {
        int[] arr = {1,2,1,2,3,4,4};

        Map<Integer,Integer> mpp = new HashMap<>();

        for(int i: arr){
            mpp.put(i,mpp.getOrDefault(i,0)+1);
        }

        for(Map.Entry<Integer,Integer> e : mpp.entrySet()){
            if((e.getValue())%2!=0){
                System.out.println(e.getKey());
                break;
            }
        }
    }
}
