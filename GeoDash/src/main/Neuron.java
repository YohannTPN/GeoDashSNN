package main;

import java.awt.Graphics;
import java.awt.Image;
import java.awt.Point;
import java.io.Serializable;

import javax.swing.ImageIcon;

public class Neuron implements Serializable {

	double dx=3;
	double dy=1;
	int type=0;
	boolean rouge=true;
	
	
	static int[] BX= {0,8};
	static int[] BY= {-4,4};
	
	double x=0.5;
	double y=6.5;
	boolean on=false;
	
	static Image[] neurons= {
			new ImageIcon("neuron0.png").getImage(),
			new ImageIcon("neuron1.png").getImage(),
			new ImageIcon("neuron2.png").getImage(),
			new ImageIcon("neuron3.png").getImage(),
			new ImageIcon("neuron4.png").getImage(),
			new ImageIcon("neuron5.png").getImage(),
			new ImageIcon("neuron6.png").getImage(),
			new ImageIcon("neuron7.png").getImage(),
			new ImageIcon("neuron8.png").getImage(),
			new ImageIcon("neuron9.png").getImage(),
			new ImageIcon("neuron10.png").getImage(),
			new ImageIcon("neuron11.png").getImage(),
	};
	
	
	public Neuron(double Dx, double Dy, int Type, boolean Rouge) {
		dx=Dx;
		dy=Dy;
		type=Type;
		rouge=Rouge;
	}
	public Neuron Copy() {
		return new Neuron(dx,dy,type,rouge);
	}
	public static Neuron Random() {
		
		double Dx=Math.random()*(BX[1]-BX[0])+BX[0];
		double Dy=Math.random()*(BY[1]-BY[0])+BY[0];
		int Type=(int)(Math.random()*3);
		boolean Rouge=true;if(Math.random()<0.5) {Rouge=false;}
		return new Neuron(Dx,Dy,Type,Rouge);
		
	}
	
	public void Mutate() {
		if(Math.random()<0.1) {
			dx=dx+(Math.random()*2-1);
			dx=Math.max(BX[0], Math.min(BX[1], dx));
			dy=dy+(Math.random()*2-1);
			dy=Math.max(BY[0], Math.min(BY[1], dy));
		}
	}
	
	public void Render(Graphics g) {
		
		int Index=type;
		if(rouge)Index+=3;
		if(on)Index+=6;
		
		Point pos=Camera.Convert(x-0.5, y-0.5);
		g.drawImage(neurons[Index],pos.x-5,pos.y-5,null);
		
	}
	public void Update() {
		MakePos();
		MakeOn();
	}
	public void MakePos() {
		x=Player.x+dx;
		y=Player.y+dy;
	}
	public void MakeOn() {
		on=false;
		if(Terrain.At(x, y)==type) on=true;
		if(Terrain.At(x, y)>=2 && type==2) on=true;
		if(rouge) on=!on;
	}
	
}
