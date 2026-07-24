import java.util.List;
import java.util.ArrayList;
import java.util.Date;

public class Fine 
{
private String plateNumber;
private List<Violation> violations;
private Date date;

public Fine(String plateNumber, Date date)
{
    this.plateNumber = plateNumber;
    this.date = date;
    this.violations = new ArrayList<>();
}

public void addViolation(Violation violation)
{
    violations.add(violation);
}

public List<Violation> getViolations()
{
    return violations;
}
public String getPlateNumber()
{
    return plateNumber;
}

public Date getDate()
{
    return date;
}
public double getTotalAmount()
{
    double sum=0;
    for(int i=0 ;i< violations.size(); i++)
    {
        sum+=violations.get(i).getFee();
    }
    return sum;
}

}
