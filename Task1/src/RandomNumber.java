import java.util.Random;
import java.util.Scanner;

public class RandomNumber{
	
	public void randomFunction() {
		Scanner sc = new Scanner(System.in);
		int n = 3;
		Random no = new Random();
		int temp = no.nextInt(1, 100);

		int i = 0;
		while (i < n) {
			System.out.println("\nEnter your guess for generated random number: ");
			int guess = sc.nextInt();

			if (guess == temp) {
				System.out.println("Congratulations your guess is correct");
				break;
			} else if (guess < temp) {
				System.out.println("Too Low! try again");
			} else if (guess > temp) {
				System.out.println("Too High! try again");
			}
			i++;
			System.out.println((n - i) + " Attaempts left");
		}
		System.out.println("Correct no is: "+temp);
	}

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

		RandomNumber rn=new RandomNumber();
		
		rn.randomFunction();
		while (true) {
			System.out.println("You want to play again ? If yes then press 1");
			int ch=sc.nextInt();
			if(ch==1)
				rn.randomFunction();
			else
				break;
		}
	}

}