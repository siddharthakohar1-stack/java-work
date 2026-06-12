//Siddhartha Kohar ID-116234

public class Employee {
    //Creating instance Variables
    private String FirstName;
    private String LastName;
    private Department dept;

    //Introducing Static Variable to count employees
    private static int employeeCount = 0;

    //Creating Constructor
    public Employee(String FirstName, String LastName, Department dept) {
        this.FirstName = FirstName;
        this.LastName = LastName;
        this.dept = dept;

        //Increases employee count whenever an object is created
        employeeCount++;
    }
    //Static method
    public static int getEmployeeCount() { return employeeCount; }
}
