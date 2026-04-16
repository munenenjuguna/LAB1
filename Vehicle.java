abstract class Vehicle{
    String name;
    double speed;
    int gas;

    public Vehicle (String name,double speed,int gas){
        this.name=name;
        this.speed=speed;
        this.gas=gas;
    }


    abstract double accelerate(double am);//am stands for accelerated amount
    abstract void stop();
    abstract int gas(int ag);//ag stands for amount of gas

}

interface Automobile{
    int numberofwheels=4;

    void setMode(String mode);//can be fast or slow
}

class Motorcycle extends Vehicle{
    public Motorcycle(String name,double speed,int gas){
        super(name,speed,gas);
    }

    public double accelerate(double am){
        speed = speed + am;
        return speed;
    }
    public void stop(){
        speed = 0;
        System.out.println("The car has stopped");
    }
    public int gas(int ag){
        gas = gas + ag;
        return gas;
    }
}
class Bus extends Vehicle{
    public Bus (String name, double speed, int gas){
        super(name,speed,gas);
    }
    public double accelerate(double am){
        speed = speed +am;
        return speed;
    }
    public void stop(){
        speed = 0;
        System.out.println("The Bus has stopped");
    }
    public int gas(int ag){
        gas = gas + ag;
        return gas;
    }
}
class Sedan extends Vehicle implements Automobile{
    String mode = "null";
    


    public Sedan(String name, double speed, int gas){
        super(name,speed,gas);
    }
    public double accelerate(double am){
        speed = speed + am;
        return speed;
    }
    public double accelerate(int am){
        speed = speed + am;
        return speed;
    }
    public void stop(){
        speed = 0;
        System.out.println("The sedan has stopped");
    }
    public int gas(int ag){
        gas=gas+ag;
        return gas;
    }
    public void setMode(String mode){
        this.mode=mode;
        System.out.println(name + "has been set to "+mode+ "mode.");

    }
}
class SportsCar extends Vehicle implements Automobile{
    String mode = "null";

    public SportsCar(String name, double speed, int gas){
        super(name,speed,gas);
    }
    public double accelerate(double am){
        speed=speed+am;
        return speed;
    }
    public void stop(){
        speed = 0;
        System.out.println("The sports car has stopped");
    }
    public int gas(int ag){
        gas=gas+ag;
        return gas;
    }
    public void setMode(String mode){
        this.mode=mode;
        System.out.println(name+ "mode is " + mode);
    }
} 
class Main{
    public static void main(String[] args){
        Sedan s = new Sedan("Ark",80.9,3);
        s.accelerate(20.9);
        s.accelerate(20);

    }
}