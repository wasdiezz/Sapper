import java.util.Random;
import java.util.Scanner;

public class Main {
    enum Cell {
        INITIAL('□'),
        FLAG('⚑'),
        MINES('x'),
        EMPTY('O'),
        FATAL('G');

        char value;

        Cell(char value) {
            this.value = value;
        }
    }


//    enum Status{
//        LOOSE("ты проебал. у тебя ничего не получилось, как всегда"),
//        WIN("тебе повезло"),
//        NOT_ENDED("")
//        ;
//
//        String value;
//        Status(String value) {
//            this.value = value;
//        }
//    }


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        Cell[][] userField, deFactoField;
        boolean win = false;
        boolean loose = false;

//        Status status = Status.NOT_ENDED;

        int counterFlag, counterMines, fieldsize;
        counterMines = 10;
        counterFlag = 10;

        System.out.print("Введите размер поля (не меньшее 9): ");

        fieldsize = scanner.nextInt();

        while (fieldsize < 9) {
            fieldsize = scanner.nextInt();
        }

        userField = new Cell[fieldsize][fieldsize];
        deFactoField = new Cell[fieldsize][fieldsize];

        counterFlag = counterMines = fieldsize;

        for (int i = 0; i < fieldsize; i++) {
            for (int j = 0; j < fieldsize; j++) {
                userField[i][j] = Cell.INITIAL;
                deFactoField[i][j] = Cell.EMPTY;
            }
        }
        System.out.flush();
//
        for (int i = 0; i < counterMines; i++) {
            int iMines, jMines;

            do {
                iMines = random.nextInt(0, fieldsize);
                jMines = random.nextInt(0, fieldsize);
            } while (deFactoField[iMines][jMines] != Cell.EMPTY);
            deFactoField[iMines][jMines] = Cell.MINES;
        }

//        while (status == Status.NOT_ENDED) {
//            System.out.println("поле сапера бля");
//            for (int i = 0; i < fieldsize; i++) {
//                for (int j = 0; j < fieldsize; j++) {
//                    System.out.print(userField[i][j].value + " ");
//                }
//                System.out.println();
//            }
//        }

        System.out.println("Поле сапера" + "\n");
        for (int i = 0; i < fieldsize; i++) {
            for (int j = 0; j < fieldsize; j++) {
                System.out.print(userField[i][j].value + " ");
            }
            System.out.println();
        }

        int counter = 0;
        while (!loose && !win) {
            counter++;

            int iStep = random.nextInt(0, fieldsize);
            int jStep = random.nextInt(0, fieldsize);
            int y = iStep + 1;
            int x = jStep + 1;
            System.out.print("ваш ход был " + y + " и " + x + "\n");

            if (deFactoField[iStep][jStep] != Cell.MINES) {
                System.out.println("Ход №" + counter);
                if (deFactoField[iStep+1][jStep] == Cell.MINES) {

                }
                userField[iStep][jStep] = Cell.EMPTY;
                for (int i = 0; i < fieldsize; i++) {
                    for (int j = 0; j < fieldsize; j++) {

                        System.out.print(userField[i][j].value + " ");
                    }
                    System.out.println();
                }

            }
            if (deFactoField[iStep][jStep] == Cell.MINES) {
                userField[iStep][jStep] = Cell.FATAL;
                for (int i = 0; i < fieldsize; i++) {
                    for (int j = 0; j < fieldsize; j++) {
                        System.out.print(userField[i][j].value + " ");
                    }
                    System.out.println();
                }
                loose = true;

                System.out.println("Вот все поле: ");
                for (int i = 0; i < fieldsize; i++) {
                    for (int j = 0; j < fieldsize; j++) {
                        System.out.print(deFactoField[i][j].value + " ");
                    }
                    System.out.println();
                }
            }
        }
    }
}