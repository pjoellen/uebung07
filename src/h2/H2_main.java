package h2;

import java.util.Arrays;

public class H2_main {
	public static void main(String[] args) {
		int[] x = { 2,7,1,9 };
		int[] y = { 2,7,1,9 };
	
		int[] z = change(x, y, 3, 2);

		System.out.print("x" + Arrays.toString(x));
		System.out.print(Arrays.toString(z));
	}

	public static int[] change(int[] a, int[] b, int start, int end) {
		boolean gleich = (Arrays.compare(a, b) == 0);
		if (end > start && !gleich) {
			return Arrays.copyOf(a, a.length);
		}
		if (end > start && gleich) {
			Arrays.sort(a);
			return Arrays.copyOfRange(a, start, end);
		}
		return new int[0];

	}
}
