public class split {
    public static void main(String[] args) {
        String name = "Thangaraja,Rajeswari,Sonika";
        System.out.println(name);
        String[] arr = name.split(",");
        for( int i = 0 ; i < arr.length ; i++){
            System.out.println(arr[i]);
        }
     }
    
}
