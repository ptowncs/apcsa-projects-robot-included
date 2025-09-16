package robot;

import kareltherobot.*;

public class RoomCleaner implements Directions {
// fix turn logic
    public static void main(String[] args) {

        World.setVisible(true);// allows us to see the run output
        // the bigger the street, the farther north
        World.setSize(20, 20);
        World.readWorld("finalTestWorld2024.wld");
        World.setDelay(0);

        Robot r = new Robot(26, 101, North, 0);

        // goto corner
        for (int i = 0; i < 2; i++) {
            gotoEdge(r);
            turnRight(r);
        }
        // face open direction
        while (!(r.frontIsClear())) {
            r.turnLeft();
        }
        // record length of box
        int length = 1;
        while (r.frontIsClear()){
            r.move();
            length += 1;
        }

        // record width of box
        turnRight(r);
        int width = 1;
        while (r.frontIsClear()) {
            r.move();
            width += 1;
        }
        
        // find area
        int area = length * width;
        
        turnRight(r);

        
        boolean lturn = false; 
        // Stats variables
        int num_beepers = 0;
        int num_piles = 0;
        int pile_size = 0;
        int lpile_size = 0;
        int lpile_x = 0;
        int lpile_y = 0;

        int count = 1;
        while (count <= area) {
            while (r.nextToABeeper()) {
                pile_size += 1;
                r.pickBeeper();
            }
            if (pile_size > 0) {
                num_piles += 1;
            }
            if (pile_size > lpile_size) {
                // store largest pile
                lpile_size = pile_size;
                lpile_x = r.avenue();
                lpile_y = r.street();
            }
            num_beepers += pile_size;
            pile_size = 0;
            // move to next intersection
            if (r.frontIsClear()) {
                r.move();
                count += 1;
            } else {
                if (lturn) {
                    r.turnLeft();
                    if (r.frontIsClear()) {
                        r.move();
                    } else {
                        break;
                    }
                    count += 1;
                    r.turnLeft();
                } else {
                    turnRight(r);
                    if (r.frontIsClear()) {
                        r.move();
                    } else {
                        break;
                    }
                    count += 1;
                    turnRight(r);
                }
                lturn = !lturn;

            }
        }
        double avg_pile_size;
        double percent_dirty;

        System.out.println("Area is: " + area);
        System.out.println("Number of Beepers: " + num_beepers);
        System.out.println("Number of piles:" + num_piles);
        System.out.println("Largest pile size: " + lpile_size);
        System.out.println("Largest pile coordinates: x: " + lpile_x + ", y: " + lpile_y);
        if (num_piles != 0) {
            avg_pile_size = (double) num_beepers / num_piles;

            System.out.println("Average Pile Size: " + avg_pile_size);

        } else {
            System.out.println("Not enough data to compute averages.");
        }

        if(area != 0){
            percent_dirty = (double) num_piles / area;
            System.out.println("Percent Dirty: " + (percent_dirty));
        } else {
            System.out.println("Divide by zero error");
        }

    }

    private static void gotoEdge(Robot r) {
        while (r.frontIsClear()) {
            r.move();
        }
    }

    private static void turnRight(Robot r) {
        for (int i = 0; i < 3; i++) {
            r.turnLeft();
        }

    }
}
