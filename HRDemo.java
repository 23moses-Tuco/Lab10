
/**
 * HRDemo aims to test out inheritance in java through the creation of several employee objects.
 *
 * @author Moses Mendez
 * @version v1.0
 * @since 12/06/2026
 */
public class HRDemo
{
    public static void main(String[] args){
        FullTime fred = new FullTime("Flintstone, Fred", 2013, "BR-1", 75000.1234);
        Adjunct barney = new Adjunct("Rubble, Barney", 2014, "BR-2", 320, 60.55);
        
        FullTime wilma = new FullTime();
        wilma.setName("Flintstone, Wilma");
        wilma.setIdNum("BR-3");
        wilma.setHireYear(2016);
        wilma.setSalary(78123.2468);
        
        Employee betty = new Employee("Rubble, Betty", 2020, "BR-4");
        FullTime wilma2 = new FullTime("Slate, Wilma", 2016, "BR-3", 78123.2488);
        Person[] staff = {fred, barney, wilma, betty, wilma2};
        for(int i=0; i<staff.length; i++){
            System.out.printf("%nEmployee%d", i+1);
            System.out.print(staff[i]);
        }
        boolean result = wilma.equals(wilma2);
        if(result){
            System.out.printf("%nwilma and wilma2 are the same person: %b%n", result);
            wilma.setName(wilma2.getName());
            Person[] staff2 = {fred, barney, wilma, betty};
            for(int i=0; i<staff2.length; i++){
            System.out.printf("%nEmployee%d", i+1);
            System.out.print(staff2[i]);
            }
        }
    }
}