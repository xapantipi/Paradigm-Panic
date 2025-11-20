package frontend;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Finish_w extends JPanel{
	
	private final ParadigmPanic frame;
	
	private Icons icon;
	private Image img;
	private ImagePanel bkgholder;
	
	private ImageIcon continue_n, continue_h;
	private JButton continue_b;
	
	public Finish_w(ParadigmPanic frame) {
		this.frame = frame;
		
		// ------------------ BACKGROUND --------------
		img = new ImageIcon(getClass().getResource("/resources/images/win.png")).getImage();
		bkgholder = new ImagePanel(img);
		
		setLayout(new BorderLayout());
		setPreferredSize(new Dimension(img.getWidth(frame), img.getHeight(frame)));
		add(bkgholder, BorderLayout.CENTER);
		
		//---------------- BUTTONS ----------------
		continue_n = Icons.icon("continue.png", 250, 65);
		continue_h = Icons.icon("continue.png", 240, 60);
		
		continue_b = new JButton(continue_n);
		
		//button appearance
		for (JButton btn : new JButton[] {continue_b}) {
			btn.setBorderPainted(false);
			btn.setContentAreaFilled(false);
			btn.setFocusable(false);
			btn.setOpaque(false);
		}
		
		//button functionality
		continue_b.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				continue_b.setIcon(continue_h);
			}
			
			@Override
			public void mouseExited(MouseEvent e) {
				continue_b.setIcon(continue_n);
			}
			
			@Override
			public void mouseClicked(MouseEvent e) {
				continue_b.setIcon(continue_n);
			}
		});
		
		continue_b.addActionListener(e -> {
			System.out.println("Going back to title screeb");
			frame.showTitleScreen();
			frame.revalidate();
			frame.repaint();
		});
				
				
		// ------------- FINAL TOUCHES ---------------
				
		bkgholder.add(continue_b);
		
		continue_b.setBounds((frame.getWidth() / 2 - continue_n.getIconWidth() / 2), 575, 250, 65);
		
		bkgholder.revalidate();
		bkgholder.repaint();
	}
}

class Finish_l extends JPanel {
	
	private ParadigmPanic frame;
	
	private Icons icon;
	private Image img;
	private ImagePanel bkgholder;
	
	private ImageIcon continue_n, continue_h;
	private JButton continue_b;
	
	public Finish_l(ParadigmPanic frame) {
		this.frame = frame;
		
		// ------------------ BACKGROUND --------------
		img = new ImageIcon(getClass().getResource("/resources/images/loss.png")).getImage();
		bkgholder = new ImagePanel(img);
				
		setLayout(new BorderLayout());
		setPreferredSize(new Dimension(img.getWidth(frame), img.getHeight(frame)));
		add(bkgholder, BorderLayout.CENTER);
		
		//---------------- BUTTONS ----------------
		continue_n = Icons.icon("continue.png", 250, 65);
		continue_h = Icons.icon("continue.png", 240, 60);
			
		continue_b = new JButton(continue_n);
				
		//button appearance
		for (JButton btn : new JButton[] {continue_b}) {
			btn.setBorderPainted(false);
			btn.setContentAreaFilled(false);
			btn.setFocusable(false);
			btn.setOpaque(false);
		}
			
		//button functionality
		continue_b.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				continue_b.setIcon(continue_h);
			}
				
			@Override
			public void mouseExited(MouseEvent e) {
				continue_b.setIcon(continue_n);
			}
				
			@Override
			public void mouseClicked(MouseEvent e) {
				continue_b.setIcon(continue_n);
			}
		});
				
		continue_b.addActionListener(e -> {
			System.out.println("Going back to title screeb");
			frame.showTitleScreen();
			frame.revalidate();
			frame.repaint();
		});
						
					
		// ------------- FINAL TOUCHES ---------------
						
		bkgholder.add(continue_b);
		
		continue_b.setBounds((frame.getWidth() / 2 - continue_n.getIconWidth() / 2), 575, 250, 65);
		
		bkgholder.revalidate();
		bkgholder.repaint();
	}
}
