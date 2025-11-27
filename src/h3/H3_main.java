package h3;

public class H3_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//		int[] a = {1, 2, 3, 4, 5};
//		int[] b = {1, 2, 3, 4};
//		int[] c = {1, 2, 3};
//		int[] d = {1, 3, 2};
//		int[] e = {1, 3, 2, 5, 4,};
//		
//		System.out.println(compareArraysVal(a,b));
//		System.out.println(compareArraysVal(a,c));
//		System.out.println(compareArraysVal(a,d));
//		System.out.println(compareArraysVal(a,e));
//		System.out.println(compareArraysVal(a,a));
//		System.out.println(compareArraysVal(c,d));
//		System.out.println(compareArraysVal(d,c));
//		System.out.println(compareArraysVal(c,c));
	}

	public static boolean compareArraysVal(int[] a, int[] b) {
		if (a.length != b.length) {
			return false;
		}
		for (int i = 0; i < a.length; i++) {
			int value = a[i];
			int countA = 0;
			int countB = 0;

			for (int x : a) {
				if (x == value) {
					countA++;
				}
			}
			for (int x : b) {
				if (x == value) {
					countB++;
				}
			}
			if (countA != countB) {
				return false;
			}
		}
		return true;
	}
}
