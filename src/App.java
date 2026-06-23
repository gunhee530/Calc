import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Calculator calculator = new Calculator();

        while (true) {

            System.out.print("첫 번째 숫자를 입력하세요: ");
            int num1 = sc.nextInt();

            System.out.print("두 번째 숫자를 입력하세요: ");
            int num2 = sc.nextInt();

            System.out.print("사칙연산 기호를 입력하세요 (+, -, *, /): ");
            char operator = sc.next().charAt(0);

            int result = calculator.calculate(num1, num2, operator);

            System.out.println("결과: " + result);

            // 저장된 결과 출력
            System.out.println("저장된 결과: " + calculator.getResults());

            // 삭제 여부 확인
            System.out.print("가장 오래된 결과를 삭제하시겠습니까? (y/n): ");
            String remove = sc.next();

            if (remove.equalsIgnoreCase("y")) {
                calculator.removeResult();
                System.out.println("삭제 후 결과: " + calculator.getResults());
            }

            System.out.print("더 계산하시겠습니까? (exit 입력 시 종료): ");
            String answer = sc.next();

            if (answer.equals("exit")) {
                System.out.println("계산기를 종료합니다.");
                break;
            }
        }

        sc.close();
    }
}