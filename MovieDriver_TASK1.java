package Movie;

import java.util.Scanner;

public class MovieDriver {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		Movie m1 = new Movie();
		System.out.println("Enter a movie title: ");
		m1.setTitle(sc.nextLine());
		System.out.println("Enter the movie's rating: ");
		m1.setRating(sc.nextLine());
		System.out.println("Enter number of tickets sold for this movie: ");
		m1.setSoldTickets(sc.nextInt());
		sc.nextLine();

		System.out.println("Goodbye");
		sc.close();
	}

}
