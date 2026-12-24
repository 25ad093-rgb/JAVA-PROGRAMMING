interface GPS{
    void navigate();
}
interface MusicPlayer{
    void playmusic();
}
class Car implements GPS,MusicPlayer{
    public void navigate(){
        System.out.println("GPS Navigation started");
    }
    public void playmusic(){
        System.out.println("Music is playing");
    }
}
public class Main10{
    public static void main(String[]args){
        Car c = new Car();
        c.navigate();
        c.playmusic();
    }
}