package frontend;

import java.awt.*;
import java.awt.event.*;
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
	private ImageIcon screen, timer_screen;
	
	//timer and RP holder
	private JLabel timer, rp_holder;
	private ImageIcon holder;
	private JPanel rp_panel, tile_panel;
	
	public Main_game_panel (ParadigmPanic frame) {
		this.frame = frame;
		
		// -------------- BACKGROUND SETUP --------------
		
		img = new ImageIcon(getClass().getResource("/resources/images/question page.png")).getImage();
		bkgholder = new ImagePanel(img);
		
		setLayout(new BorderLayout());
		setPreferredSize(new Dimension(img.getWidth(frame), img.getHeight(frame)));
		add(bkgholder, BorderLayout.CENTER);
		
		//---------------- RIGHT SIDE OF THE SCREEN --------------------
		
		holder = new ImageIcon(getClass().getResource("/resources/images/screen.png"));
		
		timer = new JLabel(holder);
		timer.setHorizontalTextPosition(JLabel.CENTER);
		timer.setVerticalTextPosition(JLabel.CENTER);
		//timer.setText("00:30");
		
		timer.setAlignmentX(Component.CENTER_ALIGNMENT);
		rp_panel.add(Box.createVerticalStrut(16));
		rp_panel.add(timer);
		rp_panel.add(Box.createVerticalGlue());
		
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
		ans_1b = new JButton(ans_1);
		ans_2b = new JButton(ans_1);
		ans_3b = new JButton(ans_1);
		ans_4b = new JButton(ans_1);
		
		//button appearance
		for (JButton button : new JButton[] {intern_b, fifty_b, unavail_b, ans_1b, ans_2b, ans_3b, ans_4b, code_b}) {
			button.setBorderPainted(false);
			button.setContentAreaFilled(false);
			button.setFocusable(false);
			button.setOpaque(false);
		}
		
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
		
		bkgholder.add(intern_b);
		bkgholder.add(fifty_b);
		bkgholder.add(code_b);
		bkgholder.add(ans_1b);
		bkgholder.add(ans_2b);
		bkgholder.add(ans_3b);
		bkgholder.add(ans_4b);
		
		bkgholder.add(win);
		bkgholder.add(loss);
		
		bkgholder.revalidate();
		bkgholder.repaint();
	}
}
