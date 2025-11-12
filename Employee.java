public class Employee {
    String name;
    double salary;
    public  Employee(String name,double salary){
        this.name=name;
        this.salary=salary;
    }
    public void displayInfo(){
        System.out.println("le nom d'emloyee:"+name);
        System.out.println("le salaire est :"+salary);
        System.out.println("Le salaire annuel est : " + annualSalary());
    }
    public double annualSalary() {
        return salary * 12;
    }

    public static void main(String[] args){
        Employee employee=new Employee( "nouhayla", 10000);
        employee.displayInfo();
    }
}

