import java.util.Date;

public class CarObservation 
{
    private String plateNumber;
    private double speed;
    private CarType carType;
    private boolean beltON;
    private Date date;

    public CarObservation(String plateNumber ,double speed ,CarType carType ,boolean beltON ,Date date )
    {
        this.plateNumber = plateNumber;
        this.speed = speed;
        this.carType = carType;
        this.beltON = beltON;
        this.date = date;
    }

    public String getplateNumber()
    {
        return plateNumber;
    }
     public double getSpeed() 
    {
        return speed;
    }

    public CarType getCarType() 
    {
        return carType;
    }
    public boolean getisbeltON() 
    {
        return beltON;
    }

    public Date getDate() 
    {
        return date;
    }

    
}
