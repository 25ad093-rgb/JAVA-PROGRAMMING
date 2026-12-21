 class parameterised {
    String name;
    int age;
    parameterised(String n, int a){
        name = n;
        age = a;
    }
    void display(){
        System.out.println(name);
        System.out.println(age);
    }

public static void main(String[]args){
    parameterised s1 = new parameterised("ABC" , 30);
    parameterised s2 = new parameterised("DEF" , 23);
    s1.display();
    s2.display();
}
}