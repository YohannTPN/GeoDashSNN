package main;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.RenderingHints;
import java.io.Serializable;
import java.util.ArrayList;

public class Net implements Serializable {

	ArrayList<Neuron> neurons=new ArrayList<Neuron>();
	
	double x=0;
	double y=0;
	boolean on=false;
	
	
	public static int maxNeurons=3;
	
	
	public Net Copy() {
		Net N=new Net();
		for(int i=0;i<neurons.size();i++) {
			N.neurons.add(neurons.get(i).Copy());
		}
		return N;
	}
	public static Net Random() {
		Net net=new Net();
		
		int N=(int)(Math.random()*maxNeurons)+1;
		for(int i=0;i<N;i++) {
			net.neurons.add(Neuron.Random());
		}
		return net;
	}
	public void Mutate() {
		
		for(int i=0;i<neurons.size();i++) {
			neurons.get(i).Mutate();
			if(Math.random()<0.15) neurons.set(i, Neuron.Random());
			if(neurons.size()>1)if(Math.random()<0.05) {neurons.remove(i);i--;}
		}
		
		if(Math.random()<0.08)if(neurons.size()<maxNeurons) neurons.add(Neuron.Random());
		
	}
	public void Render(Graphics g) {
		
		Graphics2D g2g =(Graphics2D)g;
		g2g.setStroke(new BasicStroke(1));
		g2g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		
		
		x=0;
		y=0;
		
		for(int i=0;i<neurons.size();i++) {
			neurons.get(i).Render(g);
			x+=neurons.get(i).x;
			y+=neurons.get(i).y;
		}
		
		x/=neurons.size();
		y/=neurons.size();
		
		Point pos=Camera.Convert(x, y);
		
		for(int i=0;i<neurons.size();i++) {
			Point pn=Camera.Convert(neurons.get(i).x, neurons.get(i).y);
			g.setColor(new Color(0,0,0));
			if(neurons.get(i).on) {g.setColor(new Color(255,255,255));}
			g.drawLine(pos.x, pos.y, pn.x, pn.y);
		}
		
		
		int R=14;
		g.setColor(new Color(0,0,0,100));
		if(on)g.setColor(new Color(180,255,255,180));
		g.fillOval(pos.x-R, pos.y-R, R*2, R*2);
		g.setColor(new Color(255,255,255,100));
		if(on)g.setColor(new Color(255,255,255));
		g.drawOval(pos.x-R, pos.y-R, R*2, R*2);
		
	}
	public void Update() {
		on=true;
		for(int i=0;i<neurons.size();i++) {
			neurons.get(i).Update();
			if(!neurons.get(i).on) on=false;
		}
	}
	
}
