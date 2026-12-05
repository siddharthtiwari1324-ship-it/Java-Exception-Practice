import java.util.LinkedHashMap;
public class ToSum {
    public static void main (String[] args){
        LinkedHashMap<Integer,Integer> map = new LinkedHashMap<>();
        int[] arr = {2, 7, 11, 15};
        int target = 9;
        for(int i = 0; i<arr.length;i++){
        int need = target - arr[i];
        if(map.containsKey(need)){
         System.out.print(map.get(need)+ " "+ i);
         break;
        }else{
        map.put(arr[i],i);
        } 
        }
    }
}
