import java.util.Scanner;
public class StudentGradeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int subjects;
        int total = 0;
        System.out.print("enter number of subjects: ");
        subjects = sc.nextInt();
        for(int i = 1; i <= subjects; i++) {
            System.out.print("enter marks for subject " + i + ": ");
            int marks = sc.nextInt();
            total = total + marks;
        }
        double average = total / (double)subjects;
        char grade;
        if(average >= 90) {
            grade = 'A';
        }
        else if(average >= 75) {
            grade = 'B';
        }
        else if(average >= 60) {
            grade = 'C';
        }
        else if(average >= 40) {
            grade = 'D';
        }
        else {
            grade = 'F';
        }
        System.out.println("\n***** Result *****");
        System.out.println("total marks = " + total);
        System.out.println("average percentage = " + average + "%");
        System.out.println("grade = " + grade);
        sc.close();
    }
}