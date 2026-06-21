import java.util.Random;
import java.util.Scanner;

public class Main {

    static void outputBoard(String[][] board) {
        String leftBlock = " | ";
        String rightBlock = " |";
        String wall = " + —— + —— + —— + —— + —— + ";

        for (String[] row : board) {
            System.out.println(wall);
            for (String cell : row) {
                System.out.print(leftBlock);
                System.out.print(cell);
            }
            System.out.println(rightBlock);
        }
        System.out.println(wall);
    }

    public static void main(String[] args) {
        Random random = new Random();
        int sizeBoard = 5;
        int size = sizeBoard;

        int n = random.nextInt(size) + 1;
        Person person = new Person(n, size);

        int step = 0;
        int countMonster = sizeBoard * sizeBoard - sizeBoard - 1;

        String[][] board = new String[sizeBoard][sizeBoard];

        for (int y = 0; y < sizeBoard; y++) {
            for (int x = 0; x < sizeBoard; x++) {
                board[y][x] = "  ";
            }
        }

        int castleX = 1 + random.nextInt(sizeBoard);
        int castleY = 1;

        String castle = "\uD83C\uDFF0";

        System.out.println("Привет! Ты готов начать играть в игру? (Напиши: ДА или НЕТ)");

        Scanner sc = new Scanner(System.in);

        String answer = sc.nextLine();

        switch (answer) {
            case "ДА":
                System.out.println("Начинаем играть");
                break;
            case "НЕТ":
                System.out.println("Жаль, приходи еще!");
                return;
            default:
                System.out.println("Данные введены некорректно");
                return;
        }

        System.out.println("Выбери сложность игры (от 1 до 5):");
        int difficultGame = sc.nextInt();

        board[castleY - 1][castleX - 1] = castle;
        board[person.getY() - 1][person.getX() - 1] = person.getImage();

        Monster[] monsters = new Monster[countMonster];

        int count = 0;

        while (count < countMonster) {

            Monster test;

            int type = random.nextInt(3);

            if (type == 0) {
                test = new Monster(sizeBoard);
            } else if (type == 1) {
                test = new BigMonster(sizeBoard);
            } else {
                test = new SmallMonster(sizeBoard);
            }

            if (board[test.getY() - 1][test.getX() - 1].equals("  ")) {
                board[test.getY() - 1][test.getX() - 1] = test.getImage();
                monsters[count] = test;
                count++;
            }
        }

        while (true) {

            for (int y = 0; y < sizeBoard; y++) {
                for (int x = 0; x < sizeBoard; x++) {
                    board[y][x] = "  ";
                }
            }

            board[castleY - 1][castleX - 1] = castle;
            board[person.getY() - 1][person.getX() - 1] = person.getImage();

            for (Monster monster : monsters) {

                if (monster == null) {
                    continue;
                }

                if (board[monster.getY() - 1][monster.getX() - 1].equals("  ")) {
                    board[monster.getY() - 1][monster.getX() - 1] = monster.getImage();
                }
            }

            outputBoard(board);

            System.out.println("Жизней: " + person.getLive());
            System.out.println();

            System.out.println("Введите координаты X и Y для хода:");

            int x = sc.nextInt();
            int y = sc.nextInt();

            if (x < 1 || x > sizeBoard || y < 1 || y > sizeBoard) {
                System.out.println("Координаты вне поля");
                continue;
            }

            if (x == person.getX() && y == person.getY()) {
                System.out.println("Вы уже стоите на этой клетке");
                continue;
            }

            if (!person.moveCorrect(x, y)) {
                System.out.println("Некорректный ход");
                continue;
            }

            if (board[y - 1][x - 1].equals("  ")) {

                person.move(x, y);
                step++;

                System.out.println(
                        "Ход корректный; Новые координаты: "
                                + person.getX()
                                + ", "
                                + person.getY()
                                + "\nХод номер: "
                                + step
                );

                continue;
            }

            if (board[y - 1][x - 1].equals(castle)) {
                System.out.println("Вы прошли игру!");
                break;
            }

            boolean monsterDefeated = false;

            for (int i = 0; i < monsters.length; i++) {

                Monster monster = monsters[i];

                if (monster == null) {
                    continue;
                }

                if (monster.conflictPerson(x, y)) {

                    System.out.println("Вы встретили монстра!");

                    if (monster.taskMonster(difficultGame)) {

                        monsterDefeated = true;
                        monsters[i] = null;

                    } else {

                        person.downLive();

                        System.out.println(
                                "Осталось жизней: "
                                        + person.getLive()
                        );
                    }

                    break;
                }
            }

            if (monsterDefeated) {

                person.move(x, y);

                step++;

                System.out.println(
                        "Ход корректный; Новые координаты: "
                                + person.getX()
                                + ", "
                                + person.getY()
                                + "\nХод номер: "
                                + step
                );
            }

            if (person.getLive() == 0) {
                System.out.println("Закончились жизни. Вы проиграли!");
                break;
            }
        }

        sc.close();
    }
}