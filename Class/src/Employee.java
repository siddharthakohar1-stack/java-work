abstract class Employee {
    String Name;
    double Salary;

    Employee (String name, double salary){
        this.Name = Name;
        this.Salary = Salary;
    }

    //Abstract method
    public abstract void calculateBonous();
    public void displayDetailed(){
        System.out.println("Employee: " + Name);
        System.out.println("Salary: " + Salary);
    }

}
