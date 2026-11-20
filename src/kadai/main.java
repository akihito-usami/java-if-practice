package kadai;

public class main{

    public static void main(String[] args) {
        int age = 10; // テスト用の年齢

        if (age >= 65) {
            System.out.println("高齢者です");
        } else if (age >= 20) {
            System.out.println("成人です");
        } else {
            System.out.println("未成年です");
        }
    }
}