package backgammon;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class Player {
private static BufferedImage one;
private static JLabel diceOne;
private static BufferedImage two;
private static JLabel diceTwo;
private static BufferedImage three;
private static JLabel diceThree;
private static BufferedImage four;
private static JLabel diceFour;
private static BufferedImage five;
private static JLabel diceFive;
private static BufferedImage six;
private static JLabel diceSix;
private static JButton but;


	private static int[] dice = {0,0,0,0};
	Player(){
		
	}
	public static void turn(){
		System.out.print("works");
		but = new JButton("Dnb");
		MyGame.getBackgammon().addComponent(but, 100, 100, 100, 100);
	}
	}
