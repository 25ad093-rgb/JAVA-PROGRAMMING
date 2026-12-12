public class arrayfor {
    public static void main(String[]args){
        int[] numbers ={ 12,33,55};
        System.out.println("Method 1:");
        for ( int i = 0; i < numbers.length; i++){
            System.out.println(numbers[i]);
        }
        int[] number = new int[3];
        number[0] = 1;
        number[1] = 3;
        number[2] = 5;
        System.out.println("Method 2:");
        for ( int i = 0; i < number.length; i++){
            System.out.println(number[i]);
        }
    }
}
