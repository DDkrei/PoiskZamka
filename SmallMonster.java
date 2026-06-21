import java.util.Scanner;

public class SmallMonster extends Monster {

    private String image = "\uD83D\uDC7B";

    SmallMonster(int sizeBoard) {
        super(sizeBoard);
    }

    @Override
    public String getImage() {
        return image;
    }

    @Override
    public void setImage(String image) {
        this.image = image;
    }

    @Override
    public boolean taskMonster(int difficultGame) {

        int a = 1 + r.nextInt(3);
        int b = 2 + r.nextInt(5);
        int c = 1 + r.nextInt(3);

        System.out.println("Маленький монстр задаёт дискриминант!");
        System.out.println(a + "x² + " + b + "x + " + c + " = 0");
        System.out.println("Формула: D = b² - 4ac");

        int trueD = b * b - 4 * a * c;

        Scanner sc = new Scanner(System.in);

        System.out.print("D = ");

        int ans = sc.nextInt();

        if (ans == trueD) {
            System.out.println("Верно! Маленький монстр побеждён!");
            return true;
        }

        System.out.println("Неверно! D = " + trueD + ". Маленький монстр вас укусил!");
        return false;
    }
}