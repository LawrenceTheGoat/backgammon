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
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;


public class MenuScreen2 extends JPanel implements ActionListener{
	private JButton newGame;
	private JButton loadGame;

	
	public MenuScreen2() {
		
		newGame = new JButton("New game");
		add(newGame);
		loadGame = new JButton("Load game");
		add(loadGame);
		newGame.addActionListener(this);
		
		setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
		this.setSize(550, 600);
	}
	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		Main.nextSlide();
		
	}
//	public void paint(Graphics g) {
//		try {
//			screen = ImageIO.read(new File("backgammonFiles/titlescreen.gif"));
//		} catch (IOException e) {
//		}
//		g.drawImage(screen, 0, 0, 550, 600, startGame);
//		Font newFont = new Font("Papyrus", Font.PLAIN, 30);
//		g.setFont(newFont);
//		g.drawString("CLICK ANYWHERE TO CONTINUE", 30, 580);
//	}
	
}
