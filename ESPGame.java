/* 

 * Class: CMSC203  

 * Instructor: 

 * Description: ESPGame.java is a class in which there's a loop where one is asked to pick between the size of the color pool. After they choose the size of the pool, they pick a color out of that pool, and if the computer chooses the same color, they get a point. This goes on for 3 rounds until the user is booted out and goes back to being asked for the pool size. If they choose 4, they enter their name, date, and description before it's written to ESPResults.

 * Due: 9/19/25

 * Platform/compiler: Eclipse IDE

 * I pledge that I have completed the programming assignment  

* independently. I have not copied the code from a student or   * any source. I have not given my code to any student. 

 * Print your Name here: Ratan Hatte 

*/ 

package default_package;
import java.io.File;
import java.util.Scanner;
import java.io.PrintWriter;
// All imported classes
public class ESPGame {
	public static void main(String[] args) throws Exception {
		//I declare variables used across the whole method
		Scanner input = new Scanner(System.in);
		int choice = 0;
		System.out.println("Welcome to ESP - extrasensory perception!");
		int correct = 0;
		int round = 1;
		String decision = "";
		String comAnswer = "";
		int random = 0;
		while(choice!= 4) {
			// I display to the user the options they have before using input.nextInt() to grab an input from the user's keyboard.
			System.out.println("Would you please choose one of the options?");
			System.out.println(" 1- read and display on the screen first 16 names of colors from a file colors.txt, so the player can select one of them names of colors. ");
			System.out.println("2- read and display on the screen first 10 names of colors from a file colors.txt, so the player can select one of them names of colors.");
			System.out.println("3- read and display on the screen first 5 names of colors from a file colors.txt, so the player can select one of them names of colors. ");
			System.out.println("-4 exit from the program");
			choice = input.nextInt();
			switch(choice) {
			case 1:
				round = 1;
				correct = 0;
				// I reset the correct and round variables as to not have the other case methods interfere with this one. 
				decision = "";
				 comAnswer = "";
				System.out.println("Here are the first 16 colors");
				System.out.println("");
				
				Scanner inputOne = new Scanner(System.in);
				Scanner list = new Scanner(new File("colors.txt"));
				// I loop through all the lines of the list. We know it's 16 so there's no need to count anything. I print the value at each iteration.
				for (int i = 0; i < 16; i++) {
					String mColor = list.nextLine();
					System.out.println(mColor);
				}
				 System.out.println("");
				while(true) {
					//I take the user's input, make it lowercase, then compare it to a random word between 1 and 16. there's a for loop which takes that number and iterates through the list until reaching one before that value, so that I can store the value which aligns with the randomly generated line from random.
					System.out.println("Round " + round ); 
					System.out.println("I am thinking of a color.");
					System.out.println("Is it one of list of colors above?");
					System.out.println("Enter your answer: ");
					decision = inputOne.nextLine();
					decision = decision.toLowerCase();
					 random = (int) (Math.random()*16+1);
					 
					Scanner com = new Scanner(new File("colors.txt"));
					for(int i = 0; i< random -1 ; i++) {
						com.nextLine();
					}
					comAnswer = com.nextLine();
					comAnswer = comAnswer.toLowerCase();
					
					System.out.println("I was thinking of " + comAnswer);
					round++;
					// if the two match, correct is iterated by one.
					if(comAnswer.equals(decision)) {
						correct++;
					}
					if(round == 4) {
						break;
					}
				};
					
				
					System.out.println("Game over");
				break;
			case 2: 
				round = 1;
				correct = 0;
				decision = "";
				 comAnswer = "";
				System.out.println("Here are the first 10 colors");
				System.out.println("");
				// I loop through the first ten lines of the list. We know it's 10 so there's no need to count anything. I print the value at each iteration.
				Scanner inputTwo = new Scanner(System.in);
				Scanner listTwo = new Scanner(new File("colors.txt"));
				for (int i = 0; i < 10; i++) {
					String mColor = listTwo.nextLine();
					System.out.println(mColor);
				}
				//I take the user's input, make it lowercase, then compare it to a random word between 1 and 10. there's a for loop which takes that number and iterates through the list until reaching one before that value, so that I can store the next which aligns with the randomly generated number from random.
				 System.out.println("");
				while(true) {
					System.out.println("Round " + round ); 
					System.out.println("I am thinking of a color.");
					System.out.println("Is it one of list of colors above?");
					System.out.println("Enter your answer: ");
					decision = inputTwo.nextLine();
					decision = decision.toLowerCase();
					 random = (int) (Math.random()*10+1);
					 
					Scanner com = new Scanner(new File("colors.txt"));
					for(int i = 0; i< random -1; i++) {
						com.nextLine();
					}
					comAnswer = com.nextLine();
					comAnswer = comAnswer.toLowerCase();
					
					System.out.println("I was thinking of " + comAnswer);
					round++;
					if(round == 4) {
						break;
					}
				};
					
				
					System.out.println("Game over");
				break;
			case 3:
				round = 1;
				correct = 0;
				decision = "";
				 comAnswer = "";
				System.out.println("Here are the first 5 colors");
				System.out.println("");
				
				Scanner inputThree = new Scanner(System.in);
				Scanner listThree = new Scanner(new File("colors.txt"));
				// I use nextLine to iterate through the list, printing the first 5 values in the list.
				for (int i = 0; i < 5; i++) {
					String mColor = listThree.nextLine();
					System.out.println(mColor);
				}
				 System.out.println("");
				while(true) {
					System.out.println("Round " + round ); 
					System.out.println("I am thinking of a color.");
					System.out.println("Is it one of list of colors above?");
					System.out.println("Enter your answer: ");
					decision = inputThree.nextLine();
					decision = decision.toLowerCase();
					 random = (int) (Math.random()*5.0+1);
					//I take the user's input, make it lowercase, then compare it to a random word between 1 and 5. there's a for loop which takes that number and iterates through the list until reaching one before that value, so that I can store the value which aligns with the randomly generated line from random.
					Scanner com = new Scanner(new File("colors.txt"));
					for(int i = 0; i< random -1; i++) {
						com.nextLine();
					}
					comAnswer = com.nextLine();
					comAnswer = comAnswer.toLowerCase();
					
					System.out.println("I was thinking of " + comAnswer);
					round++;
					if(round == 4) {
						break;
					}
				};
					
				
					System.out.println("Game over");
				break;
			case 4:
				Scanner inputFour = new Scanner(System.in);
				PrintWriter results = new PrintWriter(new File("ESPGameResults.txt"));
				System.out.println("Due date: ");
				String dueDate = inputFour.nextLine();
				results.write("Game Over");
				results.write("won " + correct + " out of 3");
				System.out.println("Enter your name");
				String userName = inputFour.nextLine();
				System.out.println("Describe Yourself");
				String description = inputFour.nextLine();
				System.out.println("Username " + userName);
				System.out.println("Due Date " + dueDate);
				System.out.println("Description " + description);
				System.out.println("Game over");
				results.write("Description " + description);
				results.write("Due Date " + dueDate);
				results.write("Username " + userName);
				
				break;
			}
		}
		}
	}