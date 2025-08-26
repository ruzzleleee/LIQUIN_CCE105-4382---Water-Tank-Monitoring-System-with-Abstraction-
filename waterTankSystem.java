import javax.swing.*;

abstract class tankContainer {
    int capacity;
    int currentLevel;

    public tankContainer(int maxCap){
        this.capacity = maxCap;
        this.currentLevel = 0;
    }

    public abstract void fillTank(int liters);
    public abstract void useWater(int liters);
    public abstract String checkStat();
}

//subclass for homeTank
class homeTank extends tankContainer {
    public homeTank() {
        super(500);
    }

    @Override
    public void fillTank(int liters) {
       if (currentLevel + liters >= capacity) {
            currentLevel = capacity; 
       } else {
        currentLevel += liters;
       }
    }

    @Override
    public void useWater(int liters) {
        if (currentLevel - liters <= 0) {
            currentLevel = 0;
        } else {
            currentLevel -= liters;
        }
    }

    @Override
    public String checkStat() {
        if (currentLevel == 0) {
            return "Tank is Empty!";
        }
        else if (currentLevel == capacity) {
            return "Tank is Full!";
        }
        else {
            return "Tank is In Use.";
        }

    }

}

//subclass for builduingTank
class builduingTank extends tankContainer {
    public builduingTank(){
        super(1500);
    }


    @Override
    public void fillTank(int liters) {
       if (currentLevel + liters >= capacity) {
            currentLevel = capacity; 
       } else {
        currentLevel += liters;
       }
    }

    @Override
    public void useWater(int liters) {
        if (currentLevel - liters <= 0) {
            currentLevel = 0;
        } else {
            currentLevel -= liters;
        }
    }

    @Override
    public String checkStat() {
        if (currentLevel == 0) {
            return "Tank is Empty!";
        }
        else if (currentLevel == capacity) {
            return "Tank is Full!";
        }
        else {
            return "Tank is In Use.";
        }

    }
}



public class waterTankSystem {
    public static void main(String args[]){
        tankContainer tank = null;
        int tankType;
        int actionType;
        int numliters;
        String status;

        JOptionPane.showMessageDialog(null, "WATER TANK MONITORING SYSTEM");

        tankType = Integer.parseInt(JOptionPane.showInputDialog("Enter type of tank: (1) HomeTank (2) BuildingTank"));

        if (tankType == 1) {
            tank = new homeTank();

        } else if (tankType == 2) {
            tank = new builduingTank();

        } else {
            JOptionPane.showMessageDialog(null, "System Error");
        }


        while (true) {
            actionType = Integer.parseInt(JOptionPane.showInputDialog("Enter type of action: (1) Fill Tank (2) Use Water"));
            
            numliters = Integer.parseInt(JOptionPane.showInputDialog("Enter Liters: "));

        
            if (actionType == 1) {
                tank.fillTank(numliters);
                JOptionPane.showMessageDialog(null, numliters + " liters added. Current level: " +
                        tank.currentLevel + "/" + tank.capacity);

            } else if (actionType == 2) {
                tank.useWater(numliters);
                 JOptionPane.showMessageDialog(null, numliters + " liters used. Current level: " +
                        tank.currentLevel + "/" + tank.capacity);
                
            } else {
                JOptionPane.showMessageDialog(null, "System Error");
            }

            status = tank.checkStat();
            JOptionPane.showMessageDialog(null, "Checking Status: " + status);

            if (status.equals("Tank is Empty!") || status.equals("Tank is Full!")) {
                JOptionPane.showMessageDialog(null, status + " Program ended.");
                break;
            }
        }
    } 

}
