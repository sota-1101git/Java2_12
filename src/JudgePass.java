import java.util.Scanner;

public class JudgePass {

	public static void main(String[] args) {
		Warning warning = new Warning();

		int CorrectPass = 1101;

		Scanner sc = new Scanner(System.in);

		int Receivepass = 1;
		int PassCount = 3;
		while (Receivepass != CorrectPass) {
			System.out.println("4桁のパスワードを入力してください:");
			Receivepass = sc.nextInt();

			if (Receivepass == CorrectPass) {
				System.out.println("ログイン成功");
				warning.showPassCaution();
			} else {
				warning.showFailPass();
				PassCount--;
				if (PassCount > 0)
					System.out.println("あと" + PassCount + "回入力可能です");
				if (PassCount == 0) {
					warning.showLoginRock();
					break;
				}
			}
		}
		sc.close();
	}
}