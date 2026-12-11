
/**
 * Adjunct describes a pay type defined by its use of hours by hourly rate to calculate pay.
 *
 * @author Moses Mendez
 * @version v1.0
 * @since 12/06/2026
 */
public class Adjunct extends Employee
{
    public double hours, hrRate;
    
    /**
     * Adjunct() is a no-arg constructor that aims to create an Adjunct employee object with 0 hours worked and 0 hrly rate.
     */
    public Adjunct(){
        super();
        hours=0;
        hrRate=0;
    }
    
    /**
     * Adjunct(String, int, String, double, double) is an Adjunct employee constructor that aims to create an Adjunct object using descriptive attributes of name, hire year, id number, hours worked, and hourly rate.
     * 
     * @param  inName is a String variable describing employee name.
     * @param  inHireYear is an int variable describing year hired.
     * @param  inIdNum is a String variable describing employee ID number.
     * @param  inHours is a double variable describing hours worked.
     * @param  inHrRate is a double variable describing hourly rate
     */
    public Adjunct(String inName, int inHireYear, String inIdNum, double inHours, double inHrRate){
        super(inName, inHireYear, inIdNum);
        hours = inHours;
        hrRate = inHrRate;
    }
    
    /**
     * toString() aims at summarizing pay description and adding it to the defining employee attributes to summarize into a single string variable.
     * 
     * @return String variable describing the employee, what was used to calc pay, and total pay.
     */
    public String toString(){
        String salarytxt = String.format("Hours: %,.2f, Hourly Rate: %,.2f, Salary: $%,.2f%n", hours, hrRate, getSalary());
        return super.toString()+salarytxt;
    }
    
    /**
     * getSalary() aims at calculating the pay of an Adjunct employee.
     * 
     * @return salary is a double variable describing an employee's pay
     */
    public double getSalary(){
        double salary = hours*hrRate;
        return salary;
    }
}