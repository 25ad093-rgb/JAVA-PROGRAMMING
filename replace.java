public class replace {
    public static void main(String[] args) {
        String name = " Java Java Java ";

        String a = name.replace("Java","Sonika");
        String b = name.replaceFirst("Java","Ladoo");
        String c = name.replaceAll("Java","Karthi");

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
    }
}
