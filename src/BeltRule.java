public class BeltRule implements Rule
{
    @Override
    public Violation check(CarObservation car)
    {
        boolean beltON=car.getisbeltON();

        if(!beltON)
        {
            return new Violation("Seatbelt","Seatbelt not fastened", 100);
        }

        return null;

    }
}
