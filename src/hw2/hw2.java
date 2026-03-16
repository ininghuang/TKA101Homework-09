package hw2;

public class hw2 {

	public static void main(String[] args) {

		// 【第一張】請設計一隻Java程式,計算1~1000的偶數和 (2+4+6+8+...+1000)
		int sum = 0;
		for (int i = 2; i <= 1000; i = i + 2) {
			sum += i;
		}
		System.out.print(sum);

		System.out.print("\n" + "=====================================");

		// 【第一張】請設計一隻Java程式,計算1~10的連乘積 (1*2*3*...*10) (用for迴圈)
		int sum1 = 1;
		for (int i = 1; i <= 10; i++) {
			sum1 = sum1 * i;
		}
		;
		System.out.println(sum1);

		System.out.println("\n" + "=====================================");

		// 【第一張】請設計一隻Java程式,計算1~10的連乘積 (1*2*3*...*10) (用while迴圈)
		int sum2 = 1;
		int i = 1;
		while (i <= 10) {
			sum2 = sum2 * i;
			i = i + 1;
		}
		System.out.println(sum2);

		System.out.println("\n" + "=====================================");

		// 【第一張】請設計一隻Java程式,輸出結果為以下:
		// 1 4 9 16 25 36 49 64 81 100
		int r;
		for (r = 1; r <= 10; r++) {
			int total = r * r;
			System.out.println(total + " ");
		}

		System.out.println("\n" + "=====================================");

		// 【第二張】大樂透(1-49)，排除所有有"4"
		int l;
		for (l = 1; l <= 39; l++) {
			if (!String.valueOf(l).contains("4")) {
				System.out.print(l + ",");
			}
		}

		System.out.println("\n" + "=====================================");

		// 【第二章】
		int x, y;
		// 先做外層 y 軸
		for (y = 10; y >= 1; y--) {
//			System.out.println(y);
			// 內層 x軸
			for (x = 1; x <= y; x++) {
				System.out.print(x);
			}
			System.out.print("\n");
		}
		System.out.println("\n" + "=====================================");

		// 【第二章】

//		char start;
		for (char start = 'A'; start <= 'F'; start++) {
//			System.out.println(start);
			for (int s = 1; s <= start - 'A' + 1; s++) {
				System.out.print(start);
			}
			System.out.print("\n");
		}

	}

}
