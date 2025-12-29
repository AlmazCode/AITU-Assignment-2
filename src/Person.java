public class Person implements Comparable<Person>, Payable
{

    private static int global_id;
    
    protected int id;
    protected String name = "Student";
    protected String surname = "Student";

    private int updateGlobalId()
    {
        return ++global_id;
    }

    public Person()
    {
        id = updateGlobalId();
    }

    public Person(String name, String surname)
    {
        this.name = name;
        this.surname = surname;
        id = updateGlobalId();
    }

    public int getId()
    {
        return id;
    }

    public String getName()
    {
        return name;
    }

    public String getSurname()
    {
        return surname;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public void setSurname(String surname)
    {
        this.surname = surname;
    }

    public String getPosition()
    {
        return "Student";
    }

    @Override
    public String toString()
    {
        return String.format("Person: %d. %s %s", id, name, surname);
    }

    @Override
    public double getPaymentAmount()
    {
        return 0.0;
    }

     @Override
    public int compareTo(Person other) {
        return Double.compare(this.getPaymentAmount(), other.getPaymentAmount());
    }
}
