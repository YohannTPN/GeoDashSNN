package main;

import java.awt.BasicStroke;
import java.awt.Canvas;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;

import javax.swing.ImageIcon;
import java.awt.Color;
import java.awt.Font;
import java.awt.Point;
import java.awt.RenderingHints;
import java.awt.image.BufferStrategy;

public class Game extends Canvas implements Runnable{
	
	
	public static int WIDTH=960;
	public static int HEIGHT=540;
	Window window;
	
	public static long DELTA=20;
	Thread thread;
	
	Brain B=Brain.Random();
	
	int Total=300;
	Brain[] List=new Brain[Total];
	int Gen=0;

	
	


	public Game() {
		
		this.addKeyListener(new KeyInput(this));
		this.addMouseListener(new MouseInput(this));
		this.addMouseWheelListener(new MouseInput(this));
		this.addMouseMotionListener(new MouseInput(this));
		this.setFocusable(true);
		
		window=new Window(this);
		
		thread = new Thread(this);
		thread.start();
		
	}
	
	
	//boucle
	public void run() {

		
		Debut();
		Evaluer();

		
		Player.Reset();
		
		long timer = System.currentTimeMillis();
		while(true) {
			if(System.currentTimeMillis()>timer+DELTA) {
				timer+=DELTA;
				
				DELTA=20;
				if(KeyInput.Shift) DELTA=60;
				if(KeyInput.Enter) DELTA=5;

				Tick();
				Render();
	
				
			}
		}
		
	}
	public void Tick() {

		B.Update();
		if(Player.alive) {Player.Move(B.Jump);}
		else {
			Generation();
		}
		Camera.MoveAuto();
		
	}
	public void Generation() {
		Gen+=1;
		Reproduire();
		Evaluer();
		Player.Reset();
	}
	public void Debut() {
		Terrain.loadFromImage("map.png");
		for(int i=0;i<Total;i++) {
			List[i]=Brain.Random();
		}
	}
	public void Evaluer() {
		double Max=0;
		for(int i=0;i<Total;i++) {
			double S=List[i].Evaluate();
			if(S>Max) {
				Max=S;
				B=List[i].Copy();
			}
		}
	}
	public void Reproduire() {
		for(int i=0;i<Total;i++) {
			Brain b=B.Copy();
			b.Mutate();
			List[i]=b;
		}
		List[0]=B.Copy();
	}
	
	
	//affichage
	public void Render(){
		BufferStrategy bs = this.getBufferStrategy();
		if(bs == null) {
			this.createBufferStrategy(2);
			return;
		}
		
		
		Graphics g = bs.getDrawGraphics();
		Graphics2D g2g =(Graphics2D)g;
		
		g2g.setStroke(new BasicStroke(6));
		g2g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		
		g.setColor(new Color(70,30,70));
		g.fillRect(0, 0, WIDTH,HEIGHT);
		
		
		
		
		Terrain.Render(g);
		Player.Render(g);
		
		B.Update();
		B.Render(g);
		
		g.setColor(new Color(255,255,255,200));
		g.setFont(new Font("Heiti SC",0,28));
		g.drawString("Score: "+((int)(Player.x*100))/100.0,25,45);
		g.setFont(new Font("Heiti SC",0,28));
		g.drawString("Génération: "+Gen,25,85);
		
		
		g.dispose();
		bs.show();
	
	}
	
	
	//entrées utilisateur
	public void Touche(String S) {
	    S = S.toLowerCase();

	    if (S.equals("s")) {
	        B.Save("saved_brain.dat");
	    }

	    if (S.equals("l")) {
	        Brain loaded = Brain.Load("saved_brain.dat");
	        if (loaded != null) {
	            B = loaded;
	            Gen = 0;
	            Player.Reset();
	            for (int i = 0; i < Total; i++) {
	                List[i] = B.Copy();
	                List[i].Mutate();
	            }
	        } else {
	            System.out.println("Echec du loading");
	        }
	    }
	    
	    if (S.equals("r")) {
	    	Gen = 0;
	    	Debut();
	    	Evaluer();
	    	Player.Reset();
	    }
	    
	}

	public void Click(Point P) {
		
	}
	public void Hover(Point P) {
		
	}
	public void Scroll(double V) {
		
	}
	
	
	//start
	public static void main(String args[]){
       new Game();
	}
	
}
