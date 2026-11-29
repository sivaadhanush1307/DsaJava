import java.util.*;
public class alphabetHashmap {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        char[] arr = new char[n];
        for(int i=0; i<n; i++){
             arr[i] = sc.next().charAt(0);
        }

        Map<Character, Integer> map = new HashMap<>();
        for(int i=0; i<n; i++){
            map.put(arr[i], map.getOrDefault(arr[i],0)+1);
        }

        int q = sc.nextInt();
        for(int i=0; i<q; i++){
            char j = sc.next().charAt(0);
            System.out.println(map.get(j));
        }
        sc.close();
    }
}
