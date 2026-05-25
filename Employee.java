public class Employee {
    float salary = 40000;
}
class Programmer extends Employee{
    int bonus = 10000;
}
 class Main{
    public static void main(String [] args){
        Programmer p = new Programmer();
        System.out.println("salary of Programmer:" +p.salary);
        System.out.println("bonus of Programmer:" +p.bonus);
    }
}