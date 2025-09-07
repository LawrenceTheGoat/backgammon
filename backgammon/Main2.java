package backgammon;

import java.awt.CardLayout;
import java.awt.Container;
import javax.swing.JFrame;

public class Main2 extends JFrame {
	static Container window;
	static TitleScreen ttl = new TitleScreen();
	static CardLayout crd = new CardLayout();
	
	
	public Main2(){
		window = getContentPane();
		Backgammon backgammon = new Backgammon();
		window.setLayout(crd);
		window.add(ttl);
		window.add(backgammon);
		//roll.setPreferredSize(new Dimension(100,100));
		
	}
	public static void nextSlide() {
		crd.next(window);
	}
	public static void redraw() {
		window.invalidate();
		window.validate();
		window.repaint();
	}
	public static void main(String[] args) {
		Main2 m = new Main2();
		m.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		m.setResizable(false);
		m.setTitle("Backgammon");
		m.pack();
		m.setLocationRelativeTo(null);
		m.setVisible(true);
	}
}
