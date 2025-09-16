import java.util.Scanner;

public class Main { //made class Main for the main method

    public static void main(String[] args) {

        Scanner s = new Scanner(System.in); // scanner for user input

        // modified object creation for new constructor
        Student std1= new Student("James", (short) 20, "77 jameson st");

        //GPA assignment section
        System.out.println("please input " + std1.getName() + "' GPA: ");
        double userGPA = s.nextDouble(); // receive user input for GPA
        while (userGPA > 4.0 || userGPA < 0){ // checks whether the GPA is a valid form
            System.out.println("improper GPA inputted, please try again.");
            userGPA = s.nextDouble();
        }
        std1.setGPA(userGPA); //sets GPA to user's assignment
        System.out.printf(std1.getName() + "' GPA is %.2f", std1.getGPA()); //prints GPA out with 2 decimal places
        System.out.println();

        System.out.println(std1); //prints out student object via toString


    }
}
