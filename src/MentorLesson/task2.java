package MentorLesson;

import java.util.Scanner;

public class task2 {

    public static void main(String[] args) {

        ///Phone battery task2///
        Scanner input = new Scanner(System.in);
        int battery = 100;
        while (battery > 0) {
            System.out.println("Cari enerji: " + battery);
            battery -= 10;
        }

        System.out.println("Telefon haggi rehmetine qovusdu,zaretkaya tax-.");
    }


}



