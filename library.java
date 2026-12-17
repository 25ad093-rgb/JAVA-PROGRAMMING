public class library {
    String name;
    static void thebook(){
        System.out.println("The Crowns");
    }
    void book(){
        System.out.println("The Name of the Book:" + name);
    }
        public static void main(String[]args){
            library.thebook();
            library s1 = new library();
            s1.name = "The Crowns";
            s1.book();
        }
}
