package MentorLesson;

import java.util.Scanner;

public class task3 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        //Fuel Stop task3 ///
        int fuel = 20;

        while(true){


            System.out.println("Cari yanacaq seviyyenizi deyin" + fuel);
            System.out.println("Nece litr yanacag elave etmek isteyirsiz?");
            int addedFuel = input.nextInt();

            fuel += addedFuel;
            if (fuel >= 80) {
                System.out.println("Yanacaq hedefe catdi yola davam!");
                break;
            } else {
                System.out.println("Yanacaq azdi....go to next station dude");
            }

        }


    }
}
