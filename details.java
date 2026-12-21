class details {
    String name ;
    int age ;
    String department;
    details(){
        name = "NULL";
        age = 0;
        department = "NULL";
    }
    details(String n){
        name = n;
        age = 30;
        department = "CS";
    }
    details(String n ,int a){
        name = n;
        age = a;
        department = "AIDS";
    }
    details(String n,int a,String d){
        name = n;
        age = a;
        department = d;
    }
    void display(){
        System.out.println(name);
        System.out.println(age);
        System.out.println(department);
    }
public static void main(String[] args) {
    details d1 = new details();
    details d2 = new details("ABC");
    details d3 = new details("DEF",30);
    details d4 = new details("GHI",55,"EEE");
    d1.display();
    d2.display();
    d3.display();
    d4.display();
}
}
