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



    static Cell[][] placeMinesOnField(int counterMines, Random random, int fieldSize, Cell[][] realField) {
        for (int i = 0; i < counterMines; counterMines--) {
            int iMines, jMines;

            do {
                iMines = random.nextInt(0, fieldSize);
                jMines = random.nextInt(0, fieldSize);
            } while (realField[iMines][jMines] != Cell.EMPTY);
            realField[iMines][jMines] = Cell.MINES;
        }
        return realField;
    }

    static int checkNearMines(Cell[][] realField, int iStep, int jStep, Cell[][] userField, int fieldSize) {
        int amonggMines = 0;
        if (realField[iStep][jStep] != Cell.MINES) {

            if (iStep - 1 <= 0 && jStep - 1 <= 0) { //если 0 0
                if (realField[iStep][jStep + 1] == Cell.MINES) amonggMines++;
                if (realField[iStep + 1][jStep] == Cell.MINES) amonggMines++;
                if (realField[iStep + 1][jStep + 1] == Cell.MINES) amonggMines++;
            } else if (iStep + 1 > fieldSize && jStep + 1 > fieldSize) {     //если макс макс
                if (realField[iStep][jStep - 1] == Cell.MINES) amonggMines++;
                if (realField[iStep - 1][jStep] == Cell.MINES) amonggMines++;
                if (realField[iStep - 1][jStep - 1] == Cell.MINES) amonggMines++;
            } else if (iStep + 1 > fieldSize && jStep + 1 <= fieldSize && jStep - 1 >= 0) { // если y больше, а х идеален
                if (realField[iStep - 1][jStep] == Cell.MINES) amonggMines++;
                if (realField[iStep][jStep + 1] == Cell.MINES) amonggMines++;
                if (realField[iStep][jStep - 1] == Cell.MINES) amonggMines++;
                if (realField[iStep - 1][jStep + 1] == Cell.MINES) amonggMines++;
                if (realField[iStep - 1][jStep - 1] == Cell.MINES) amonggMines++;
            } else if (iStep + 1 <= fieldSize && iStep - 1 >= 0 && jStep + 1 > fieldSize) { //если y идеал, а x больше
                if (realField[iStep - 1][jStep] == Cell.MINES) amonggMines++;
                if (realField[iStep][jStep - 1] == Cell.MINES) amonggMines++;
                if (realField[iStep + 1][jStep] == Cell.MINES) amonggMines++;
                if (realField[iStep + 1][jStep - 1] == Cell.MINES) amonggMines++;
                if (realField[iStep - 1][jStep - 1] == Cell.MINES) amonggMines++;
            } else if (iStep + 1 <= fieldSize && iStep - 1 >= 0 && jStep - 1 < 0) { //если y идеал, а х меньше
                if (realField[iStep - 1][jStep] == Cell.MINES) amonggMines++;
                if (realField[iStep][jStep + 1] == Cell.MINES) amonggMines++;
                if (realField[iStep + 1][jStep] == Cell.MINES) amonggMines++;
                if (realField[iStep + 1][jStep + 1] == Cell.MINES) amonggMines++;
                if (realField[iStep - 1][jStep + 1] == Cell.MINES) amonggMines++;
            } else if (iStep - 1 < 0 && jStep - 1 >= 0 && jStep + 1 <= fieldSize) { // если y меньше, а х идеал
                if (realField[iStep][jStep + 1] == Cell.MINES) amonggMines++;
                if (realField[iStep + 1][jStep] == Cell.MINES) amonggMines++;
                if (realField[iStep + 1][jStep + 1] == Cell.MINES) amonggMines++;
                if (realField[iStep + 1][jStep - 1] == Cell.MINES) amonggMines++;
            } else {
                if (realField[iStep - 1][jStep] == Cell.MINES) amonggMines++;
                if (realField[iStep][jStep + 1] == Cell.MINES) amonggMines++;
                if (realField[iStep][jStep - 1] == Cell.MINES) amonggMines++;
                if (realField[iStep + 1][jStep] == Cell.MINES) amonggMines++;
                if (realField[iStep + 1][jStep + 1] == Cell.MINES) amonggMines++;
                if (realField[iStep + 1][jStep - 1] == Cell.MINES) amonggMines++;
                if (realField[iStep - 1][jStep + 1] == Cell.MINES) amonggMines++;
                if (realField[iStep - 1][jStep - 1] == Cell.MINES) amonggMines++;
            }
        }
        return amonggMines;
    }

    static void printField(Cell[][] field, int fieldSize) {
        for (int i = 0; i < fieldSize; i++) {
            for (int j = 0; j < fieldSize; j++) {
                System.out.print(field[i][j].value + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        Cell[][] userField, realField;
        boolean win = false;
        boolean loose = false;

        int counterFlag, counterMines, fieldSize;
        counterMines = 10;
        counterFlag = 10;

        System.out.print("Введите размер поля (не меньшее 9): ");

        fieldSize = scanner.nextInt();

        while (fieldSize < 9) {
            fieldSize = scanner.nextInt();
        }

        userField = new Cell[fieldSize+1][fieldSize+1];
        realField = new Cell[fieldSize+1][fieldSize+1];

        counterFlag = counterMines;

        for (int i = 0; i < fieldSize; i++) {
            for (int j = 0; j < fieldSize; j++) {
                userField[i][j] = Cell.INITIAL;
                realField[i][j] = Cell.EMPTY;
            }
        }
        System.out.flush();
//

        realField = placeMinesOnField(counterMines, random, fieldSize, realField);

        int squareLeft = fieldSize * fieldSize;
        System.out.println("Поле сапера" + "\n");
        printField(userField, fieldSize);

        int hod = 0;
        int iStep = 0;
        int jStep = 0;
        while (!loose && !win) {

            hod++;

            iStep = random.nextInt(1, fieldSize);
            jStep = random.nextInt(1, fieldSize);
            int y = iStep + 1;
            int x = jStep + 1;
            System.out.print("вы выбрали " + y + " и " + x + "\n");

            if (squareLeft <= 10) {
                System.out.println("Ход №" + hod);
                System.out.println("тебе повезло");
                printField(userField, fieldSize);
                win = true;
            }

            int amonggMines = checkNearMines(realField, iStep, jStep, userField, fieldSize);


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
            printField(userField, fieldSize);

            if (realField[iStep][jStep] == Cell.MINES) {
                System.out.println("Ход №" + hod);
                System.out.println("проигрыш");
                userField[iStep][jStep] = Cell.FATAL;
                printField(userField, fieldSize);

                System.out.println("Вот где были мины: ");
                printField(realField, fieldSize);
                loose = true;
            }

        }

    }
}
