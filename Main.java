abstract class Vehicle{
    int year_of_manufacture;
    public Vehicle(int year_of_manufacture){
        this.year_of_manufacture=year_of_manufacture;
    }
    public abstract int getData();
    public abstract void putData(int year);
}

class TwoWheeler extends Vehicle{
    public TwoWheeler(int year_of_manufacture){
        super(year_of_manufacture);
    }
    public int getData(){
        return year_of_manufacture;
    }
    public void putData(int year){
        year_of_manufacture = year;
    }
}

final class FourWheeler extends Vehicle{
    public FourWheeler(int year_of_manufacture){
        super(year_of_manufacture);
        
    }
    public int getData()
    {
        return year_of_manufacture;
    }
    public void putData(int year){
        year_of_manufacture = year;
    }
}

class MyTwoWheeler extends TwoWheeler{
    public MyTwoWheeler(int year_of_manufacture){
        super(year_of_manufacture);
    }
}

public class Main{
    public static void main(String[] args) {
        MyTwoWheeler myTwoWheeler=new MyTwoWheeler(1988);
        System.out.println("Original year:"+myTwoWheeler.getData());
        myTwoWheeler.putData(2006);
        System.out.println("Updated year:"+myTwoWheeler.getData());
    }
}