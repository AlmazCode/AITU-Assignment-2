public class Student extends Person
{
    public static final double SCHOLARSHIP = 36660.00;

    private double gpa;
    
    public Student()
    {
        super();
    }

    public Student(String name, String surname, double gpa)
    {
        super(name, surname);
        this.gpa = gpa;
    }

    public double getGpa()
    {
        return gpa;
    }

    public void setGpa(double gpa)
    {
        this.gpa = gpa;
    }

    @Override
    public String toString()
    {
        return String.format("Student: %d. %s %s", id, name, surname);
    }

    @Override
    public double getPaymentAmount()
    {
        if (gpa > 2.67) {
            return SCHOLARSHIP;
        }
        return 0.0;
    }
}
