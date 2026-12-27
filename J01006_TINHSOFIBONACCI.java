package file;


import java.util.Scanner;

public class J01006_TINHSOFIBONACCI {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		while (t-- > 0) {
			int n = sc.nextInt();
			long[] f = new long[93];
			f[1] = 1;
			f[2] = 1;
			for (int i = 3; i <= 92; i++) {
				f[i] = f[i - 1] + f[i - 2];
			}
			System.out.println(f[n] + "\n");
		}
		sc.close();
	}
}

