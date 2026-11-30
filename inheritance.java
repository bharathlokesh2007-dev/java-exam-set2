 class inheritance {
    public int employeeid;
    public String empname;
    public double salary;
    void calculateSalary()
    {
        double salary;
    }
}
class developer extends inheritance
{
    @Override 
    void calculateSalary()
    {
        double bonus = salary * 10/100;
        System.out.println(employeeid);
        System.out.println(empname);
        System.out.println(salary);
        System.out.println(bonus);
    }
}
class main{
    public static void main(String[] args) {
        developer d = new developer();
        d.employeeid = 1;
        d.empname = "bharath";
        d.salary = 100000.00;
        d.calculateSalary();
    }
}