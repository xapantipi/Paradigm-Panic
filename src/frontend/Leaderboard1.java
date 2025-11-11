package frontend;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.InputStream;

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
			frame.leadeasy();
			revalidate();
			repaint();
		});
		
		inter_b.addActionListener(e -> {
			System.out.println("Difficulty: intermediate");
			frame.leadinter();
			revalidate();
			repaint();
		});
		
		hard_b.addActionListener(e -> {
			System.out.println("Difficulty: Hard");
			frame.leadhard();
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

class leaderboard_e extends JPanel{
	
	private final ParadigmPanic frame;
	
	private Image img;
	private ImagePanel bkgimg;
	
	private Icons icon;
	
	private JButton ret;
	private ImageIcon ret_n, ret_h;
	
	private JLabel first, second, third, forth, fifth;
	private JPanel p1, p2, p3, p4, p5;
	private Font font;
	
	//loading font
	private void loadGameFontIfAvailable() {
		try(InputStream is = getClass().getResourceAsStream("/resources/font/pixelFont.ttf")) {
			if (is != null) {
				Font f = Font.createFont(Font.TRUETYPE_FONT, is);
				font = f.deriveFont(20f);
			}
		} catch (Exception ignore) {
			//catch phrase is empty
		}
	}
	
	public leaderboard_e(ParadigmPanic frame) {
		this.frame = frame;
		
		img = new ImageIcon(getClass().getResource("/resources/images/lead_e.png")).getImage();
		bkgimg = new ImagePanel(img);
		
		// ------------- LOADING ASSETS -------------
		
		ret_n = Icons.icon("return button.png", 60, 60);
		ret_h = Icons.icon("return button.png", 70, 70);
		
		// ----------------- LOADING ASSETS -------------
		
		ret = new JButton(ret_n);
		
		//button appearance
		for (JButton button : new JButton[] {ret}) {
			button.setBorderPainted(false);
			button.setContentAreaFilled(false);
			button.setFocusable(false);
			button.setOpaque(false);
		}
		
		// --------------- ORDER -------------------
		
		loadGameFontIfAvailable();
		
		p1 = new JPanel();
		p1.setBackground(new Color(0, 0, 0, 0));
		p1.setSize(new Dimension(700, 40));
		
		first = new JLabel ("Braised_pork_ribs     --     50");
		first.setFont(font);
		first.setForeground(Color.white);
		first.setHorizontalAlignment(SwingConstants.CENTER);
		p1.add(first, BorderLayout.CENTER);
		
		p2 = new JPanel();
		p2.setBackground(new Color(0, 0, 0, 0));
		p2.setSize(new Dimension(700, 40));
		
		second = new JLabel ("Braised_pork_ribs     --     50");
		second.setFont(font);
		second.setForeground(Color.white);
		second.setHorizontalAlignment(SwingConstants.CENTER);
		p2.add(second, BorderLayout.CENTER);
		
		p3 = new JPanel();
		p3.setBackground(new Color(0, 0, 0, 0));
		p3.setSize(new Dimension(700, 40));
		
		third = new JLabel ("Braised_pork_ribs     --     50");
		third.setFont(font);
		third.setForeground(Color.white);
		third.setHorizontalAlignment(SwingConstants.CENTER);
		p3.add(third, BorderLayout.CENTER);
		
		p4 = new JPanel();
		p4.setBackground(new Color(0, 0, 0, 0));
		p4.setSize(new Dimension(700, 40));
		
		forth = new JLabel ("Braised_pork_ribs     --     50");
		forth.setFont(font);
		forth.setForeground(Color.white);
		forth.setHorizontalAlignment(SwingConstants.CENTER);
		p4.add(forth, BorderLayout.CENTER);
		
		p5 = new JPanel();
		p5.setBackground(new Color(0, 0, 0, 0));
		p5.setSize(new Dimension(700, 40));
		
		fifth = new JLabel ("Braised_pork_ribs     --     50");
		fifth.setFont(font);
		fifth.setForeground(Color.white);
		fifth.setHorizontalAlignment(SwingConstants.CENTER);
		p5.add(fifth, BorderLayout.CENTER);
		
		// --------------- FUNCTIONALITIES ---------------
		
		ret.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				ret.setIcon(ret_h);
			}
			@Override
			public void mouseExited(MouseEvent e) {
				ret.setIcon(ret_n);
			}
			@Override
			public void mouseClicked(MouseEvent e) {
				ret.setIcon(ret_n);
			}
		});
		
		ret.addActionListener( e -> {
			System.out.println("Return");
			frame.showTitleScreen();
			revalidate();
			repaint();
		});
		
		// ---------------- FORMATTING ------------------
		
		setLayout(new BorderLayout());
		setPreferredSize(new Dimension(img.getWidth(frame), img.getHeight(frame)));
		add(bkgimg, BorderLayout.CENTER);
		
		ret.setBounds(30, 25, 100, 100);
		p1.setBounds((frame.getWidth() / 2) - (p1.getWidth() / 2), 220, 700, 40);
		p2.setBounds((frame.getWidth() / 2) - (p1.getWidth() / 2), 290, 700, 40);
		p3.setBounds((frame.getWidth() / 2) - (p1.getWidth() / 2), 360, 700, 40);
		p4.setBounds((frame.getWidth() / 2) - (p1.getWidth() / 2), 430, 700, 40);
		p5.setBounds((frame.getWidth() / 2) - (p1.getWidth() / 2), 500, 700, 40);
		
		bkgimg.add(ret);
		bkgimg.add(p1);
		bkgimg.add(p2);
		bkgimg.add(p3);
		bkgimg.add(p4);
		bkgimg.add(p5);
		
		bkgimg.revalidate();
		bkgimg.repaint();
	}
}

class leaderboard_i extends JPanel{
	
	private final ParadigmPanic frame;
	
	private Image img;
	private ImagePanel bkgimg;
	
	private Icons icon;
	
	private JButton ret;
	private ImageIcon ret_n, ret_h;
	
	private JLabel first, second, third, forth, fifth;
	private JPanel p1, p2, p3, p4, p5;
	private Font font;
	
	//loading font
	private void loadGameFontIfAvailable() {
		try(InputStream is = getClass().getResourceAsStream("/resources/font/pixelFont.ttf")) {
			if (is != null) {
				Font f = Font.createFont(Font.TRUETYPE_FONT, is);
				font = f.deriveFont(20f);
			}
		} catch (Exception ignore) {
			//catch phrase is empty
		}
	}
	
	public leaderboard_i(ParadigmPanic frame) {
		this.frame = frame;
		
		img = new ImageIcon(getClass().getResource("/resources/images/lead_e.png")).getImage();
		bkgimg = new ImagePanel(img);
		
		// ------------- LOADING ASSETS -------------
		
		ret_n = Icons.icon("return button.png", 60, 60);
		ret_h = Icons.icon("return button.png", 70, 70);
		
		// ----------------- LOADING ASSETS -------------
		
		ret = new JButton(ret_n);
		
		//button appearance
		for (JButton button : new JButton[] {ret}) {
			button.setBorderPainted(false);
			button.setContentAreaFilled(false);
			button.setFocusable(false);
			button.setOpaque(false);
		}
		
		// --------------- ORDER -------------------
		
		loadGameFontIfAvailable();
		
		p1 = new JPanel();
		p1.setBackground(new Color(0, 0, 0, 0));
		p1.setSize(new Dimension(700, 40));
		
		first = new JLabel ("Braised_pork_ribs     --     50");
		first.setFont(font);
		first.setForeground(Color.white);
		first.setHorizontalAlignment(SwingConstants.CENTER);
		p1.add(first, BorderLayout.CENTER);
		
		p2 = new JPanel();
		p2.setBackground(new Color(0, 0, 0, 0));
		p2.setSize(new Dimension(700, 40));
		
		second = new JLabel ("Braised_pork_ribs     --     50");
		second.setFont(font);
		second.setForeground(Color.white);
		second.setHorizontalAlignment(SwingConstants.CENTER);
		p2.add(second, BorderLayout.CENTER);
		
		p3 = new JPanel();
		p3.setBackground(new Color(0, 0, 0, 0));
		p3.setSize(new Dimension(700, 40));
		
		third = new JLabel ("Braised_pork_ribs     --     50");
		third.setFont(font);
		third.setForeground(Color.white);
		third.setHorizontalAlignment(SwingConstants.CENTER);
		p3.add(third, BorderLayout.CENTER);
		
		p4 = new JPanel();
		p4.setBackground(new Color(0, 0, 0, 0));
		p4.setSize(new Dimension(700, 40));
		
		forth = new JLabel ("Braised_pork_ribs     --     50");
		forth.setFont(font);
		forth.setForeground(Color.white);
		forth.setHorizontalAlignment(SwingConstants.CENTER);
		p4.add(forth, BorderLayout.CENTER);
		
		p5 = new JPanel();
		p5.setBackground(new Color(0, 0, 0, 0));
		p5.setSize(new Dimension(700, 40));
		
		fifth = new JLabel ("Braised_pork_ribs     --     50");
		fifth.setFont(font);
		fifth.setForeground(Color.white);
		fifth.setHorizontalAlignment(SwingConstants.CENTER);
		p5.add(fifth, BorderLayout.CENTER);
		
		// --------------- FUNCTIONALITIES ---------------
		
		ret.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				ret.setIcon(ret_h);
			}
			@Override
			public void mouseExited(MouseEvent e) {
				ret.setIcon(ret_n);
			}
			@Override
			public void mouseClicked(MouseEvent e) {
				ret.setIcon(ret_n);
			}
		});
		
		ret.addActionListener( e -> {
			System.out.println("Return");
			frame.showTitleScreen();
			revalidate();
			repaint();
		});
		
		// ---------------- FORMATTING ------------------
		
		setLayout(new BorderLayout());
		setPreferredSize(new Dimension(img.getWidth(frame), img.getHeight(frame)));
		add(bkgimg, BorderLayout.CENTER);
		
		ret.setBounds(30, 25, 100, 100);
		p1.setBounds((frame.getWidth() / 2) - (p1.getWidth() / 2), 220, 700, 40);
		p2.setBounds((frame.getWidth() / 2) - (p1.getWidth() / 2), 290, 700, 40);
		p3.setBounds((frame.getWidth() / 2) - (p1.getWidth() / 2), 360, 700, 40);
		p4.setBounds((frame.getWidth() / 2) - (p1.getWidth() / 2), 430, 700, 40);
		p5.setBounds((frame.getWidth() / 2) - (p1.getWidth() / 2), 500, 700, 40);
		
		bkgimg.add(ret);
		bkgimg.add(p1);
		bkgimg.add(p2);
		bkgimg.add(p3);
		bkgimg.add(p4);
		bkgimg.add(p5);
		
		bkgimg.revalidate();
		bkgimg.repaint();
	}
}

class leaderboard_h extends JPanel{
	
	private final ParadigmPanic frame;
	
	private Image img;
	private ImagePanel bkgimg;
	
	private Icons icon;
	
	private JButton ret;
	private ImageIcon ret_n, ret_h;
	
	private JLabel first, second, third, forth, fifth;
	private JPanel p1, p2, p3, p4, p5;
	private Font font;
	
	//loading font
	private void loadGameFontIfAvailable() {
		try(InputStream is = getClass().getResourceAsStream("/resources/font/pixelFont.ttf")) {
			if (is != null) {
				Font f = Font.createFont(Font.TRUETYPE_FONT, is);
				font = f.deriveFont(20f);
			}
		} catch (Exception ignore) {
			//catch phrase is empty
		}
	}
	
	public leaderboard_h(ParadigmPanic frame) {
		this.frame = frame;
		
		img = new ImageIcon(getClass().getResource("/resources/images/lead_e.png")).getImage();
		bkgimg = new ImagePanel(img);
		
		// ------------- LOADING ASSETS -------------
		
		ret_n = Icons.icon("return button.png", 60, 60);
		ret_h = Icons.icon("return button.png", 70, 70);
		
		// ----------------- LOADING ASSETS -------------
		
		ret = new JButton(ret_n);
		
		//button appearance
		for (JButton button : new JButton[] {ret}) {
			button.setBorderPainted(false);
			button.setContentAreaFilled(false);
			button.setFocusable(false);
			button.setOpaque(false);
		}
		
		// --------------- ORDER -------------------
		
		loadGameFontIfAvailable();
		
		p1 = new JPanel();
		p1.setBackground(new Color(0, 0, 0, 0));
		p1.setSize(new Dimension(700, 40));
		
		first = new JLabel ("Braised_pork_ribs     --     50");
		first.setFont(font);
		first.setForeground(Color.white);
		first.setHorizontalAlignment(SwingConstants.CENTER);
		p1.add(first, BorderLayout.CENTER);
		
		p2 = new JPanel();
		p2.setBackground(new Color(0, 0, 0, 0));
		p2.setSize(new Dimension(700, 40));
		
		second = new JLabel ("Braised_pork_ribs     --     50");
		second.setFont(font);
		second.setForeground(Color.white);
		second.setHorizontalAlignment(SwingConstants.CENTER);
		p2.add(second, BorderLayout.CENTER);
		
		p3 = new JPanel();
		p3.setBackground(new Color(0, 0, 0, 0));
		p3.setSize(new Dimension(700, 40));
		
		third = new JLabel ("Braised_pork_ribs     --     50");
		third.setFont(font);
		third.setForeground(Color.white);
		third.setHorizontalAlignment(SwingConstants.CENTER);
		p3.add(third, BorderLayout.CENTER);
		
		p4 = new JPanel();
		p4.setBackground(new Color(0, 0, 0, 0));
		p4.setSize(new Dimension(700, 40));
		
		forth = new JLabel ("Braised_pork_ribs     --     50");
		forth.setFont(font);
		forth.setForeground(Color.white);
		forth.setHorizontalAlignment(SwingConstants.CENTER);
		p4.add(forth, BorderLayout.CENTER);
		
		p5 = new JPanel();
		p5.setBackground(new Color(0, 0, 0, 0));
		p5.setSize(new Dimension(700, 40));
		
		fifth = new JLabel ("Braised_pork_ribs     --     50");
		fifth.setFont(font);
		fifth.setForeground(Color.white);
		fifth.setHorizontalAlignment(SwingConstants.CENTER);
		p5.add(fifth, BorderLayout.CENTER);
		
		// --------------- FUNCTIONALITIES ---------------
		
		ret.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				ret.setIcon(ret_h);
			}
			@Override
			public void mouseExited(MouseEvent e) {
				ret.setIcon(ret_n);
			}
			@Override
			public void mouseClicked(MouseEvent e) {
				ret.setIcon(ret_n);
			}
		});
		
		ret.addActionListener( e -> {
			System.out.println("Return");
			frame.showTitleScreen();
			revalidate();
			repaint();
		});
		
		// ---------------- FORMATTING ------------------
		
		setLayout(new BorderLayout());
		setPreferredSize(new Dimension(img.getWidth(frame), img.getHeight(frame)));
		add(bkgimg, BorderLayout.CENTER);
		
		ret.setBounds(30, 25, 100, 100);
		p1.setBounds((frame.getWidth() / 2) - (p1.getWidth() / 2), 220, 700, 40);
		p2.setBounds((frame.getWidth() / 2) - (p1.getWidth() / 2), 290, 700, 40);
		p3.setBounds((frame.getWidth() / 2) - (p1.getWidth() / 2), 360, 700, 40);
		p4.setBounds((frame.getWidth() / 2) - (p1.getWidth() / 2), 430, 700, 40);
		p5.setBounds((frame.getWidth() / 2) - (p1.getWidth() / 2), 500, 700, 40);
		
		bkgimg.add(ret);
		bkgimg.add(p1);
		bkgimg.add(p2);
		bkgimg.add(p3);
		bkgimg.add(p4);
		bkgimg.add(p5);
		
		bkgimg.revalidate();
		bkgimg.repaint();
	}
}

























