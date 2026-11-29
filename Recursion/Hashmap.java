import java.util.*;
public class Hashmap {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }


        //pre-process
        Map<Integer,Integer> map = new HashMap<>();
        for(int i=0; i<n; i++){
            map.put(arr[i], map.getOrDefault(arr[i], 0)+1);
        }

        int maxCount = 0;
        int minCount = Integer.MAX_VALUE;
        int maxElement = -1;
        int minElement = Integer.MAX_VALUE;
        for(Map.Entry<Integer, Integer> entry : map.entrySet()){
            // System.out.println(entry.getKey() + "->" + entry.getValue());
            if(entry.getValue()>maxCount){
                 maxCount = entry.getValue();
                 maxElement = entry.getKey();
            }
            if(entry.getValue()<minCount){
                 minCount = entry.getValue();
                 minElement = entry.getKey();
            }

        }

        System.out.println("maxCount is: " + maxCount);
        System.out.println("maxElement is:" + maxElement);
        System.out.println("minCount is: " + minCount);
        System.out.println("minElement is:" + minElement);


        // int q = sc.nextInt();
        // while(q-->0){
        //     int j = sc.nextInt();
        //     //fetch
        //     System.out.println(map.get(j));
        // }

        sc.close();
    }
}
