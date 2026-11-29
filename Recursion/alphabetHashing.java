import java.util.Scanner;

public class alphabetHashing {
        public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        char[] arr = new char[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.next().charAt(0);
        }

        int[] hash = new int[26];
        for(int i=0; i<n; i++){
            hash[arr[i]-'a']++;
        }

        int q = sc.nextInt();
        for(int i = 0; i<q; i++){
            char m = sc.next().charAt(0);
            System.out.println(hash[m-'a']);

        }
        sc.close();
    }
}
