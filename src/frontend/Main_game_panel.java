package frontend;

import java.awt.*;
import java.util.*;
import java.awt.event.*;
import java.io.InputStream;

import javax.swing.*;

/*
 * For the main game play
 */

//--------- MAIN GAME PANEL --------------

public class Main_game_panel extends JPanel{
	private ParadigmPanic frame;
	
	//button statuses
	private boolean askI_status;
	private boolean fifty_status;
	private boolean snippet_status;
	private boolean answered1, answered2, answered3, answered4;
	
	private Icons icon;
	private Image img;						//bkg image
	private ImagePanel bkgholder; 			//bkg holder
	
	//lifelines
	private JButton intern_b, fifty_b, code_b, recharge_b, unavail_b, ans_1b, ans_2b, ans_3b, win, loss, ans_4b;
	private ImageIcon intern_h, fifty_h, code_h;
	private ImageIcon intern_n, fifty_n, code_n, recharge_n, unavail_n, ans_1, answer, correct, wrong;
	//private ImageIcon screen, timer_screen;
	
	//timer and RP holder
	private JLabel timer, points;
	private Image screen;
	private ImagePanel t_screen, r_screen;
	//private JPanel rp_panel, time_panel;
	private Font font, g_font;
	
	//lifeline screen
	private JLabel hints;
	private ImagePanel h_screen;
	private JPanel hint;
	private Image ask;
	
	//for questions and choices
	private JLabel ques, choice_a, choice_b, choice_c, choice_d;
	private JPanel question;
	
	//loading font
	private void loadGameFontIfAvailable() {
		try(InputStream is = getClass().getResourceAsStream("/resources/font/pixelFont.ttf")) {
			if (is != null) {
				Font f = Font.createFont(Font.TRUETYPE_FONT, is);
				font = f.deriveFont(25f);
			}
		} catch (Exception ignore) {
			//catch phrase is empty
		}
	}
	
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
	
	public Main_game_panel (ParadigmPanic frame) {
		this.frame = frame;
		
		//for lifeline button status, if true button has been clicked, if false button is idle
		askI_status = false;
		fifty_status = false;
		snippet_status = false;
		answered1 = false;
		answered2 = false;
		answered3 = false;
		answered4 = false;
		
		
		// -------------- BACKGROUND SETUP --------------
		
		img = new ImageIcon(getClass().getResource("/resources/images/question page.png")).getImage();
		bkgholder = new ImagePanel(img);
		
		setLayout(new BorderLayout());
		setPreferredSize(new Dimension(img.getWidth(frame), img.getHeight(frame)));
		add(bkgholder, BorderLayout.CENTER);
		
		//---------------- RIGHT SIDE OF THE SCREEN --------------------
		
		loadGameFontIfAvailable();
		
		screen = new ImageIcon(getClass().getResource("/resources/images/screen.png")).getImage();
		t_screen = new ImagePanel(screen);									//timer screen bkg/holder
		r_screen = new ImagePanel(screen);									//reputation points screen bkg/holder
		
		//time_panel = new JPanel();
		//time_panel.setBackground(new Color(0, 0, 0, 0));
		//time_panel.setBounds(35, 200, 200, 80);
		//time_panel.setLayout(new FlowLayout());
		//t_screen.add(time_panel);
		
		//counter
		timer = new JLabel("00:00");
		timer.setFont(font);
		timer.setForeground(Color.WHITE);
		
		//tO center text
		t_screen.setLayout(new BorderLayout());
		t_screen.add(timer, BorderLayout.CENTER);
		timer.setHorizontalAlignment(SwingConstants.CENTER);

		//no need because image panel is already a jpanel since it extends JPanel
		/*rp_panel = new JPanel();
		rp_panel.setBackground(new Color(0, 0, 0, 0));
		rp_panel.setBounds(35, 200, 200, 80);
		rp_panel.setLayout(new FlowLayout());
		r_screen.add(rp_panel);*/
		
		points = new JLabel("20 PTS");
		points.setFont(font);
		points.setForeground(Color.WHITE);
		
		r_screen.setLayout(new BorderLayout());
		r_screen.add(points, BorderLayout.CENTER);
		points.setHorizontalAlignment(SwingConstants.CENTER);
		
		// -------------- LIFE LINE SCREEN SET UP ---------------
		
		mainGameFont();
		
		ask = new ImageIcon(getClass().getResource("/resources/images/ask bubble.png")).getImage();
		
		h_screen = new ImagePanel(ask);									//screen where the hint will show up
		hint = new JPanel();
		hint.setBackground(new Color(0, 0, 0, 0));
		hint.setBounds(0, 450, 350, 450);
		hint.setLayout(new FlowLayout());
		
		h_screen.setBackground(new Color(0, 0, 0, 0));
		h_screen.add(hint);
		
		//hint content
		hints = new JLabel("Lifelife content");
		hints.setFont(g_font);
		hints.setForeground(Color.black);
		
		h_screen.setLayout(new BorderLayout());
		h_screen.add(hints, BorderLayout.CENTER);
		hints.setHorizontalAlignment(SwingConstants.CENTER);
		
		
		// -------------- BUTTONS NANAMAN ----------------
		
		intern_n = Icons.icon("ask.png", 250, 90);
		intern_h = Icons.icon("ask.png", 210, 80);
		
		fifty_n = Icons.icon("50.png", 250, 90);
		fifty_h = Icons.icon("50.png", 210, 80);
		
		code_n = Icons.icon("code.png", 250, 90);
		code_h = Icons.icon("code.png", 210, 80);
		
		unavail_n = Icons.icon("WEFWEF.png", 250, 90);
		
		//answer buttons
		ans_1 = Icons.icon("answer_button.png", 460, 125);
		answer = Icons.icon("answer_button.png", 470, 140);
		
		//creating buttons for lifelines
		intern_b = new JButton(intern_n);
		fifty_b = new JButton(fifty_n);
		unavail_b = new JButton(unavail_n);
		code_b = new JButton (code_n);
		
		win = new JButton("Win");
		loss = new JButton();
		
		//answer buttons
		ans_1b = new JButton("He worked in the field", ans_1);
		ans_2b = new JButton("He had an outstanding performance", ans_1);
		ans_3b = new JButton("Option 3", ans_1);
		ans_4b = new JButton("Option 4", ans_1);
		
		//button appearance
		for (JButton button : new JButton[] {intern_b, fifty_b, unavail_b, ans_1b, ans_2b, ans_3b, ans_4b, code_b}) {
			button.setBorderPainted(false);
			button.setContentAreaFilled(false);
			button.setFocusable(false);
			button.setOpaque(false);
		}
		
		// -------------- FOR QUESTIONS AND CHOICES -------------------
		
		question = new JPanel();
		question.setBackground(new Color(0, 0, 0, 0));
		question.setSize(new Dimension(792, 385));
		question.setLayout(new BorderLayout());
		
		ques = new JLabel("Why did the scarecrow become successful in his career?");
		ques.setFont(g_font);
		ques.setForeground(Color.BLACK);
		ques.setHorizontalAlignment(SwingConstants.CENTER);
		question.add(ques, BorderLayout.CENTER);
		
		//buttons
		ans_1b.setHorizontalTextPosition(SwingConstants.CENTER);
		ans_1b.setVerticalTextPosition(SwingConstants.CENTER);
		ans_1b.setFont(g_font);
		ans_1b.setForeground(Color.BLACK);
		
		ans_2b.setHorizontalTextPosition(SwingConstants.CENTER);
		ans_2b.setVerticalTextPosition(SwingConstants.CENTER);
		ans_2b.setFont(g_font);
		ans_2b.setForeground(Color.BLACK);
		
		ans_3b.setHorizontalTextPosition(SwingConstants.CENTER);
		ans_3b.setVerticalTextPosition(SwingConstants.CENTER);
		ans_3b.setFont(g_font);
		ans_3b.setForeground(Color.BLACK);
		
		ans_4b.setHorizontalTextPosition(SwingConstants.CENTER);
		ans_4b.setVerticalTextPosition(SwingConstants.CENTER);
		ans_4b.setFont(g_font);
		ans_4b.setForeground(Color.BLACK);
		
		// -------------- BUTTON SHENANEGANS ------------
		
		/*
		 * NOTE: remove boolean button status = false in final output
		 * button status = false is only there for the sake of testing
		 * since in the real game players can only pick on lifeline
		 */
		
		ans_1b.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (!answered1 && !answered2 && !answered3 && !answered4) {
					ans_1b.setIcon(answer);
					answered1 = true;
				} else {
					ans_1b.setIcon(ans_1);
					answered1 = false;
				}
			}
		});
		
		ans_2b.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (!answered1 && !answered2 && !answered3 && !answered4) {
					ans_2b.setIcon(answer);
					answered2 = true;
				} else {
					ans_2b.setIcon(ans_1);
					answered2 = false;
				}
			}
		});
		
		ans_3b.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (!answered1 && !answered2 && !answered3 && !answered4) {
					ans_3b.setIcon(answer);
					answered3 = true;
				} else {
					ans_3b.setIcon(ans_1);
					answered3 = false;
				}
			}
		});
		
		ans_4b.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (!answered1 && !answered2 && !answered3 && !answered4) {
					ans_4b.setIcon(answer);
					answered4 = true;
				} else {
					ans_4b.setIcon(ans_1);
					answered4 = false;
				}
			}
		});
		
		//power up buttons
		intern_b.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				System.out.println("Intern lifeline clicked");
				if (!askI_status && !fifty_status && !snippet_status) {
					intern_b.setIcon(intern_h);
					askI_status = true;

				} else if (askI_status && !fifty_status && !snippet_status){
					intern_b.setIcon(intern_n);
					askI_status = false;
				}
			}
		});
		
		fifty_b.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				System.out.println("Fifty-fifty lifeline clicked");
				if (!fifty_status && !askI_status && !snippet_status) {
					fifty_b.setIcon(fifty_h);
					fifty_status = true;
				}
			}
		});
		
		code_b.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (!snippet_status && !fifty_status && !askI_status) {
					code_b.setIcon(code_h);
					snippet_status = true;
				} else if (snippet_status && !fifty_status && !askI_status){
					code_b.setIcon(code_n);
					snippet_status = false;
				}
			}
		});
		
		//action listener for lifeline butons
		
		intern_b.addActionListener(e -> {
			if (!askI_status && !fifty_status && !snippet_status) {
				bkgholder.add(h_screen);
				
				System.out.println("ask intern lifeline activated");
				
			} else if (askI_status && !fifty_status && !snippet_status){
				bkgholder.remove(h_screen);
				
				System.out.println("ask intern lifeline deactivated");
				
			}
			repaint();
			revalidate();
		});
		
		fifty_b.addActionListener(e -> {
			if (!fifty_status && !askI_status && !snippet_status) {
				//temporary for the sake of testing
				//remove in final
				
				bkgholder.remove(ans_3b);
				bkgholder.remove(ans_2b);
				
				System.out.println("50-50 lifeline activated");
				
				revalidate();
				repaint();
			}
		});
		
		code_b.addActionListener(e -> {
			if (!snippet_status && !fifty_status && !askI_status) {
				bkgholder.add(h_screen);
				
				System.out.println("code snippet lifeline activated");
				
			} else if(snippet_status && !fifty_status && !askI_status){
				bkgholder.remove(h_screen);
				
				System.out.println("code snippet lifeline deactivated");
				
			}
			repaint();
			revalidate();
		});
		
		//temporary la ini remove when done
		win.addActionListener(e -> {
			frame.showWin();
			revalidate();
			repaint();
		});
		
		loss.addActionListener(e -> {
			frame.showLoss();
			revalidate();
			repaint();
		});
		
		//remove until here
		
		// -------------- FINAL TOUCHES ------------------
		
		win.setBounds(500, 10, 50,50);
		loss.setBounds(600, 10, 50, 50);
		
		intern_b.setBounds(50, 125, 250, 90);
		fifty_b.setBounds(50, 225, 250, 90);
		code_b.setBounds(50, 325, 250, 90);
		ans_1b.setBounds(317, 520, 460, 125);
		ans_2b.setBounds(754, 520, 460, 125);
		ans_3b.setBounds(317, 620, 460, 125);
		ans_4b.setBounds(754, 620, 460, 125);
		t_screen.setBounds(1250, 150, 200, 80);
		r_screen.setBounds(1250, 300, 200, 80);
		question.setBounds(375, 112, 792, 385);
		h_screen.setBounds(0, 450, 350, 450);
		
		bkgholder.add(intern_b);
		bkgholder.add(fifty_b);
		bkgholder.add(code_b);
		bkgholder.add(ans_1b);
		bkgholder.add(ans_2b);
		bkgholder.add(ans_3b);
		bkgholder.add(ans_4b);
		bkgholder.add(t_screen);
		bkgholder.add(r_screen);
		bkgholder.add(question);
		
		bkgholder.add(win);
		bkgholder.add(loss);
		
		bkgholder.revalidate();
		bkgholder.repaint();
	}
}
