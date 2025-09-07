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

public class Player2 {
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
	Player2(){
		
	}
	public static void turn(){
		System.out.print("works");
		but = new JButton("Dnb");
		MyGame.getBackgammon().addComponent(but, 100, 100, 100, 100);
	}
	public static void roll(){
		dice[0] = (int)(Math.random() * 6) + 1;
		dice[1] = (int)(Math.random() * 6) + 1;
		if(dice[0] == dice[1]) {
			dice[2] = dice[0];
			dice[3] = dice[0];
		}
		else {
			dice[2] = 0;
			dice[3] = 0;
		}
		for(int i = 0;i<4;i++) {
			if(dice[i]==1) {
				try { //import number two on dice
					one = ImageIO.read(new File("backgammonFiles/one.png"));
				} catch (IOException e1) {
				}
				diceOne = new JLabel(new ImageIcon(one));
				MyGame.getBackgammon().addComponent(diceOne, 660+50*i, 50, 50, 50);
				MyGame.redraw();
			}
			if(dice[i]==2) {
				try { //import number two on dice
					two = ImageIO.read(new File("backgammonFiles/two.png"));
				} catch (IOException e1) {
				}
				diceTwo = new JLabel(new ImageIcon(two));
				MyGame.getBackgammon().addComponent(diceTwo, 660+50*i, 50, 50, 50);
				MyGame.redraw();
			}
			if(dice[i]==3) {
				try { //import number three on dice
					three = ImageIO.read(new File("backgammonFiles/three.png"));
				} catch (IOException e1) {
				}
				diceThree = new JLabel(new ImageIcon(three));
				MyGame.getBackgammon().addComponent(diceThree, 660+50*i, 50, 50, 50);
				MyGame.redraw();
			}
			if(dice[i]==4) {
				try { //import number four on dice
					four = ImageIO.read(new File("backgammonFiles/four.png"));
				} catch (IOException e1) {
				}
				diceFour = new JLabel(new ImageIcon(four));
				MyGame.getBackgammon().addComponent(diceFour, 660+50*i, 50, 50, 50);
				MyGame.redraw();
			}
			if(dice[i]==5) {
				try { //import number five on dice
					five = ImageIO.read(new File("backgammonFiles/five.png"));
				} catch (IOException e1) {
				}
				diceFive = new JLabel(new ImageIcon(five));
				MyGame.getBackgammon().addComponent(diceFive, 660+50*i, 50, 50, 50);
				MyGame.redraw();
			}
			if(dice[i]==6) {
				try { //import number six on dice
					six = ImageIO.read(new File("backgammonFiles/six.png"));
				} catch (IOException e1) {
				}
				diceSix = new JLabel(new ImageIcon(six));
				MyGame.getBackgammon().addComponent(diceSix, 660+50*i, 50, 50, 50);
				MyGame.redraw();
			}
	}
	
}}
