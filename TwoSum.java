import java.util.LinkedHashMap;
public class TwoSum {
    public static void main (String [] args ){
        LinkedHashMap<Integer,Integer> map = new LinkedHashMap<>();
        int[] arr = {4, 5, 1, 2, 0, 4, 5, 2};

       for(int i =0; i<arr.length;i++){
           int  num =  arr[i];
           if(map.containsKey(num)){
          map.put(num, map.get(num) + 1);
           }else{
             map.put(num , 1);
           }
        }
        for(int i = 0;i<arr.length;i++){
           if(map.get(arr [i])==1){
        System.out.println(arr[i]);
        break;
           }
       }
       for(int key : map.keySet()){
     if(map.get(key)>1){
        System.out.println("Duplicate : " + key);
     }
       }
    }
}
