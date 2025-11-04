package main;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.RenderingHints;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;

public class Brain implements Serializable {
	
	
	ArrayList<Net> nets=new ArrayList<Net>();
	boolean Jump=false;
	
	public static int maxNets=4;
	
	public void Render(Graphics g) {
		
		
		for(int i=0;i<nets.size();i++) {
			nets.get(i).Render(g);
		}
		
		Graphics2D g2g =(Graphics2D)g;
		g2g.setStroke(new BasicStroke(3));
		g2g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		
		Point pos=Camera.Convert(Player.x+Neuron.BX[0]-0.5, Player.y+Neuron.BY[0]-0.5);
		g.setColor(new Color(255,255,255));
		g.drawRect(pos.x, pos.y, (Neuron.BX[1]-Neuron.BX[0]+1)*Camera.Pixel, (Neuron.BY[1]-Neuron.BY[0]+1)*Camera.Pixel);
		
	}
	public double Evaluate() {
		Player.Reset();
		while(Player.alive) {
			Update();
			Player.Move(Jump);
		}
		return Player.x;
	}
	public Brain Copy() {
		Brain b=new Brain();
		for(int i=0;i<nets.size();i++) {
			b.nets.add(nets.get(i).Copy());
		}
		return b;
	}
	public void Update() {
		Jump=false;
		for(int i=0;i<nets.size();i++) {
			nets.get(i).Update();
			if(nets.get(i).on) Jump=true;
		}
	}
	public static Brain Random() {
		Brain brain=new Brain();
		
		int N=(int)(Math.random()*maxNets)+1;
		for(int i=0;i<N;i++) {
			brain.nets.add(Net.Random());
		}
		return brain;
	}
	public void Mutate() {
		
		for(int i=0;i<nets.size();i++) {
			nets.get(i).Mutate();
			if(Math.random()<0.04) nets.set(i, Net.Random());
			if(nets.size()>1)if(Math.random()<0.02) {nets.remove(i);i--;}
		}
		
		if(Math.random()<0.03)if(nets.size()<maxNets) nets.add(Net.Random());
		
	}
	
	public void Save(String filename) {
	    try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filename))) {
	        out.writeObject(this);
	    } catch (IOException e) {
	        e.printStackTrace();
	    }
	}
	
	public static Brain Load(String filename) {
	    try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(filename))) {
	        return (Brain) in.readObject();
	    } catch (IOException | ClassNotFoundException e) {
	        e.printStackTrace();
	        return null;
	    }
	}



}
