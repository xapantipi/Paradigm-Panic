package frontend;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.*;

public class Leaderboard1 extends JPanel{

	private ParadigmPanic frame;
	
	private Image img;
	private ImagePanel bkgimg;
	
	private JButton easy_b, inter_b, hard_b, back_b;
	private ImageIcon easy_h, easy_n;
	private ImageIcon inter_n, inter_h;
	private ImageIcon hard_n, hard_h;
	
	private ImageIcon ret, ret_h;
	
	public Leaderboard1 (ParadigmPanic frame) {
		this.frame = frame;
		
		//----------------- BACKGROUND BOULEVARD --------------------------
		
		img = new ImageIcon(getClass().getResource("/resources/images/difficulty bkg.png")).getImage();
		bkgimg = new ImagePanel(img);
		bkgimg.setLayout(null);
		
		easy_n = Icons.icon("easy.png", 170, 200);
		easy_h = Icons.icon("easy.png", 150, 180);
		
		inter_n = Icons.icon("intermediate.png", 170, 200);
		inter_h = Icons.icon("intermediate.png", 150, 180);
		
		hard_n = Icons.icon("hard.png", 170, 200);
		hard_h = Icons.icon("hard.png", 150, 180);
		
		ret = Icons.icon("return button.png", 60, 60);
		ret_h = Icons.icon("return button.png", 70, 70);
		
		// ------------------- BUTTONS AGAIN ------------------
		
		easy_b = new JButton(easy_n);
		inter_b = new JButton(inter_n);
		hard_b= new JButton(hard_n);
		back_b = new JButton(ret);
		
		//button appearance
		for (JButton button : new JButton[] {easy_b, inter_b, hard_b, back_b}) {
			button.setBorderPainted(false);
			button.setContentAreaFilled(false);
			button.setFocusable(false);
			button.setOpaque(false);
		}
		
		//mouseListeners for buttons to change appearance when mouse is hovering over buttons
		easy_b.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				easy_b.setIcon(easy_h);
			}
			@Override
			public void mouseExited(MouseEvent e) {
				easy_b.setIcon(easy_n);
			}
			public void mouseClicked(MouseEvent e) {
				easy_b.setIcon(easy_n);
			}
		});
		
		inter_b.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				inter_b.setIcon(inter_h);
			}
			@Override
			public void mouseExited(MouseEvent e) {
				inter_b.setIcon(inter_n);
			}
			public void mouseClicked(MouseEvent e) {
				inter_b.setIcon(inter_n);
			}
		});
		
		hard_b.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				hard_b.setIcon(hard_h);
			}
			@Override
			public void mouseExited(MouseEvent e) {
				hard_b.setIcon(hard_n);
			}
			@Override
			public void mouseClicked(MouseEvent e) {
				hard_b.setIcon(hard_n);
			}
			
		});
		
		back_b.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				back_b.setIcon(ret_h);
			}
			@Override
			public void mouseExited(MouseEvent e) {
				back_b.setIcon(ret);
			}
			@Override
			public void mouseClicked(MouseEvent e) {
				back_b.setIcon(ret);
			}
		});
		
		//----------------- BUTTON ACTIONS -------------------------
		easy_b.addActionListener(e-> {
			System.out.println("Difficulty: easy");
			revalidate();
			repaint();
		});
		
		inter_b.addActionListener(e -> {
			System.out.println("Difficulty: intermediate");
			revalidate();
			repaint();
		});
		
		hard_b.addActionListener(e -> {
			System.out.println("Difficulty: Hard");
			revalidate();
			repaint();
		});
		
		back_b.addActionListener( e -> {
			System.out.println("Return");
			frame.showTitleScreen();
			revalidate();
			repaint();
		});
		
		// -------------- FORMATTING -------------
		
		setLayout(new BorderLayout());
		setPreferredSize(new Dimension(img.getWidth(frame), img.getHeight(frame)));
		add(bkgimg, BorderLayout.CENTER);
		
		easy_b.setBounds(450, 330, 170, 200);
		inter_b.setBounds(700, 330, 170, 200);
		hard_b.setBounds(950, 330, 170, 200);
		back_b.setBounds(30, 25, 100, 100);
		
		//adding buttons
		bkgimg.add(easy_b);
		bkgimg.add(inter_b);
		bkgimg.add(hard_b);
		bkgimg.add(back_b);
		
		bkgimg.revalidate();
		bkgimg.repaint();
	}
}
