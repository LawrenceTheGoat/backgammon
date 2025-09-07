package backgammon;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class Backgammon3 extends JPanel implements ActionListener{
	private BufferedImage backgammonBoard;
	private JButton roll;
	private BufferedImage one;
	private JLabel diceOne;
	private BufferedImage two;
	private JLabel diceTwo;
	private BufferedImage three;
	private JLabel diceThree;
	private BufferedImage four;
	private JLabel diceFour;
	private BufferedImage five;
	private JLabel diceFive;
	private BufferedImage six;
	private JLabel diceSix;
	private JLabel board;
	private int[]dice;
	private boolean rolled = false;
	public Backgammon3() {
		//SET THE DEFAULT PANEL THINGS
		roll = new JButton("Roll the dice!");
		roll.addActionListener(this);
		this.setPreferredSize(new Dimension(550,600));
//		this.setLayout(new BorderLayout());
		
//		this.setBackground(Color.black);
		this.setDoubleBuffered(true);
		
		
		try {//import board 
			backgammonBoard = ImageIO.read(new File("backgammonFiles/backgammon.png"));
		} catch (IOException e) {
		}
		
		board = new JLabel(new ImageIcon(backgammonBoard));
		
//		this.add(board);
		this.add(roll);
		
		}
		
	@Override
	public void actionPerformed(ActionEvent e){  
		if(e.getSource()==roll) {
			this.remove(roll);
			dice = Player.roll();
			for(int i = 0;i<4;i++) {
				if(dice[i]==1) {
					try { //import number one on dice
						one = ImageIO.read(new File("backgammonFiles/one.png"));
					} catch (IOException e1) {
					}
					diceOne = new JLabel(new ImageIcon(one));
					this.add(diceOne);
					Main.redraw();
				}
				if(dice[i]==2) {
					try { //import number two on dice
						two = ImageIO.read(new File("backgammonFiles/two.png"));
					} catch (IOException e1) {
					}
					diceTwo = new JLabel(new ImageIcon(two));
					this.add(diceTwo);
					Main.redraw();
				}
				if(dice[i]==3) {
					try { //import number three on dice
						three = ImageIO.read(new File("backgammonFiles/three.png"));
					} catch (IOException e1) {
					}
					diceThree = new JLabel(new ImageIcon(three));
					this.add(diceThree);
					Main.redraw();
				}
				if(dice[i]==4) {
					try { //import number four on dice
						four = ImageIO.read(new File("backgammonFiles/four.png"));
					} catch (IOException e1) {
					}
					diceFour = new JLabel(new ImageIcon(four));
					this.add(diceFour);
					Main.redraw();
				}
				if(dice[i]==5) {
					try { //import number five on dice
						five = ImageIO.read(new File("backgammonFiles/five.png"));
					} catch (IOException e1) {
					}
					diceFive = new JLabel(new ImageIcon(five));
					this.add(diceFive);
					Main.redraw();
				}
				if(dice[i]==6) {
					try { //import number six on dice
						six = ImageIO.read(new File("backgammonFiles/six.png"));
					} catch (IOException e1) {
					}
					diceSix = new JLabel(new ImageIcon(six));
					this.add(diceSix);
					Main.redraw();
				}
		}
		}
}  
	
}