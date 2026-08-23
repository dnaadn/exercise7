public class Employee {
    private String id;
    private String name;
    private int salary;


    public Employee(){

    }
    public Employee(String id, String name, int salary){
        this.id=id;
        this.name=name;
        this.salary=salary;
    }

    public String getId(){
        return id;
    }

    public String getName(){
        return name;
    }


    public int getSalary(){
        return salary;
    }

    public int getAnnualSalary(){
        return this.salary*12;
    }
    public int raisedSalary(int percent){
        this.salary= this.salary + (this.salary * percent/100);
        return this.salary;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", salary=" + salary +
                '}';
    }
}
