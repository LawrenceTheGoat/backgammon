package blackjack;

public class Dealer extends Player{
	
	
	public Dealer() {//dealer constructor
		super("Dealer");
		
	}
	public boolean getStand() {
		return stand;
	}
	public static void turn(Deck dk, Dealer dr, Player pr, int num) {//turn function, overrides Player's turn function
		System.out.print(dr.getName()+"'s hand: ");
		for(int i=0;i<dr.getNumOfCards();i++) {
			if(i ==0)
				System.out.print(dk.cardToString(dr.getHand()[i])+" ");
			else
				System.out.print("?? ");
		}
		System.out.println();
		if(pr.getTotal() >dr.getTotal()||(dr.getTotal()<17&&pr.getStand()==false&&pr.getTotal()<17)||dr.numOfAces>0) {
			dr.draw(num);
			while(dr.numOfAces>0&&dr.total>21) {
				dr.total-=10;
				dr.numOfAces--;
			}
			System.out.println("Dealer drew ");
		}
		else {
			System.out.println("Dealer chooses to stand");
			dr.stand = true;
		}
		if(dr.getTotal() > 21) {
			System.out.println("Dealer Busted with " + dr.total + "!");
			dr.total = 0;
			dr.stand = true;
			pr.stand = true;
		}
	}
}

