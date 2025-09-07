package blackjack;
/* Name: Lawrence Wang
 * Date: November 26 2022
 * Title: BlackJack
 * Description: A java version of the game of blackjack.
 * You recieve two cards and the dealer receives two cards. 
 * You take turns draw cards, adding each new card to your sum
 * You want to get the sum of your cards to be greater than the dealer's sum,
 * but if either of you go over 21, the other player wins
 */
import java.util.Scanner;

public class BlackJack {
	public static final Scanner sc = new Scanner(System.in);
	public static void main(String[]args) throws Exception{
		System.out.println("What is your name?");
		Deck deck = new Deck();
		Player pl = new Player(sc.nextLine());
		Dealer dl = new Dealer();
		
		deck.printDeck();//print deck, shuffle, and print again
		deck.shuffle();
		System.out.println();
		deck.printDeck();
		
		System.out.println();
		System.out.println("----------------------------------");
		
		pl.draw(deck.drawACard());//deal 2 cards for the player and the dealer
		pl.draw(deck.drawACard());
		dl.draw(deck.drawACard());
		dl.draw(deck.drawACard());
		
		while(pl.getStand() == false ||dl.getStand() == false) {//main loop. Until both players stand, each player
			if(pl.getStand()== false)							//that has yet to stand gets their turn
				Player.turn(deck, pl,deck.drawACard());
			if(dl.getStand()==false)
				Dealer.turn(deck, dl,pl,deck.drawACard());
		}
		
		System.out.println("----------------------------------");
		System.out.println(Joke.nextJoke());//tell a joke
		
		if(pl.getTotal()>dl.getTotal())			 //at the end of the game, whoever has a higher total winw
			System.out.println("You win!");		 //in the "turn" method, total becomes 0 if you bust
		if(pl.getTotal()<dl.getTotal()) 
			System.out.println("You lose.");
		if(pl.getTotal()==dl.getTotal()) 
			System.out.println("It's a draw.");
		
		System.out.println("Your Hand: ");		//display hands at end of game
		for(int i =0;i<pl.getNumOfCards();i++) {
			System.out.print(deck.cardToString(pl.getHand()[i])+" ");
		}
		System.out.println("Total: "+pl.getTotal());
		System.out.println("Dealer's Hand: ");
		for(int i =0;i<dl.getNumOfCards();i++) {
			System.out.print(deck.cardToString(dl.getHand()[i])+" ");
		}
		System.out.println("Total: "+dl.getTotal());
	}
}
