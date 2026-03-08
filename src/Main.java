import static java.lang.System.out;

public class Main {
    public static void main(String[] args){


        //задание 1


        var dog = 8.0;
        out.println("dog weigth = " + dog + " kg");
        var cat = 3.6;
        out.println("cat weight = " + cat + " kg");
        var paper = 47646746;

        //задание 2


        out.println("quantity of paper = " + paper + " sheets");
        dog = dog + 4;
        out.println("now dog weight = " + dog + " kg");
        cat = cat + 4;
        out.println("now cat weight = " + cat + " kg");
        paper = paper + 4;
        out.println("now quantity of paper = " + paper + " sheets");


//задание 3


        dog = dog - 3.5;
        out.println("now dog weight = " + dog + " kg");
        cat = cat - 1.6;
        out.println("now cat weight = " + cat + " kg");

        paper = paper - 7639;
        out.println("now quantity of paper = " + paper + " sheets");


        // задание 4


        var friend = 19;
        out.println("friend = " + friend);
        friend = friend + 2;
        out.println("friend now = " + friend);
        friend = friend / 7;
        out.println("friend = " + friend);


//задание 5

        var frog = 3.5;
        out.println("frog population in 2024 = " + frog + "%");
        frog = frog * 10;
        out.println("frog population in 2025 = " + frog + "%");
        frog = frog / 3.5;
        out.println("frog population at the end of 2025 = " + frog + "%");
        frog = frog + 4;
        out.println("frog population in 2026 = " + frog + "%");

// task 6

        var boxer1 = 78.2;
        System.out.println("the weight of the first fighter = " + boxer1 + " kg");

        var boxer2 = 82.7;
        System.out.println("the weight of the second fighter = " + boxer2 + " kg");

        var weightBoxers = boxer1 + boxer2;
        System.out.println("total weight of boxers = " + weightBoxers + " kg");

        var weightDifference = boxer2 - boxer1;

        System.out.println("the weight difference of the boxers = " + weightDifference + " kg");

// task 7

        var remains = boxer2 % boxer1;
        System.out.println("the remains = " + remains + " kg");

        var totalHours = 640;
        var onePeople = 8;

        var peoples = totalHours / onePeople;

        System.out.println("total employees in the company = " + peoples + " peoples");



        peoples = peoples + 94;
        System.out.println("the company now employs " + peoples + " peoples");
        totalHours = onePeople * peoples;
        System.out.println("if the company employs  " + peoples + " peoples" + " then only " +  totalHours + " hours of work can be divided among employees");
    }




}