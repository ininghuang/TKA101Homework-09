package hw1;

import java.nio.file.spi.FileSystemProvider;

public class hw1 {

	public static void main(String[] args) {
		/* 【題目一】計算12, 6兩個數字的和與積 */
		int a = 12;
		int b = 6;
		int sum = a + b;
		int multiply = a * b;
		System.out.println("兩數總和為：" + sum);
		System.out.println("兩數積為：" + multiply);

		/* 【題目二】200顆雞蛋是幾打 */
		int egg = 200;
		int dozen = 200 / 12;
		System.out.println("200顆雞蛋是" + dozen + "打");

		/* 【題目三】256559秒是幾天幾小時幾分幾秒 */
		double tatle = 256559;
		double secend, min, hours, days;
		days = tatle / (60 * 60 * 24);
//		System.out.println("這是天數" + Math.floor(days));
		hours = (tatle % (60 * 60 * 24)) / 60 / 60;
//		System.out.println("這是小時" + Math.floor(hours));
		min = (tatle % 3600)/60;
//		System.out.println("這是分"+ Math.floor(min));
		secend = (tatle % 60);
//		System.out.println("這是秒"+ Math.floor(secend));
		System.out.println("256559秒是" +(int)Math.floor(days)+"天"+ (int)Math.floor(hours)+"小時" + (int)Math.floor(min) +"分" +(int)Math.floor(secend)+"秒" );
		
		
		
		
		/* 【題目四】定義常數為3.1415,半徑為5的圓面積及圓周長 */
		double cm = 5;
		double pi = 3.1514;
		double area = Math.pow(cm, 2) * pi;
		double perimeter = cm * 2 * pi;
		System.out.println("圓面積為:" + area);
		System.out.println("圓周長為:" + perimeter);

		
		/* 【題目五】銀行存入150萬，銀行利率2% */
		double principal = 1500000; // 本金
		double rate = 0.02; // 利率
		double years = 10; // 年
		double total = principal; // 總獲得
		/* 年利率公式 */
//		總額=本金*(1+利率)的年數平方
//		total = principal * Math.pow(1 + rate, years);
//		System.out.println(total);
		for (int i = 1; i <= years; i++) {
			total = total * (1 + rate);
		}
		System.out.println("總利息和："+total);

		
		//【第六題】System.out.println()寫出三個運送結果
		/*方法1 整數預設型別為int，就像一般數字相加*/
		int a1 =5;
		int b1 = 5;
		System.out.println(a1+b1);
		
		/*方法2 char型別中 5的Unicode編碼值是53, 53+5=58*/
		int a2 = 5;
		char b2 = '5';
		System.out.println(a2+b2);
		
		/*方法3 當int與String 串在一起時，會轉為String,所以是字串5 串接 字串5*/
		int a3=5;
		String b3="5";
		System.out.println(a3+b3);
	}

}
