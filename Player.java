package blackjack;

import java.util.Scanner;

public class Player {
	public static final Scanner sc = new Scanner(System.in);//initialize variables and scanner
	private String name;
	private int[] hand;
	private int numOfCards;
	protected int total;
	private int cardValue;
	protected boolean stand;
	protected int numOfAces;
	
	public Player(String name) {//Player constructor
		this.name = name;
		hand = new int[11];
		numOfCards = 0;
		total = 0;
		stand = false;
	}
	public void draw(int card) {//draw method. adds a card to your hand
		hand[numOfCards]=card;
		numOfCards++;
		cardValue = card%13;
		if(card%13 == 0)//give aces, kings jacks, and queens their respective suit
			cardValue = 10;
		if(card%13 == 1){
			cardValue = 11;
			numOfAces++;
		}
		if(card%13 == 11)
			cardValue = 10;
		if(card%13 == 12)
			cardValue = 10;
		total += cardValue;
		
		
	}
	
	public int[] getHand() {//getter methods
		return hand;
	}
	public int getNumOfCards() {
		return numOfCards;
	}
	public String getName() {
		return this.name;
	}
	public int getTotal() {
		return total;
	}
	public boolean getStand() {
		return stand;
	}
	
	public static void turn(Deck dk, Player pr, int num) {//turn function.
		System.out.print(pr.getName()+"'s hand: ");
		for(int i=0;i<pr.getNumOfCards();i++) {
			System.out.print(dk.cardToString(pr.getHand()[i])+" ");
		}
		System.out.println("Total: " +pr.getTotal());
		System.out.println("hit or stand?");
		if(sc.nextLine().equals("hit")) {
			pr.draw(num);
			while(pr.numOfAces>0&&pr.total>21) {//if you have aces and your total is >21, turn the ace into a 1
				pr.total-=10;
				pr.numOfAces--;
			}
			System.out.println("You drew "+dk.cardToString(num)+". Your total is now "+pr.getTotal());
		}
		else
			pr.stand = true;
		if(pr.total > 21) {
			System.out.println(pr.name + " Bust!");
			pr.total = 0;
			pr.stand = true;
		}
		
	}
}
