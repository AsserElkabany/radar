import java.util.ArrayList;
import java.util.List;

public class FineRepository 
{
    private List<Fine> fines;

    public FineRepository()
    {
        fines = new ArrayList<>();
    }


    public void save(Fine fine)
    {
      fines.add(fine);
    }

    public List<Fine> findAll()
    {
        return fines;
    }
}
