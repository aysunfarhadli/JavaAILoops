package MentorLesson;

import java.util.Scanner;

public class task1 {

    public static void main(String[] args) {

///Book Shelves task1///

        Scanner input = new Scanner(System.in);
        System.out.print("Refe qoyulacag kitab sayi: ");
        int bookCount = input.nextInt();

        for (int i = 1; i <= bookCount; i++) {
            System.out.println("Kitab - > " + i + ": Refe qoyuldu ve nomrelendi");
        }

        System.out.println("butun" + bookCount + " kitablar refe yerlesdirildi.");
        input.close();

    }
}
