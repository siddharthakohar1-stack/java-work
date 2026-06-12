//Siddhartha Kohar ID- 116234
public class CorporateTest {
    public static void main(String[] args) {
        //Before creating employees
        System.out.println("Employee Count: " + Employee.getEmployeeCount());

        //create three employee objects
        Employee emp1 = new Employee("Ram", "B.K", Department.IT);
        Employee emp2 = new Employee("Rajan", "Yadav", Department.HR);
        Employee emp3 = new Employee("Nitin", "Patel", Department.SALES);

        //After creating employees
        System.out.println("Employee Count: " + Employee.getEmployeeCount());



    }
}
