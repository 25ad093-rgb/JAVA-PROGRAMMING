abstract class Food{
    String FoodName;
    Food(String FoodName){
        this.FoodName = FoodName;
    }
    abstract void PrepareFood();
}
class Pizza extends Food{
    Pizza(){
        super("Pizza");
    }
    void PrepareFood(){
        System.out.println("Preparing " +FoodName);
        System.out.println("Adding Cheese");
        System.out.println(FoodName + " is" + " ready");
    }
}
class Burger extends Food{
    Burger(){
        super("Burger");
    }
    @Override
    void PrepareFood(){
        System.out.println("Preparing " + FoodName);
        System.out.println("Adding Veggies");
        System.out.println(FoodName + " is" + " ready");
    }
}
public class Main13{
    public static void main(String[]args){
        Food f1 = new Pizza();
        Food f2 = new Burger();
        f1.PrepareFood();
        System.out.println();
        f2.PrepareFood();
    }
}