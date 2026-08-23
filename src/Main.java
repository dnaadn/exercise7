//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //Account:
            System.out.println("============Account============");
            System.out.println();


        Account account1= new Account("12345","Dana");
        Account account2=new Account("2384","Nour",8000);
        Account account3=new Account("1245","lama",10000);
        Account account4=new Account("320","monera",9000);
        Account account5=new Account("444","Lena",7000);


        System.out.println(account1);
        System.out.println(account2);
        System.out.println(account3);
        System.out.println(account4);
        System.out.println(account5);
        System.out.println(account2.getName()+"'s account balance = "+ account2.getBalance());
        System.out.println(account3.debit(30000));
        System.out.println(account2.debit(5000));
        account4.transferTo(account5, 500);
        System.out.println(account4.getName()+"'s account balance = "+account4.getBalance());
        System.out.println(account5.getName()+"'s account balance = "+account5.getBalance());










            // Employee

        System.out.println("============Employee============");
        System.out.println();

        Employee emp1=new Employee("234","Nour",15000);
        Employee emp2=new Employee("123","Maha",20000);
        Employee emp3=new Employee("333","Nouf",4500);
        Employee emp4=new Employee("237","Lana",4000);
        Employee emp5=new Employee("111","Lina",23000);

        System.out.println(emp1);
        System.out.println("Salary of "+ emp1.getName()+" is " +emp1.getSalary());
        System.out.println(emp1.getAnnualSalary());
        System.out.println(emp1.raisedSalary(10));

        System.out.println(emp2);
        System.out.println(emp2.getAnnualSalary());
        System.out.println(emp2.raisedSalary(5));

        System.out.println(emp3);
        System.out.println(emp3.getAnnualSalary());
        System.out.println(emp3.raisedSalary(20));

        System.out.println(emp4);
        System.out.println(emp4.raisedSalary(50));
        System.out.println(emp4.getAnnualSalary());

        System.out.println(emp5);
        System.out.println(emp5.getAnnualSalary());
        System.out.println(emp5.raisedSalary(9));

















    }
}