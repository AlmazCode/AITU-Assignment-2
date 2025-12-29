public class Employee extends Person
{
    private String position;
    
    private double salary;

    public Employee()
    {
        super();
    }

    public Employee(String name, String surname, String poisition, double salary)
    {
        super(name, surname);
        this.position = poisition;
        this.salary = salary;
    }

    public double getSalary()
    {
        return salary;
    }

    public void setPosition(String position)
    {
        this.position = position;
    }

    public void setSalary(double salary)
    {
        this.salary = salary;
    }

    @Override
    public String getPosition()
    {
        return position;
    }

    @Override
    public String toString()
    {
        return String.format("Employee: %d. %s %s", id, name, surname);
    }

    @Override
    public double getPaymentAmount()
    {
        return salary;
    }
}
