package frontend;

import javax.swing.*;
import java.awt.*;

/*
 * Starting game including inputing name and choose category
 */

public class Start extends JPanel{
	
	private final ParadigmPanic frame;
	
	private Image bkgimg;
	private ImagePanel startbkg;
	private JButton continue_b, return_b;
	private ImageIcon continue_n, ret;	
	
	//for name
	private String name = "";
	private Font font = new Font("/resources/font/retropix.otf", 1, 28);
	
	//things needed for the name box
	private Rectangle nameBox = new Rectangle(600, 360, 720, 90);
	private boolean nameFocused = false;
	private boolean cursorOn = true;
	
	//for the name field
	private JComponent nameOverlay = new JComponent() {
		@Override
		protected void paintComponent(Graphics g) {
			super.paintComponent(g);
			Graphics2D g2 = (Graphics2D) g.create();
			
		}
	};
	
	public Start(ParadigmPanic frame) {
		
		this.frame = frame;
		
		bkgimg = new ImageIcon(getClass().getResource("/resources/images/name bkg.png")).getImage();
		startbkg = new ImagePanel(bkgimg);
		
		setLayout(new BorderLayout());
		
		setPreferredSize(new Dimension(bkgimg.getWidth(frame), bkgimg.getHeight(frame)));
		add(startbkg, BorderLayout.CENTER);
		
		//return button just in case u want to exit
		ret = Icons.icon("return button.png", 50, 50);
		continue_n = Icons.icon("continue.png", 250, 65);
		
		//creating buttons
		return_b = new JButton(ret);
		continue_b = new JButton(continue_n);
		
		//button appearance
		for (JButton btn : new JButton[] {return_b, continue_b}) {
			btn.setBorderPainted(false);
			btn.setContentAreaFilled(false);
			btn.setFocusable(false);
			btn.setOpaque(false);
		}
		
		//actions for buttons
		return_b.addActionListener(e -> {
			System.out.println("Returning");
			frame.showTitleScreen();
			frame.revalidate();
			frame.repaint();
		});
		
		continue_b.addActionListener(e -> {
			System.out.println("Next: choose difficulty");
			frame.revalidate();
			frame.repaint();
		});
		
		return_b.setBounds(30, 25, 100, 100);
		continue_b.setBounds(650, 520, 250, 65);

		startbkg.add(return_b);
		startbkg.add(continue_b);
		
		startbkg.revalidate();
		startbkg.repaint();
	}
	
}

class difficulty extends JPanel {
	
	private final ParadigmPanic frame;
	
	public difficulty (ParadigmPanic frame) {
		this.frame = frame;
	}
}






