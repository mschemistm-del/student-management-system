package on_my_own_cons.Carpet_task;



public class Carpet {
    double width;
    double length;
    double cost;

    public Carpet(double width, double length){
        this.width=width;
        this.length=length;
        this.cost=8;

    }
    public double getArea(){
        this.width=width;
        this.length=length;
        return width*length;

    }
    public double getCost(){
        return cost;
    }


    public double getTotalCost() {
        return width * length * cost;
    }
    }



