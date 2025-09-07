package blackjack;
import java.util.ArrayList;
import java.io.*;
import java.util.Scanner;
public class Joke {
	public static File myObj = new File("jokes.txt");
	private static ArrayList<String> jokes = new ArrayList<String>();
	public static String nextJoke()throws Exception{
		
		if(jokes.isEmpty()) {
			loadJokes();
		}
		return jokes.remove((int)(Math.random()*2));
		
	}
	
	public static void loadJokes() throws Exception{
		final Scanner fileReader = new Scanner(myObj);
		while(fileReader.hasNextLine()) {
			String line = fileReader.nextLine();
			jokes.add(line);
		}
	}
	
}
