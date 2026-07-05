public class Main {
    public static void main(String[] args) {
        Turtle larp = new Turtle();
        larp.speed(10);
        Turtle.bgcolor("lightblue");
        larp.up();

        // Initialize Pride Month Flag

            drawpridemonthflag(larp);
            larp.up();

        // Character Facing Right

            larp.setPosition(-100,-150); //Draw the Neck
            larp.shape("rectangle");
            larp.outlineWidth(5);
            larp.shapeSize(70, 75);
            larp.fillColor("bisque");
            larp.stamp();

            larp.setPosition(0.0,0.0);
            larp.left(180);
            larp.forward(100);

            larp.shape("circle"); //Draw the Head
            larp.outlineWidth(5);
            larp.shapeSize(250, 275);
            larp.fillColor("bisque");
            larp.stamp();

            larpreset(larp);

            larp.left(180);
            larp.forward(70);

            larp.down();
            larp.penColor("black");
            larp.width(5);

            larp.right(90);
            for (int i = 1; i <= 55; i++) { // Draw the Eye
                larp.left(3.27272727273); // FYI, I got this number from 180/55 so that it adds up to 180 degrees (half a circle).
                larp.forward(1);
            }

            larpreset(larp);

            larp.left(90); // Makes the turtle walks manually to the desired coordinate to draw the Mouth
            larp.forward(35);
            larp.left(90);
            larp.forward(75);
            larp.left(90);

            larp.shape("circle"); // Draw White Mouth
            larp.outlineWidth(5);
            larp.shapeSize(90, 30);
            larp.fillColor("white");
            larp.stamp();

            larpreset(larp);

            larp.penColor("red"); // Draw the Tongue
            larp.down();
            larp.width(6);
            larp.forward(50);
            larp.right(90);
            larp.forward(5);
            larp.right(90);
            larp.forward(50);
            larp.up();

            larpreset(larp);

            larp.setPosition(-100,-325); // Draws Body
            larp.shape("rectangle");
            larp.outlineWidth(5);
            larp.shapeSize(200, 300);
            larp.fillColor("cyan");
            larp.stamp();

            larpreset(larp);

            larp.setPosition(-180,-200); // Draw Circly Shoulder
            larp.shape("circle");
            larp.outlineWidth(5);
            larp.shapeSize(75, 75);
            larp.fillColor("cyan");
            larp.stamp();

            larpreset(larp);


            larp.setPosition(-35,-260); // Draw Arm
            larp.shape("rectangle");
            larp.outlineWidth(5);
            larp.shapeSize(60, 175);
            larp.right(45);
            larp.fillColor("bisque");
            larp.stamp();
            larp.left(45);


            larp.setPosition(-130,-250); // Draw Arm with Cloth
            larp.shape("rectangle");
            larp.outlineWidth(5);
            larp.shapeSize(75, 125);
            larp.fillColor("cyan");
            larp.left(45);
            larp.stamp();
            larp.right(45);


        // Character Facing Left


            larp.setPosition(150,-150); // Draw the Neck
            larp.shape("rectangle");
            larp.outlineWidth(5);
            larp.shapeSize(70, 75);
            larp.fillColor("brown");
            larp.stamp();

            larp.setPosition(250.0,0.0);
            larp.forward(100);

            larp.shape("circle"); // Draw the Head
            larp.outlineWidth(5);
            larp.shapeSize(250, 275);
            larp.fillColor("brown");
            larp.stamp();

            larpreset(larp);

            larp.forward(70);

            larp.down();
            larp.penColor("black");
            larp.width(5);

            larp.left(90);
            for (int i = 1; i <= 55; i++) { // Draw the Eye
                larp.right(3.27272727273);
                larp.forward(1);
            }

            larpreset(larp);

            larp.right(90); // Makes the turtle walks manually to the desired coordinate to draw the Mouth
            larp.forward(35);
            larp.right(90);
            larp.forward(75);
            larp.right(90);

            larp.shape("circle"); // Draw White Mouth
            larp.outlineWidth(5);
            larp.shapeSize(90, 30);
            larp.fillColor("white");
            larp.stamp();

            larpreset(larp);

            larp.penColor("red"); // Draw the Tongue
            larp.down();
            larp.width(6);
            larp.forward(50);
            larp.left(90);
            larp.forward(5);
            larp.left(90);
            larp.forward(50);
            larp.up();

            larpreset(larp);

            larp.setPosition(150,-325); // Draws Body
            larp.shape("rectangle");
            larp.outlineWidth(5);
            larp.shapeSize(200, 300);
            larp.fillColor("purple");
            larp.stamp();


            larp.setPosition(230,-200); // Draw Circly Shoulder
            larp.shape("circle");
            larp.outlineWidth(5);
            larp.shapeSize(75, 75);
            larp.fillColor("purple");
            larp.stamp();

            larpreset(larp);

            larp.setPosition(45,-260); // Draw Arm
            larp.shape("rectangle");
            larp.outlineWidth(5);
            larp.shapeSize(60, 175);
            larp.left(45);
            larp.fillColor("brown");
            larp.stamp();
            larp.right(45);

            larpreset(larp);

            larp.setPosition(160,-270); // Draw Arm with Cloth
            larp.shape("rectangle");
            larp.outlineWidth(5);
            larp.shapeSize(65, 170);
            larp.fillColor("purple");
            larp.right(45);
            larp.stamp();
            larp.left(45);

            larpreset(larp);
            larp.setPosition(5000,5000); // Move the turtle out of the frame, so I can take a screenshot.

        }


        public static void larpreset(Turtle larp) { // I created this simply just to make it easier to reset the Turtle (larp)
            larp.up();
            larp.shape("turtle");
            larp.shapeSize(40, 40);
            larp.fillColor("lime");
            larp.width(2);
        }

        public static void drawpridemonthflag(Turtle larp) { // Drawing the Pride Month Flag
            larp.setPosition(-400, 200);
            larp.down();
            larp.penColor("red");
            larp.width(80);
            larp.forward(800);



            larp.setPosition(-400, 120);
            larp.down();
            larp.penColor("orange");
            larp.width(80);
            larp.forward(800);



            larp.setPosition(-400, 40);
            larp.down();
            larp.penColor("yellow");
            larp.width(80);
            larp.forward(800);



            larp.setPosition(-400, -40);
            larp.down();
            larp.penColor("green");
            larp.width(80);
            larp.forward(800);



            larp.setPosition(-400, -120);
            larp.down();
            larp.penColor("blue");
            larp.width(80);
            larp.forward(800);



            larp.setPosition(-400, -200);
            larp.down();
            larp.penColor("purple");
            larp.width(80);
            larp.forward(800);

        }

}



