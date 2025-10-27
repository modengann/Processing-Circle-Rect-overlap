import processing.core.*;

public class App extends PApplet {
    float circleX, circleY;
    int circle1Size = 80;

    float rectX = 50;
    float rectY = 125;
    float rectW = 70;
    float rectH = 475;
    
 

    public static void main(String[] args) {
        PApplet.main("App");
    }

    public void setup() {

      

    }

    public void settings() {
        size(800, 600);
    }

    public void draw() {
        background(100);
        circleX = mouseX;
        circleY = mouseY;

        fill(255);
        rect(rectX,rectY,rectW,rectH);

        if(circleOverlapsRect()){
            fill(255,0,0);
        }else{
            fill(0,255,0);
        }
       
        
        circle(circleX, circleY, circle1Size);

    }
    
    public boolean circleOverlapsRect(){
        float closestXOnRect = constrain(circleX, rectX, rectX + rectW);
        float closestYOnRect = constrain(circleY, rectY, rectY + rectH);

        if(dist(closestXOnRect,closestYOnRect,circleX,circleY) < circle1Size/2){
            return true;
        }else{
            return false;
        }
    }

   



}
