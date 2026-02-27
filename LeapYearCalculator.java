import java.util.Scanner;

public class LeapYearCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int year;
        System.out.print("Enter a year");
        year = scanner.nextInt();
//        if (year % 4 == 0) {
//            if (year % 100 == 0){
//                if (year % 400 == 0) {
//                    System.out.printf("%d is a leap year", year);
//                } else {
//                    System.out.printf("%d is NOT a leap year", year);
//                }
//            } else {
//                System.out.printf("%d is a leap year", year);
//            }
//        } else {
//            System.out.printf("%d is NOT a leap year", year);
//        }
        boolean isLeapyear = false;
        boolean isDivisible4 = year % 4 == 0;
        if (isDivisible4) {
            boolean isDivisible100 = year % 100 == 0;
            if (isDivisible100) {
                boolean isDivisible400 = year % 400 == 0;
                if (isDivisible400) {
                    isLeapyear = true;
                }
            } else
                isLeapyear = true;
        }
        if(isLeapyear){
            System.out.printf("%d is a leap year", year);
        } else {
            System.out.printf("%d is NOT a leap year", year);
        }

    }
}
