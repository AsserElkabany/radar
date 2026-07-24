public class SpeedRule implements Rule
{
    @Override
    public Violation check(CarObservation car)
    {
       CarType type = car.getCarType();
       double speed = car.getSpeed();

       if (type==CarType.PRIVATE && speed>80)
       {
            return new Violation( "Speed","Speed of " + car.getSpeed() + " exceeded max allowed 80",300
);
       }
       else if (type==CarType.BUS && speed>70)
       {
            return new Violation( "Speed","Speed of " + car.getSpeed() + " exceeded max allowed 70",300
);
       }
       else if (type==CarType.TRUCK && speed>60)
       {
           return new Violation( "Speed","Speed of " + car.getSpeed() + " exceeded max allowed 60",300
);
       }

       return null;





    }
}
