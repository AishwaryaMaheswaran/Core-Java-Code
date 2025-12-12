package COREJAVA;
abstract class Employee1 {
    abstract double salary();
}

class Staff extends Employee {
    double basic = 20000;
    double salary() { return basic; }
}

class Manager extends Staff {
    double salary() 
    {
    	return super.salary() + 5000;
    	}
}
public abstract class Employee {

	public static void main(String[] args) {

        Manager m = new Manager();
        System.out.println("Salary = " + m.salary());
    }


	}


