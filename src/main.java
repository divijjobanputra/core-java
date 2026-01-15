import java.sql.SQLOutput;
import java.util.Arrays;
import java.util.Scanner;

//OOP Concepts
//classes and objects
//class Pen
//{
//    String color;
//    String type;
//
//    public void write(){
//        System.out.println("Writing something...");
//    }
//
//    public void printColor(){
//        System.out.println(this.color);
//    }
//}

//class Student {
//    String name;
//    int age;

//polymorphism
//    public void printInfo(String name) {
//        System.out.println(name);
//    }
//
//    public void printInfo(int age) {
//        System.out.println(age);
//    }
//
//    public void printInfo(String name, int age) {
//        System.out.println(name + " " + age);
//    }
//}
//    public void printStudentInfo(){
//        System.out.println(this.name);
//        System.out.println(this.age);
//    }
//
//    //default constructor
////    Student(){
////        System.out.println("constructor called...");
////    }
//
//    //parameterized constructor
//    Student(String name, int age){
//        this.name = name;
//        this.age = age;
//    }
//
//    //copy constructor
//    Student(Student s1){
//        this.name = s1.name;
//        this.age = s1.age;
//    }
//
//    Student(){
//
//    }
//}

    //Inheritance
//class Shape{
//    public void area(){
//        System.out.println("displays area...");
//    }
//}
//
//class Triangle extends Shape{
//    public void area(int l, int h){
//        System.out.println(1/2*l*h);
//    }
//}
//
//class Circle extends Shape{
//    public void area(int r){
//        System.out.println((3.14)*r*r);
//    }
//}
//
//class EqualTriangle extends  Triangle{
//    public void area(int l, int h){
//        System.out.println(1/2*h*l);
//    }
//}

    //practice 1
//class CARRENTAL {
//
//    // Class members
//    int carId;
//    String carType;
//    float rent;
//
//    // Method to accept CarId and CarType
//    void getCar(int id, String type) {
//        carId = id;
//        carType = type;
//        rent = getRent(); // calculate rent based on type
//    }
//
//    // Method to return rent based on car type
//    float getRent() {
//        if (carType.equalsIgnoreCase("Small")) {
//            return 1000;
//        } else if (carType.equalsIgnoreCase("Van")) {
//            return 800;
//        } else if (carType.equalsIgnoreCase("SUV")) {
//            return 2500;
//        } else {
//            return 0; // invalid car type
//        }
//    }
//
//    // Method to display car details
//    void showCar() {
//        System.out.println("Car ID: " + carId);
//        System.out.println("Car Type: " + carType);
//        System.out.println("Rent: " + rent);
//    }
//}

    //practice 2
//class Supply{
//
//    int code;
//    String foodName;
//    String sticker;
//    String foodType;
//
//    void GetType() {
//        if (sticker.equalsIgnoreCase("Green")) {
//            foodType = "Vegetarian";
//        } else if (sticker.equalsIgnoreCase("Yellow")) {
//            foodType = "Contains Egg";
//        } else if (sticker.equalsIgnoreCase("Red")) {
//            foodType = "Non Vegetarian";
//        } else {
//            foodType = "Invalid Sticker";
//        }
//    }
//
//    // Input
//    void foodIn() {
//        Scanner sc = new Scanner(System.in);
//
//        System.out.print("Enter Code: ");
//        code = sc.nextInt();
//        sc.nextLine(); // consume newline
//
//        System.out.print("Enter Food Name: ");
//        foodName = sc.nextLine();
//
//        System.out.print("Enter Sticker (Green/Yellow/Red): ");
//        sticker = sc.nextLine();
//
//        GetType();
//    }
//
//    void foodOut(){
//        System.out.println(code);
//        System.out.println(foodName);
//        System.out.println(sticker);
//        System.out.println(foodType);
//    }
//}

    //practice 3
//    class Candidate{
//    int rNo;
//    String name;
//    float score;
//    String remarks;
//
//    void assignRem(){
//        if(score>=50){
//            remarks = "Selected";
//        } else if (score<50){
//            remarks = "Not Selected";
//        }else{
//            remarks = "invalid score entered";
//        }
//    }
//
//    void enter(){
//        Scanner sc = new Scanner(System.in);
//        rNo = sc.nextInt();
//        sc.nextLine();
//        name = sc.nextLine();
//        score = sc.nextFloat();
//        assignRem();
//    }
//
//    void display(){
//        System.out.println(rNo);
//        System.out.println(name);
//        System.out.println(score);
//        System.out.println(remarks);
//    }
//

    //practice 4
//class Tour{
//    String tCode;
//    int noOfAdults;
//    int noOfKids;
//    int kilometers;
//    float totalFare;
//    float fare;
//
//    Scanner sc = new Scanner(System.in);
//
//    Tour(){
//        tCode = "NULL";
//        noOfAdults = 0;
//        noOfKids = 0;
//        kilometers = 0;
//        totalFare = 0;
//    }
//
//    void assignFare(){
//        if(kilometers>=1000){
//            fare = 500;
//        } else if (kilometers<1000 && kilometers>=500) {
//            fare = 300;
//        }else if (kilometers<500 && kilometers>0){
//            fare = 200;
//        }
//        totalFare = (fare*noOfAdults)+((fare*noOfKids)/2);
//    }
//
//    void enterTour(){
//        tCode = sc.nextLine();
//        noOfAdults = sc.nextInt();
//        noOfKids = sc.nextInt();
//        kilometers = sc.nextInt();
//        assignFare();
//    }
//
//    void showTour(){
//        System.out.println(tCode);
//        System.out.println(noOfAdults);
//        System.out.println(noOfKids);
//        System.out.println(kilometers);
//        System.out.println(totalFare);
//    }
//}

    //practice 5
//class Garments{
//    String gCode;
//    String gType;
//    int gSize;
//    String gFabric;
//    float gPrice;
//    float price;
//
//    void assign(){
//        if(gType.equalsIgnoreCase("trouser")){
//            price = 1300;
//        } else if (gType.equalsIgnoreCase("shirt")) {
//            price = 1100;
//        }else {
//            price = 0;
//        }
//        if(gFabric.equalsIgnoreCase("cotton")){
//            gPrice = price;
//        }else {
//            gPrice = price - (price/10);
//        }
//    }
//
//    Garments(){
//        gCode = "Not Allowed";
//        gFabric = "Not Allowed";
//        gType = "Not Allowed";
//        gSize = 0;
//        gPrice = 0;
//    }
//
//    void input(Scanner sc){
//
//        gCode = sc.nextLine();
//        gType = sc.nextLine();
//        gSize = sc.nextInt();
//        sc.nextLine();
//        gFabric = sc.nextLine();
//        assign();
//    }
//
//    void display(){
//        System.out.println(gCode);
//        System.out.println(gFabric);
//        System.out.println(gType);
//        System.out.println(gPrice);
//        System.out.println(gSize);
//    }
//}


class Employee{
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    private int id;
    private String name;


}
public class main {
    public static void main(String[] args) {
        //print statement
//        System.out.println("Hello World");

        //variables
//        String name = "Divij";
//        int age = 27;
//        System.out.println("My Name is "+name);
//        System.out.println("My age is "+age);

        //primitive types
        //byte - 1
        //short - 2
        //int - 4
        //long - 8
        //float - 4
        //double - 8 []
        //char - 2 [a,b,c,d....]
        //boolean - 1 [true/false]

//        long phone = 8460862237L;
//        System.out.println("My phone number is "+phone);
//        boolean isAdult = true;

        //primitive type has fixed size...
        //non-primitive types

//        String name = "Divij";

        //Array
//        String[] subject = {"Maths","English","Science"};
//        System.out.println(subject[0]);
//
//        int[] marks = new int[3];
//        marks[0] = 99;
//        marks[1] = 85;
//        marks[2] = 70;
//        System.out.println(marks[0]);

        //2d array
//        int[][] finalMarks = new int[3][2];
//        finalMarks[0][0] = 97;
//        finalMarks[0][1] = 98;
//        finalMarks[1][0] = 58;
//        finalMarks[1][1] = 59;
//        finalMarks[2][0] = 69;
//        finalMarks[2][1] = 79;
//        System.out.println(finalMarks[0][1]);

//        String[][] fullName = {{"Divij","Jobanputra"}, {"Dev","Rajdev"}};
//        Arrays.deepToString(fullName);
//        System.out.println(fullName[0][0]);

        //casting

        //implicit
//        double price = 100.0;
//        double finalPrice = price + 18;
//        System.out.println(finalPrice);

        //explicit
//        int p = 100;
//        int finalp = p + (int)18.99;
//        System.out.println(finalp);

        //constants
//        final double PI = 3.14;

        //operators
        //arithmatic & assignment & unary
//
//        double a = 5;
//        double b = 10;
//        double sum = a+b;
//        double sub = a-b;
//        double mul = a*b;
//        double div = a/b;
//        double reminder = a%b;
//        System.out.println(sum);
//        System.out.println(sub);
//        System.out.println(mul);
//        System.out.println(div);
//        System.out.println(reminder);
//
//        System.out.println(a+=1);
//        System.out.println(a++); //changes to 7 but prints 6
//        System.out.println(++a); //changes to 8 and prints 8

        //Taking an input

//        Scanner sc =  new Scanner(System.in);
//        System.out.print("Enter a age: ");
//        int age = sc.nextInt();
//        System.out.println("Your age is "+age);
//        String name = sc.nextLine();
//        System.out.println(name);

        //Comparison Operators returns boolean
        //a == b
        //a != b
        //a < b
        //a <= b
        //a > b
        //a >= b

        //conditional statements
//        int a = 5;
//        int b = 6;
//        if(a>b){
//            System.out.println("A has larger value than B");
//        }
//        else{
//            System.out.println("B has larger value than A");
//        }

        //logical operators
        //&& ||
//        int a = 30;
//        int b = 40;
//        if(a<50 && b<40)
//            System.out.println("both values are less than 50");
//        else if (a<25 || b<35) {
//            System.out.println("One of the value is less than 35");
//        }
//        else
//            System.out.println("No conditions fullfilled");

        //switch statement
//        Scanner sc = new Scanner(System.in);
//        int day = sc.nextInt();
//        switch (day){
//            case 1:
//                System.out.println("Monday");
//                break;
//            case 2:
//                System.out.println("Tuesday");
//                break;
//            case 3:
//                System.out.println("Wednesday");
//                break;
//            case 4:
//                System.out.println("Thursday");
//                break;
//            case 5:
//                System.out.println("Friday");
//                break;
//            case 6:
//                System.out.println("Saturday");
//                break;
//            case 7:
//                System.out.println("Sunday");
//                break;
//            default:
//                System.out.println("Invalid value");

        //for-loop
//        for(int i=1;i<=10;i++){
//            System.out.println(i);
//        }

        //while-loop
//        int number = 5;
//        while(number>0){
//            System.out.println(number);
//            number--;
//        }

        //do-while loop
//        int num = 10;
//        do{
//            System.out.println(num);
//            num--;
//        }while(num>0);

        //exercise do-while
//        Scanner sc = new Scanner(System.in);
//        int number = 0;
//        do{
//            number = sc.nextInt();
//            System.out.print(number);
//        }while(number>0);

        //break & continue
//        int i = 0;
//        while(true)
//        {
//            if(i==3){
//                i++;
//                continue;
//            }
//            System.out.println(i);
//            i++;
//                    if(i>5){
//                        break;
//                    }
//        }

        //exception handling
//        try{
//            int[] marks = {99,90,80};
//            System.out.println(marks[5]);
//        }
//        catch(Exception exception){
//            //do something after catching exception
//            exception.printStackTrace();
//        }
//        System.out.println("Student name is Divij");

        //methods-functions
//        printHello();
//        printName("Divij");
//        printSum(5,6);
//    }
//    public static void printHello(){
//        System.out.println("Hello World");
//    }
//    public static void printSum(int num1, int num2){
//        int sum = num1+num2;
//        System.out.println(sum);
//    }
//    public static void printName(String name){
//        System.out.println(name);
//    }

        //mini-project 1 (ask user to guess generated random number from 1 to 100)
//        int min = 1;
//        int max = 100;
//        int generatedRandomNumber = (int) (Math.random() * (max - min + 1) + min);
//        System.out.println("***** Welcome to guessing game *****");
//        System.out.print("Enter your Name: ");
//        Scanner sc = new Scanner(System.in);
//        String name = sc.nextLine();
//        System.out.println("Welcome " + name);
//        System.out.println("Random number generated for you in range from 1 to 100... Guess correct number to win the game or quit by entering -1");
//        while (true) {
//            int guessedNumber = sc.nextInt();
//            if (guessedNumber == generatedRandomNumber)
//            {
//                System.out.println("CONGRATS! YOU GUESSED THE RIGHT NUMBER");
//                break;
//            } else if (guessedNumber>0 && guessedNumber<=100 && guessedNumber<generatedRandomNumber)
//            {
//                System.out.println("OOPS! YOUR GUESSED NUMBER IS TOO SMALL... GUESS A BIGGER NUMBER");
//            }
//            else if (guessedNumber>0 && guessedNumber<=100 && guessedNumber>generatedRandomNumber)
//            {
//                System.out.println("OOPS! YOUR GUESSED NUMBER IS TOO BIG... GUESS A SMALLER NUMBER");
//            }
//            else if (guessedNumber==-1)
//            {
//                System.out.println("YOU CHOSE TO QUIT TOO EARLY... NO PROBLEM, RANDOM NUMBER WAS: "+generatedRandomNumber);
//                break;
//            }
//            else{
//                System.out.println("Invalid value entered");
//            }
//        }

//        Pen pen1 = new Pen();
//        pen1.color = "Blue";
//        pen1.type = "Gel Pen";
//        pen1.write();
//
//        Pen pen2 = new Pen();
//        pen2.color = "Black";
//        pen2.type = "Ball";
//        pen2.printColor();

//        Student s1 = new Student();
//        s1.name = "Divij";
//        s1.age = 27;
//        s1.printInfo(s1.age);
//        s1.printInfo(s1.name);
//        s1.printInfo(s1.name, s1.age);

//        Student s2 = new Student(s1);
//        s2.printStudentInfo();

        //practice 1
//        CARRENTAL car = new CARRENTAL();
//        car.getCar(101, "SUV");
//        car.showCar();

        //practice 2
//        Supply sp = new Supply();
//        sp.foodIn();
//        sp.foodOut();
            //practice 3
//        Candidate can = new Candidate();
//        can.enter();
//        can.display();

//        Tour tour = new Tour();
//        tour.enterTour();
//        tour.showTour();
        //practice 5
//        Scanner sc = new Scanner(System.in);
//        Garments gr = new Garments();
//        gr.input(sc);
//        gr.display()
        Employee emp = new Employee();
        emp.setId(123);
        System.out.println(emp.getId());
        emp.setName("Divij");
        System.out.println(emp.getName());
    }
}
