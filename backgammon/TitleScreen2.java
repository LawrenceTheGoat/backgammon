package backgammon;

import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.JButton;
import javax.swing.JPanel;


public class TitleScreen2 extends JPanel implements ActionListener{
	JButton startGame;
	BufferedImage screen;
	public TitleScreen2() {
		startGame = new JButton("Start game");
		startGame.setPreferredSize(new Dimension(540,590));
		this.add(startGame);
		startGame.addActionListener(this);
	}
	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		Main.nextSlide();
		
	}
	public void paint(Graphics g) {
		try {
			screen = ImageIO.read(new File("backgammonFiles/titlescreen.gif"));
		} catch (IOException e) {
		}
		g.drawImage(screen, 0, 0, 550, 600, startGame);
		Font newFont = new Font("Digital-7", Font.PLAIN, 30);
		g.setFont(newFont);
		g.drawString("CLICK ANYWHERE TO CONTINUE", 35, 580);
	}
	
}
