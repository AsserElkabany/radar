import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
public class Radar 
{
    private List<Rule> rules;
    private FineRepository repository;

public Radar(FineRepository repository)
{
    this.repository = repository;
    this.rules = new ArrayList<>();
}
public void addRule(Rule rule)
{
    rules.add(rule);
}
public void scan (CarObservation car)
{
    List<Violation> violations=new ArrayList<>();
    for (Rule rule :rules)
    {
        Violation v=rule.check(car);
        if(v!=null)
        {
            violations.add(v);
        }
    }
    if (!violations.isEmpty())
    {
        Fine fine = new Fine(car.getplateNumber(), car.getDate());

        for (Violation v : violations)
        {
            fine.addViolation(v);
        }

        repository.save(fine);
        
        System.out.println("Traffic for car " + car.getplateNumber());
        System.out.println("Total amount: " + fine.getTotalAmount() + " EGP");
        System.out.println("Violations:");
        for (Violation v : violations)
        {
            System.out.println("- " + v.getDescription() + " : " + v.getFee() + " EGP");
        }
    }
}

    public void getAllPossibleFines()
    {
    List<Fine> allFines = repository.findAll();

    for (Fine fine : allFines)
    {
        String plate = fine.getPlateNumber();
        double total = fine.getTotalAmount();

        System.out.println("Plate: " + plate);
        System.out.println("Total: " + total);
        System.out.println("------------------");
    }
    }
    
    public void getViolatedRulesCount()
    {
       Map<String, Integer> ruleCount = new HashMap<>();

    for (Fine fine : repository.findAll())
    {
        for (Violation v : fine.getViolations())
        {
            String rule = v.getRuleName();

            if (ruleCount.containsKey(rule))
            {
                ruleCount.put(rule, ruleCount.get(rule) + 1);
            }
            else
            {
                ruleCount.put(rule, 1);
            }
        }
    }

    System.out.println("Violated Rules Count:");

    for (String rule : ruleCount.keySet())
    {
        System.out.println(rule + " : " + ruleCount.get(rule));
    }
    }


    public void printStatistics()
    {
        int totalFines = repository.findAll().size();
        double totalAmount = 0;

        for (Fine fine : repository.findAll())
        {
            totalAmount += fine.getTotalAmount();
        }

        System.out.println("Total Fines: " + totalFines);
        System.out.println("Total Amount Collected: " + totalAmount);
    }

    
}


