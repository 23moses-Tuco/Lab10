
/**
 * Employee class is a subclass of the Person superclass that describes a person further, using hire year and id number.
 * a person can exist and not be employed.
 *
 * @author Moses Mendez
 * @version v1.0
 * @since 12/06/2026
 */
public class Employee extends Person
{
    private int hireYear;
    private String idNum;
    
    /**
     * Employee() is a no-arg constructor setting the default ID num to 'onboarding'.'
     */
    public Employee(){
        super();
        hireYear = 0;
        idNum = "Onboarding";
    }
    
    /**
     * Employee(String, int, String) is an Employee object constructor aimed at describing an employee through name, hire year, and ID number.
     */
    public Employee(String inName, int inHireYear, String inIdNum){
        super(inName);
        hireYear = inHireYear;
        idNum = inIdNum;
    }
    
    /**
     * equals(Object o) evaluates whether or not the Employee object is equal to Object o.
     * 
     * @param  o is any object
     * 
     * @return  isEqual is a boolean type object stroing the result of our comparison.
     */
    public boolean equals(Object o){
    boolean isEqual = false;
    if (o != null && getClass()==o.getClass()){
        Employee copy = (Employee)o;
    if (idNum.equalsIgnoreCase(copy.idNum))
        isEqual = true;
    }
    return isEqual;
    }
    
    /**
     * getServiceYears() calculates service years as the positive difference between current year and hire year
     */
    public int getServiceYears(){
        return CURRENT_YEAR-hireYear;
    }
    
    /**
     * setHireYear(int) is a simple setter method aimed at changing hireYear to hireDate.
     */
    public void setHireYear(int hireDate){
        hireYear = hireDate;
    }
    
    /**
     * setIdNum(String) is a simple setter method aimed at changing idNum to inId.
     */
    public void setIdNum(String inId){
        idNum = inId;
    }
    
    /**
     * getHireYear() is a simple getter method that aims to retrieve hireYear.
     * 
     * @return hireYear is the int variable describing when an employee was hired.
     */
    public int getHireYear(){
        return hireYear;
    }
    
    /**
     * getIdNum() is a simple getter method that aims to retrieve Id num as a string
     * 
     * @return idNum is the String variable decribing an employee's ID number. 
     */
    public String getIdNum(){
        return idNum;
    }
    
    /**
     * toString() aims to summarize employee attributes into one formatted string.
     * 
     * @return formatted is a String variable formatting ID num, hire year, and years of service into one string.
     */
    public String toString(){
        String formatted = String.format("%sID Number: %s%nYear Hired: %d, Years of Service: %d%n",super.toString(), idNum, hireYear, getServiceYears());
        return formatted;   
    }
}