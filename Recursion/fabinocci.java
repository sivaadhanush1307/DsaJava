public class fabinocci {

    public static int fabinoccii(int n){
        if(n<=1){
            return n;
        }
        return fabinoccii(n-1) + fabinoccii(n-2);
    }
    public static void main(String[] args){
          System.out.println(fabinoccii(4));
    }
}
