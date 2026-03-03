package Movie;

import java.util.Scanner;

public class MovieDriver {

	public static void main(String[] args) 
	{
		String con;
		Scanner sc = new Scanner(System.in);
		do 
		{
			Movie m1 = new Movie();
			System.out.println("Enter a movie title: ");
			m1.setTitle(sc.nextLine());
			System.out.println("Enter the movie's rating: ");
			m1.setRating(sc.nextLine());
			System.out.println("Enter number of tickets sold for this movie: ");
			m1.setSoldTickets(sc.nextInt());
			sc.nextLine();
			System.out.println(m1.getTitle() + " (" + m1.getRating() + "): Tickets Sold : " + m1.getSoldTickets());
			System.out.println("Do you want to continue? (y or n)");
			con = sc.next();
			sc.nextLine();
		}
		while(con.equals("y"));
		
		System.out.println("Goodbye");
		sc.close();
	}

}
