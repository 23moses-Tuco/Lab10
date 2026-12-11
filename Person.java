
/**
 * Person class aims to describe the most general object person by name and our currrent year.
 *
 * @author Moses Mendez
 * @version v1.0
 * @since 12/06/2026
 */
public class Person
{
    private String name;
    final static int CURRENT_YEAR=2026;
    
    /**
     * Constructor Person() is a no-arg constructor that initializes name to "no name yet".
     */
    public Person(){
        name = "No name yet";
    }
    
    /**
     * Person(String inName) is a constructor method of the objects 'Person' which describes the new person based on their name.
     * 
     * @param inName is a String that describes the name variable of the Person object.
     */
    public Person(String inName){
        name = inName;
    }
    
    /**
     * setName(String inName) is a simple setter methods that edits the name variable as desired.
     * 
     * @param inName is a String variable that becomes the new name
     */
    public void setName(String inName){
        name = inName;
    }
    
    /**
     * getName() is a simple getter method that returns name of the person.
     * 
     * @return name is a String describing the name of the person.
     */
    public String getName(){
        return name;
    }
    
    /**
     * toString() aims to summarize name to a String variable
     * 
     * @return formatted is a String variable describing formatted as desired.
     */
    public String toString(){
        String formatted = String.format("%nName: %s%n",name);
        return formatted;
    }
}