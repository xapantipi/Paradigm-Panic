package frontend;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.InputStream;

import javax.swing.*;

public class LeaderBoard extends JPanel{
	private final ParadigmPanic frame;
	private Icons icon;
	private Font g_font;
	
	private Image img;
	private ImagePanel bkg;
	
	private JButton easy_b, inter_b, hard_b, back_b;
	private ImageIcon easy_h, easy_n;
	private ImageIcon inter_h, inter_n;
	private ImageIcon hard_h, hard_n;
	
	//button status
	private boolean easy_stat = false;
	private boolean inter_stat = false;
	private boolean hard_stat = false;
	
	private Image screen;
	private ImagePanel screen1, screen2, screen3, screen4, screen5;
	private JLabel screen1_h, screen2_h, screen3_h, screen4_h, screen5_h;
	
	private ImageIcon ret, ret_h;
	
	private void mainGameFont() {
		try(InputStream is = getClass().getResourceAsStream("/resources/font/LowresPixel.otf")) {
			if (is != null) {
				Font f = Font.createFont(Font.TRUETYPE_FONT, is);
				g_font = f.deriveFont(25f);
			}
		} catch (Exception ignore) {
			//catch phrase is empty
		}
	}
	
	public LeaderBoard(ParadigmPanic frame) {
		this.frame = frame;
		
		img = new ImageIcon(getClass().getResource("/resources/images/leader bkg.png")).getImage();
		bkg = new ImagePanel(img);
		
		// --------------  NAME AND SCORE HOLDER ------------------
		
		mainGameFont();
			
		screen = new ImageIcon(getClass().getResource("/resources/images/leader screen.png")).getImage();
						
		// top 1 name holder
		screen1 = new ImagePanel(screen);					//base of the holder
						
		screen1_h = new JLabel("BrasiedPorkRibs - - - - - - - - - - - - score");
		screen1_h.setFont(g_font);
		screen1_h.setForeground(Color.yellow);
		screen1_h.setHorizontalAlignment(SwingConstants.CENTER);
				
		screen1.setLayout(new BorderLayout());
		screen1.add(screen1_h, BorderLayout.CENTER);
						
		//top 2 name holder
		screen2 = new ImagePanel(screen);
						
		screen2_h = new JLabel();
		screen2_h.setFont(g_font);
		screen2_h.setForeground(Color.yellow);
		screen2_h.setHorizontalAlignment(SwingConstants.CENTER);
						
		screen2.setLayout(new BorderLayout());
		screen2.add(screen2_h, BorderLayout.CENTER);
				
		//top 3 name holder
		screen3 = new ImagePanel(screen);
						
		screen3_h = new JLabel();
		screen3_h.setFont(g_font);
		screen3_h.setForeground(Color.yellow);
		screen3_h.setHorizontalAlignment(SwingConstants.CENTER);
						
		screen3.setLayout(new BorderLayout());
		screen3.add(screen3_h, BorderLayout.CENTER);
				
		//top 4 name holder
		screen4 = new ImagePanel(screen);
						
		screen4_h = new JLabel();
		screen4_h.setFont(g_font);
		screen4_h.setForeground(Color.yellow);
		screen4_h.setHorizontalAlignment(SwingConstants.CENTER);
						
		screen4.setLayout(new BorderLayout());
		screen4.add(screen4_h, BorderLayout.CENTER);
						
		// top 5 name holder
		screen5 = new ImagePanel(screen);
						
		screen5_h = new JLabel();
		screen5_h.setFont(g_font);
		screen5_h.setForeground(Color.yellow);
		screen5_h.setHorizontalAlignment(SwingConstants.CENTER);
				
		screen5.setLayout(new BorderLayout());
		screen5.add(screen5_h, BorderLayout.CENTER);
		
		screen1.setBounds(700, 150, 600, 75);
		screen2.setBounds(700, 250, 600, 75);
		screen3.setBounds(700, 350, 600, 75);
		screen4.setBounds(700, 450, 600, 75);
		screen5.setBounds(700, 550, 600, 75);
		
		// ------------- BUTTONS ----------------
		
		easy_n = Icons.icon("leader_e.png", 300, 80);
		easy_h = Icons.icon("leader_e.png", 320, 90);
		
		inter_n = Icons.icon("leader_i.png",300, 80);
		inter_h = Icons.icon("leader_i.png", 320, 90);
		
		hard_n = Icons.icon("leader_h.png", 300, 80);
		hard_h = Icons.icon("leader_h.png", 320, 90);
		
		ret = Icons.icon("return button.png", 60, 60);
		ret_h = Icons.icon("return button.png", 70, 70);
		
		// ------------- CREATING BUTTONS ------------
		
		back_b = new JButton(ret);
		easy_b = new JButton(easy_n);
		inter_b = new JButton(inter_n);
		hard_b = new JButton(hard_n);
		
		//button appearance
		for (JButton button : new JButton[] {back_b, easy_b, inter_b, hard_b}) {
			button.setBorderPainted(false);
			button.setContentAreaFilled(false);
			button.setFocusable(false);
			button.setOpaque(false);
		}
		
		// ----------- MOUSELISTENERS -----------------
		
		easy_b.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				easy_b.setIcon(easy_h);
			}
			@Override
			public void mouseExited(MouseEvent e) {
				if(!easy_stat) {
					easy_b.setIcon(easy_n);
				}
			}
			@Override
			public void mouseClicked(MouseEvent e) {
				if(!easy_stat && !inter_stat && !hard_stat) {
					easy_b.setIcon(easy_h);
					easy_stat = true;
					
					bkg.add(screen1);
					bkg.add(screen2);
					bkg.add(screen3);
					bkg.add(screen4);
					bkg.add(screen5);
					
					bkg.repaint();

				} else if (easy_stat && !inter_stat && !hard_stat){
					easy_b.setIcon(easy_n);
					easy_stat = false;
					
					bkg.remove(screen1);
					bkg.remove(screen2);
					bkg.remove(screen3);
					bkg.remove(screen4);
					bkg.remove(screen5);
					
					bkg.repaint();
				}
			}
		});
		
		inter_b.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				inter_b.setIcon(inter_h);
			}
			@Override
			public void mouseExited(MouseEvent e) {
				if(!inter_stat) {
					inter_b.setIcon(inter_n);
				}
 			}
			@Override
			public void mouseClicked(MouseEvent e) {
				if(!inter_stat && !easy_stat && !hard_stat) {
					inter_b.setIcon(inter_h);
					inter_stat = true;
					
					bkg.add(screen1);
					bkg.add(screen2);
					bkg.add(screen3);
					bkg.add(screen4);
					bkg.add(screen5);
					
					bkg.repaint();
					
				} else if (inter_stat && !easy_stat && !hard_stat){
					inter_b.setIcon(inter_n);
					inter_stat = false;
					
					bkg.remove(screen1);
					bkg.remove(screen2);
					bkg.remove(screen3);
					bkg.remove(screen4);
					bkg.remove(screen5);
					
					bkg.repaint();
				}
			}
		});
		
		hard_b.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				hard_b.setIcon(hard_h);
			}
			@Override
			public void mouseExited(MouseEvent e) {
				if(!hard_stat) {
					hard_b.setIcon(hard_n);
				}
			}
			@Override
			public void mouseClicked(MouseEvent e) {
				if(!hard_stat && !easy_stat && !inter_stat) {
					hard_b.setIcon(hard_h);
					hard_stat = true;
					
					bkg.add(screen1);
					bkg.add(screen2);
					bkg.add(screen3);
					bkg.add(screen4);
					bkg.add(screen5);
					
					bkg.repaint();
					
				} else if (hard_stat && !easy_stat && !inter_stat){
					hard_b.setIcon(hard_n);
					hard_stat = false;
					
					bkg.remove(screen1);
					bkg.remove(screen2);
					bkg.remove(screen3);
					bkg.remove(screen4);
					bkg.remove(screen5);
					
					bkg.repaint();
				}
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
		
		// -------------- BUTTON ACTIONS -------------
		
		back_b.addActionListener( e -> {
			System.out.println("Return");
			frame.showTitleScreen();
			revalidate();
			repaint();
		});
				
				
		// -------------- FORMATTING --------------
		setLayout(new BorderLayout());
		setPreferredSize(new Dimension(img.getWidth(frame), img.getHeight(frame)));
		add(bkg, BorderLayout.CENTER);
		
		back_b.setBounds(30, 25, 100, 100);
		easy_b.setBounds(125, 200, 300, 80);
		inter_b.setBounds(125, 350, 300, 80);
		hard_b.setBounds(125, 500, 300, 80);
		
		bkg.add(back_b);
		bkg.add(easy_b);
		bkg.add(inter_b);
		bkg.add(hard_b);
		
		bkg.revalidate();
		bkg.repaint();
	}
}
