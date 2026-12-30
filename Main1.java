import java.util.*;
class Main1{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<String> movies = new ArrayList<>();

        movies.add("Vikram");
        movies.add("Jailer");
        movies.add("Leo");
        movies.add("Master");

        System.out.println("Initial Movies: " + movies);

        System.out.print("Enter position: ");
        int pos = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter new movie: ");
        String movie = sc.nextLine();

        if (pos >= 0 && pos <= movies.size())
            movies.add(pos, movie);
        else
            System.out.println("Invalid position");

        System.out.print("Enter movie to remove: ");
        movie = sc.nextLine();
        movies.remove(movie);

        System.out.print("Enter movie to search: ");
        movie = sc.nextLine();

        if (movies.contains(movie))
            System.out.println("Movie is present");
        else
            System.out.println("Movie is not present");

        System.out.print("Enter index to display: ");
        int index = sc.nextInt();

        if (index >= 0 && index < movies.size())
            System.out.println("Movie: " + movies.get(index));
        else
            System.out.println("Invalid index");

        Collections.sort(movies);

        System.out.println("Final Watchlist: " + movies);
        System.out.println("Total Movies: " + movies.size());

        sc.close();
    }
}