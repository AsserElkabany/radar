import java.util.Date;

public class Main 
{
    public static void main(String[] args)
    {
        
        FineRepository repository = new FineRepository();
        Radar radar = new Radar(repository);

        
        Rule speedRule = new SpeedRule();
        Rule seatbeltRule = new BeltRule();

        
        radar.addRule(speedRule);
        radar.addRule(seatbeltRule);

      
        CarObservation observation1 = new CarObservation("ABC123", 140, CarType.PRIVATE, false, new Date());
        CarObservation observation2 = new CarObservation("XYZ789", 90, CarType.TRUCK, true, new Date());
        CarObservation observation3 = new CarObservation("BUS001", 70, CarType.BUS, true, new Date());

        
        radar.scan(observation1);
        radar.scan(observation2);
        radar.scan(observation3);

       
        radar.getAllPossibleFines();
        radar.printStatistics();
        radar.getViolatedRulesCount();
        
    }
}