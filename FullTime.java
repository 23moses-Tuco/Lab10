
/**
 * Write a description of class FullTime here.
 *
 * @author Moses Mendez
 * @version v1.0
 * @since 12/06/2026
 */
public class FullTime extends Employee
{
    public double salary;
    
    /**
     * FullTime() is a no-arg constructor that aims to create a FullTime employee object with 0 salary.
     */
    public FullTime(){
        super();
        salary = 0;
    }
    
    /**
     * FullTime(String, int, String, double) is a FullTime employee constructor that aims to create a FullTime object using descriptive attributes of name, hire year, id number, salary.
     * 
     * @param  inName is a String variable describing employee name.
     * @param  inHireYear is an int variable describing year hired.
     * @param  inIdNum is a String variable describing employee ID number.
     * @param  inSalary is a double variable describing employee salary.
     */
    public FullTime(String inName, int inHireYear, String inIdNum, double inSalary){
        super(inName, inHireYear, inIdNum);
        salary = inSalary;
    }
    
    /**
     * toString() aims at summarizing pay description and adding it to the defining employee attributes to summarize into a single string variable.
     * 
     * @return String variable describing the employee and total pay.
     */
    public String toString(){
        return super.toString()+String.format("Salary: $%,.2f%n", salary);
    }
    
    /**
     * getSalary() is a simple getter method that retrieves the Salary of an employee.
     * 
     * @return salary is a double variable describing an employee's pay.
     */
    public double getSalary(){
        return salary;
    }
    
    /**
     * setSalary(double) is a simple setter method aimed at changing salary to inSalary.
     * 
     * @param inSalary is a double variable describing an employee's pay
     */
    public void setSalary(double inSalary){
        salary = inSalary;
    }
}