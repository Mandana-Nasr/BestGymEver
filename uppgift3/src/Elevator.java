public class Elevator {
    int level;

    public Elevator(int level){
        if (level < -2 || level>10){
            throw new IllegalArgumentException("This elevator requires an integer between -2 and 10");
        }
        this.level = level;

    }

    public void goTo(int destination){
        if(destination < -2 || destination > 10){
            throw new IllegalArgumentException("This elevator requires an integer between -2 and 10");
        }
        if (destination == level){
            System.out.println("The elevator is already on "+this.level+"th floor!");
        }else if(destination > level){
            System.out.println("The elevator goes upp to "+destination+"th floor!");
            level = destination;
        }else{
            System.out.println("The elevator goes down to "+destination+"th floor!");
            level = destination;
        }

    }

    public int where(){
        return level;
    }

}
