package Emp;

public class BasicDemo {
    public static void main(String[] args) {
        int age = 25;
        double salary = 45000.50;
        String name = "Harshad";
        boolean isEmployed = true;

        System.out.println("-------Employee Summary-------");
        System.out.println("Name:        "+ name);
        System.out.println("Age:         "+ age);
        System.out.println("Salary:      "+ salary);
        System.out.println("Employed:    "+ isEmployed);

        System.out.println();
        System.out.println("-------Employee Career status-------");

        if(age<25){
            System.out.println("Early-Career");
        }
        else if(age>=25 && age<=40)
        {
            System.out.println("Mid-Career");
        }
        else
        {
            System.out.println("Senior");
        }

        System.out.println();
        System.out.println("-------Print Even number-------");
        for(int i=1 ; i<=10;i++)
        {
            if(i%2==0)
            {
                System.out.println(i);
            }
        }

        System.out.println();
        System.out.println("-------CountDown to Liftoff-------");
        int count =5;
        while(count>=1)
        {
            System.out.println(count);
            count--;
        }
        System.out.println("Liftoff!");

    }
}
