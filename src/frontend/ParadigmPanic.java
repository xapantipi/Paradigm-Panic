package frontend;

import javax.swing.*;
//import java.awt.*;

public class ParadigmPanic extends JFrame{
	private SwingApp titleScreen;
	private HowToPlay instructions;
	private Start gamestart;
	
	public ParadigmPanic() {
		setTitle("Paradigm Panic!");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(1920, 1080);
		setResizable(false);
		
		showTitleScreen();
		
		setLocationRelativeTo(null);
		setVisible(true);
	} 
	
	//to show title screen
	public void showTitleScreen() {
		titleScreen = new SwingApp(this);
		setContentPane(titleScreen);
		revalidate();
		repaint();
		pack();
	}
	
	//to show how to play screen
	public void showInstructions() {
		instructions = new HowToPlay(this);
		setContentPane(instructions);
		revalidate();
		getContentPane().repaint();
		pack();
	}
	
	public void showGameStart() {
		gamestart = new Start(this);
		setContentPane(gamestart);
		revalidate();
		repaint();
		pack();
	}
	
	public static void main(String args[]) {
		SwingUtilities.invokeLater(ParadigmPanic::new);
	}
}
