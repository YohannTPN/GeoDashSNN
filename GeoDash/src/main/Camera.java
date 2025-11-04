package main;

import java.awt.Point;

public class Camera {

	public static double x=4.5;
	public static double y=14;
	
	public static int Pixel=38;
	
	public static Point Convert(double X, double Y) {
		int px=(int)((X-x)*Pixel)+Game.WIDTH/2;
		int py=(int)((Y-y)*Pixel)+Game.HEIGHT/2;
		return new Point(px,py);
	}
	public static void Move() {
		double speed=0.5;
		if(KeyInput.Up) y-=speed;
		if(KeyInput.Down) y+=speed;
		if(KeyInput.Left) x-=speed;
		if(KeyInput.Right) x+=speed;
	}
	public static void MoveAuto() {
		x=Math.max(x, Player.x+5);
		double target=y;
		target=Math.max(Player.y-1, Math.min(Player.y+3, target));
		y=y*0.9+target*0.1;
	}
	
}
