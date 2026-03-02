import java.util.Scanner;

public class GradeCalculator {
    public static void main(String[] args){
        System.out.println("Student Grade Calculator");
        Scanner scanner = new Scanner(System.in);
        System.out.println("How many subjects:");
        int numSubjects = scanner.nextInt();
        if(numSubjects <= 0){
            System.out.println("Invalid number of subjects. Please enter a positive integer.");
            scanner.close();
            return;
        }
        int totalMarks = 0;
        for(int i = 1; i <= numSubjects; i++){

            System.out.println("Enter marks for subject " + i + ":(out of 100)");
            int marks = scanner.nextInt();
            while(marks<0 || marks>100){
                System.out.println("Invalid marks. Please enter marks between 0 and 100.");
                System.out.println("Enter marks for subject"+ i + ":(out of 100)");
                marks = scanner.nextInt();
            }
            totalMarks = totalMarks + marks;
        }
        System.out.println("Student Results:");
        System.out.println("Total marks obtained in all subjects: " + totalMarks);
        double AveragePercentage = (double) totalMarks / numSubjects;
        System.out.println("Average percentage: " + AveragePercentage );
        if(AveragePercentage >= 90){
            System.out.println("Your grade is: A+");
        }
        else if(AveragePercentage >= 80){
            System.out.println("Your grade is: B+");
        }
        else if(AveragePercentage >= 70){
            System.out.println("Your grade is: B");

        }
        else if(AveragePercentage >= 60){
            System.out.println("Your grade is: C+");
        }
        else if(AveragePercentage >= 50){
            System.out.println("Your grade is: C");
        }
        else if(AveragePercentage >= 40){
            System.out.println("Your grade is: D+");
        }
        else if(AveragePercentage >= 30){
            System.out.println("Your grade is: D");
        }
        else{
            System.out.println("Your grade is: E");
        }
        scanner.close();
        }
    }
