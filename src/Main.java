import java.util.Random;
import java.util.Scanner;

public class Main {
    enum Cell {
        INITIAL('□'),
        FLAG('⚑'),
        MINES('x'),
        EMPTY('O'),
        FATAL('G'),
        NEARMINES1('1'),
        NEARMINES2('2'),
        NEARMINES3('3'),
        NEARMINES4('4'),
        NEARMINES5('5'),
        NEARMINES6('6'),
        NEARMINES7('7'),
        NEARMINES8('8'),
        NEARMINES9('9');

        char value;

        Cell(char value) {
            this.value = value;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        Cell[][] userField, deFactoField;
        boolean win = false;
        boolean loose = false;

        int counterFlag, counterMines, fieldsize, nearMines;
        counterMines = 10;
        counterFlag = 10;

        System.out.print("Введите размер поля (не меньшее 9): ");

        fieldsize = scanner.nextInt();

        while (fieldsize < 9) {
            fieldsize = scanner.nextInt();
        }

        userField = new Cell[fieldsize+1][fieldsize+1];
        deFactoField = new Cell[fieldsize+1][fieldsize+1];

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

        int squareLeft = fieldsize * fieldsize;
        System.out.println("Поле сапера" + "\n");
        for (int i = 0; i < fieldsize; i++) {
            for (int j = 0; j < fieldsize; j++) {
                System.out.print(userField[i][j].value + " ");
            }
            System.out.println();
        }
        int hod = 0;
        while (!loose && !win) {
            squareLeft--;
            hod++;

            int iStep = random.nextInt(0, fieldsize);
            int jStep = random.nextInt(0, fieldsize);
            int y = iStep + 1;
            int x = jStep + 1;
            System.out.print("вы выбрали " + y + " и " + x + "\n");

            if(squareLeft <= 10) {
                System.out.println("Ход №" + hod);
                System.out.println("тебе повезло");
                for (int i = 0; i < fieldsize; i++) {
                    for (int j = 0; j < fieldsize; j++) {
                        System.out.print(userField[i][j].value + " ");
                    }
                    System.out.println();
                }
                win = true;
            }

            if (deFactoField[iStep][jStep] != Cell.MINES) {
                int amonggMines=0;

                if (iStep - 1 <= 0 && jStep - 1 <= 0) { //если 0 0
                    if (deFactoField[iStep][jStep + 1] == Cell.MINES) amonggMines++;
                    if (deFactoField[iStep + 1][jStep] == Cell.MINES) amonggMines++;
                    if (deFactoField[iStep + 1][jStep + 1] == Cell.MINES) amonggMines++;
                } else if (iStep + 1 > fieldsize && jStep + 1 > fieldsize) {     //если макс макс
                    if (deFactoField[iStep][jStep - 1] == Cell.MINES) amonggMines++;
                    if (deFactoField[iStep - 1][jStep] == Cell.MINES) amonggMines++;
                    if (deFactoField[iStep - 1][jStep - 1] == Cell.MINES) amonggMines++;
                } else if (iStep + 1 > fieldsize && jStep + 1 <= fieldsize && jStep - 1 >= 0) { // если y больше, а х идеален
                    if (deFactoField[iStep - 1][jStep] == Cell.MINES) amonggMines++;
                    if (deFactoField[iStep][jStep + 1] == Cell.MINES) amonggMines++;
                    if (deFactoField[iStep][jStep - 1] == Cell.MINES) amonggMines++;
                    if (deFactoField[iStep - 1][jStep + 1] == Cell.MINES) amonggMines++;
                    if (deFactoField[iStep - 1][jStep - 1] == Cell.MINES) amonggMines++;
                } else if (iStep + 1 <= fieldsize && iStep - 1 >= 0 && jStep + 1 > fieldsize) { //если y идеал, а x больше
                    if (deFactoField[iStep - 1][jStep] == Cell.MINES) amonggMines++;
                    if (deFactoField[iStep][jStep - 1] == Cell.MINES) amonggMines++;
                    if (deFactoField[iStep + 1][jStep] == Cell.MINES) amonggMines++;
                    if (deFactoField[iStep + 1][jStep - 1] == Cell.MINES) amonggMines++;
                    if (deFactoField[iStep - 1][jStep - 1] == Cell.MINES) amonggMines++;
                } else if (iStep + 1 <= fieldsize && iStep - 1 >= 0 && jStep - 1 < 0) { //если y идеал, а х меньше
                    if (deFactoField[iStep - 1][jStep] == Cell.MINES) amonggMines++;
                    if (deFactoField[iStep][jStep + 1] == Cell.MINES) amonggMines++;
                    if (deFactoField[iStep + 1][jStep] == Cell.MINES) amonggMines++;
                    if (deFactoField[iStep + 1][jStep + 1] == Cell.MINES) amonggMines++;
                    if (deFactoField[iStep - 1][jStep + 1] == Cell.MINES) amonggMines++;
                } else if (iStep - 1 < 0 && jStep - 1 >= 0 && jStep + 1 <= fieldsize) { // если y меньше, а х идеал
                    if (deFactoField[iStep][jStep + 1] == Cell.MINES) amonggMines++;
                    if (deFactoField[iStep + 1][jStep] == Cell.MINES) amonggMines++;
                    if (deFactoField[iStep + 1][jStep + 1] == Cell.MINES) amonggMines++;
                    if (deFactoField[iStep + 1][jStep - 1] == Cell.MINES) amonggMines++;
                } else {
                    if (deFactoField[iStep - 1][jStep] == Cell.MINES) amonggMines++;
                    if (deFactoField[iStep][jStep + 1] == Cell.MINES) amonggMines++;
                    if (deFactoField[iStep][jStep - 1] == Cell.MINES) amonggMines++;
                    if (deFactoField[iStep + 1][jStep] == Cell.MINES) amonggMines++;
                    if (deFactoField[iStep + 1][jStep + 1] == Cell.MINES) amonggMines++;
                    if (deFactoField[iStep + 1][jStep - 1] == Cell.MINES) amonggMines++;
                    if (deFactoField[iStep - 1][jStep + 1] == Cell.MINES) amonggMines++;
                    if (deFactoField[iStep - 1][jStep - 1] == Cell.MINES) amonggMines++;
                }

                switch (amonggMines) {
                    case 0:
                        userField[iStep][jStep] = Cell.EMPTY;
                        break;
                    case 1:
                        userField[iStep][jStep] = Cell.NEARMINES1;
                        break;
                    case 2:
                        userField[iStep][jStep] = Cell.NEARMINES2;
                        break;
                    case 3:
                        userField[iStep][jStep] = Cell.NEARMINES3;
                        break;
                    case 4:
                        userField[iStep][jStep] = Cell.NEARMINES4;
                        break;
                    case 5:
                        userField[iStep][jStep] = Cell.NEARMINES5;
                        break;
                    case 6:
                        userField[iStep][jStep] = Cell.NEARMINES6;
                        break;
                    case 7:
                        userField[iStep][jStep] = Cell.NEARMINES7;
                        break;
                    case 8:
                        userField[iStep][jStep] = Cell.NEARMINES8;
                        break;
                    case 9:
                        userField[iStep][jStep] = Cell.NEARMINES9;
                        break;

                    default:
                        System.out.println("шо");
                }

                System.out.println(amonggMines);


                System.out.println("Ход №" + hod);
                for (int i = 0; i < fieldsize; i++) {
                    for (int j = 0; j < fieldsize; j++) {

                        System.out.print(userField[i][j].value + " ");
                    }
                    System.out.println();
                }

            }
            if (deFactoField[iStep][jStep] == Cell.MINES) {
                System.out.println("Ход №" + hod);
                System.out.println("проигрыш");
                userField[iStep][jStep] = Cell.FATAL;
                for (int i = 0; i < fieldsize; i++) {
                    for (int j = 0; j < fieldsize; j++) {
                        System.out.print(userField[i][j].value + " ");
                    }
                    System.out.println();
                }

                System.out.println("Вот где были мины: ");
                for (int i = 0; i < fieldsize; i++) {
                    for (int j = 0; j < fieldsize; j++) {
                        System.out.print(deFactoField[i][j].value + " ");
                    }
                    System.out.println();
                }
                loose = true;
            }
        }
    }
}