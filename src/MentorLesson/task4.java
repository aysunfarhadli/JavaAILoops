package MentorLesson;

import java.util.Scanner;

public class task4 {
    public static void main(String[] args) {

        //Ordeser Confirmation task4///
        Scanner scanner = new Scanner(System.in);
        boolean isConfirmed = false;

        do {
            System.out.println("Sifarishinizi sson defe nezerden kecirin.... umumi mebleg: 85 AZN");
            System.out.print("Sifarishinizi tesdigleyirsiz? (yes/no): ");

            String cavab = scanner.nextLine();

            if (cavab.equalsIgnoreCase("yes")) {
                isConfirmed = true;
                System.out.println(" Sifariş Tesdiglendi!!!kargonu gozle");
            } else {
                System.out.println("Sifariş təsdiqlənmedi..yeniden cehd edin!!!");
            }

        } while (isConfirmed!=true);

        scanner.close();
    }

}

