package main;

import java.awt.Graphics;
import java.awt.Image;
import java.awt.Point;

import javax.swing.ImageIcon;

public class Player {

	static double x=0.5;
	static double y=15.5;
	static double vy=0;
	static boolean alive=true;
	
	public static double speed=0.2074;
	public static double G=0.04;
	public static double jump=0.442;
	public static double maxFall=0.5;
	
	
	static Image player=new ImageIcon("player.png").getImage();
	
	public static void Render(Graphics g) {
		Point pos=Camera.Convert(x-0.5, y-0.5);
		g.drawImage(player,pos.x,pos.y,null);
	}
	public static void Reset() {
		alive=true;
		x=0.5;
		y=15.5;
		vy=0;
		Camera.x=18;
	}
	public static void Move(boolean Jump) {
		
		vy=Math.min(vy+G,maxFall);
		y+=vy;
		x+=speed;
		
		if(Collide()) alive=false;
		
		if(alive)if(OnGround()) {
			vy=0;
			y=(int)(y-0.5)+0.5;
			if(Jump)vy=-jump;
		}
		
		if(Spike()) alive=false;
		
	}
	public static boolean Spike() {
		double dx=0.2;
		double dy=0.25;
		
		if(Terrain.At(x+dx,y+dy)>1) return true;
		if(Terrain.At(x+dx,y-dy)>1) return true;
		if(Terrain.At(x-dx,y+dy)>1) return true;
		if(Terrain.At(x-dx,y-dy)>1) return true;
		
		return false;
	}
	public static boolean Collide() {
		
		if(Terrain.At(x+0.5,y-0.5)==1) return true;
		if(Terrain.At(x-0.5,y-0.5)==1) return true;
		if(Terrain.At(x+0.5,y+0.5)==1)
			if(Terrain.At(x-0.5,y+0.5)!=1) {
			
			double xin=(x-0.5)-(int)(x-0.5);
			double yin=(y-0.5)-(int)(y-0.5);
			
			if(xin/speed<yin/vy) return true;
			if(vy<0) return true;
		}
		return false;
	}
	public static boolean OnGround() {
		
		if(Terrain.At(x+0.5,y+0.5)==1) return true;
		if(Terrain.At(x-0.5,y+0.5)==1) return true;
		return false;
		
	}
	
	
	
}
