import java.util.Scanner;
public class leetcode {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String sb = sc.nextLine();
        String result = sc.nextLine();
        for( int i = 0 ; i < sb.length() ; i++){
            char c = sb.charAt(i);
            if( result.length() > 0 && result.charAt(result.length() - 1) == c){
                result = result.substring(0, result.length() - 1);
            }
            else{
                result = result + c;
            }
        }
        System.out.println("Output :" + result);
        sc.close();
    }
}
