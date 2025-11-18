package frontend;

import javax.swing.*;
//import java.awt.*;

public class ParadigmPanic extends JFrame{
	private SwingApp titleScreen;
	private HowToPlay instructions;
	private Start gamestart;
	private difficulty difficulty;
	private Main_game_panel game_panel;
	private Finish_w win;
	private Finish_l loss;
	private LeaderBoard lead;
	private SpalshScreen splash;
	
	public ParadigmPanic() {
		setTitle("Paradigm Panic!");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(1900, 1080);
		setResizable(false);
		
		spalshS();
		
		setLocationRelativeTo(null);
		setVisible(true);
	} 
	
	public void spalshS() {
		splash = new SpalshScreen(this);
		setContentPane(splash);
		revalidate();
		repaint();
		pack();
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
	
	public void showDifficulty() {
		difficulty = new difficulty(this);
		setContentPane(difficulty); 
		revalidate();
		repaint();
		pack();
	} 
	
	public void showMainpanel() {
		game_panel = new Main_game_panel(this);
		setContentPane(game_panel);
		revalidate();
		repaint();
		pack();
	}
	
	public void showWin() {
		win = new Finish_w(this);
		setContentPane(win);
		revalidate();
		repaint();
		pack();
	}
	
	public void showLoss() {
		loss = new Finish_l(this);
		setContentPane(loss);
		revalidate();
		repaint();
		pack();
	}
	
	public void showLead() {
		lead = new LeaderBoard(this);
		setContentPane(lead);
		revalidate();
		repaint();
		pack();
	}
	
	public static void main(String args[]) {
		SwingUtilities.invokeLater(ParadigmPanic::new);
	}
}
