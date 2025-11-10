package frontend;

import java.awt.*;
import java.awt.event.*;
import java.io.InputStream;

import javax.swing.*;

/*
 * For the main game play
 */

//--------- MAIN GAME PANEL --------------

public class Main_game_panel extends JPanel{
	private ParadigmPanic frame;
	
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
	private JPanel rp_panel, time_panel;
	private Font font, g_font;
	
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
		
		time_panel = new JPanel();
		time_panel.setBackground(new Color(0, 0, 0, 150));
		time_panel.setBounds(35, 200, 200, 80);
		time_panel.setLayout(new FlowLayout());
		t_screen.add(time_panel);
		
		//counter
		timer = new JLabel("00:00");
		timer.setFont(font);
		timer.setForeground(Color.WHITE);
		t_screen.add(timer);
		
		//tO center text
		t_screen.setLayout(new BorderLayout());
		t_screen.add(timer, BorderLayout.CENTER);
		timer.setHorizontalAlignment(SwingConstants.CENTER);
		
		rp_panel = new JPanel();
		rp_panel = new JPanel();
		rp_panel.setBackground(new Color(0, 0, 0, 0));
		rp_panel.setBounds(35, 200, 200, 80);
		rp_panel.setLayout(new FlowLayout());
		r_screen.add(rp_panel);
		
		points = new JLabel("20 PTS");
		points.setFont(font);
		points.setForeground(Color.WHITE);
		r_screen.add(points);
		
		r_screen.setLayout(new BorderLayout());
		r_screen.add(points, BorderLayout.CENTER);
		points.setHorizontalAlignment(SwingConstants.CENTER);
		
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
		
		mainGameFont();
		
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
		
		ans_1b.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				ans_1b.setIcon(answer);
			}
		});
		
		ans_2b.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				ans_2b.setIcon(answer);
			}
		});
		
		ans_3b.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				ans_3b.setIcon(answer);
			}
		});
		
		ans_4b.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				ans_4b.setIcon(answer);
			}
		});
		
		//power up buttons
		intern_b.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				intern_b.setIcon(intern_h);
			}
		});
		
		fifty_b.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				fifty_b.setIcon(fifty_h);
			}
		});
		
		code_b.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				code_b.setIcon(code_h);
			}
		});
		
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
