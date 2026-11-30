
public class getset {
   private int empid ;
   private String empname;
   private double salary;
   public int getEmpid() {
    return empid;
}
   public void setEmpid(int empid) {
    this.empid = empid;
   }
   public String getEmpname() {
    return empname;
   }
   public void setEmpname(String empname) {
    this.empname = empname;
   }
   public double getSalary() {
    return salary;
   }
   public void setSalary(double salary) {
    this.salary = salary;
   }
   public void displaydetails()
   {
    System.out.println("Employee ID: "+empid);
    System.out.println("Employee name: "+empname);
    System.out.println("Employee salary: "+salary);
   }
   
}
class main
{
    public static void main(String[] args) {
        getset g = new getset();
        g.setEmpid(1);
        g.setEmpname("bharath");
        g.setSalary(1000000.00);
        g.displaydetails();
    }
}
