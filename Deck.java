package blackjack;

public class Deck {
	private int []deck = new int[52];//initialize variables
	private int card = -1;
	private String suit = "";
	private String value = "";
	
	
	public Deck() {//create the deck
		for(int i = 0;i<deck.length;i++) {
			deck[i] = i;
		}
	}
	public void printDeck() {//print each card in the deck
		for(int i=0;i<deck.length;i++) {
			System.out.print(cardToString(deck[i])+" ");
		}
	}
	public int[] shuffle() {//swap two random elements in the array around 200 times
		for(int i =0;i<200;i++) {
			int swap1 = (int)(Math.random()*52);
			int swap2 = (int)(Math.random()*52);
			if(swap1 == swap2)
				continue;
			int temp = deck[swap1];
			deck[swap1] = deck[swap2];
			deck[swap2] = temp;
		}
		return deck;
	}
	public int drawACard() {//return the next card in the shuffled deck
		card++;
		return deck[card];
	}
	public String cardToString(int num) {//return a string of the card. The first character is the value(1-10,J,K,A)
		if(num/13 == 0)					//The second character is the Suit(H for hearts, D for diamonds, S for spades, C for clubs
			suit = "H";
		if(num/13 == 1)
			suit = "D";
		if(num/13 == 2)
			suit = "S";
		if(num/13 == 3)
			suit = "C";
		
		value = ""+(num%13);//if it's not an Ace, king, jack, or queen, the value is its number
		
		if(num%13 == 0)//give aces, kings jacks, and queens their respective suit
			value = "K";
		if(num%13 == 1)
			value = "A";
		if(num%13 == 11)
			value = "J";
		if(num%13 == 12)
			value = "Q";
		return value+suit;
	}
	
}
