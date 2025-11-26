package p3;

public class P3_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] a = { 1, 2, 3, 4, 5, -8, -9, 9, 8};
		System.out.println(methode(a));	
		}

	public static int methode(int[] a) {

		if (a.length < 2) {
			return -1;
		}
		int max1 = -1;
		int max2 = -1;

		for (int value : a) {
			int abs = Math.abs(value);

			if (abs > max1) {
				max2 = max1;
				max1 = abs;
			} else if (abs < max1 && abs > max2) {
				max2 = abs;
			}
		}
		if (max2 == -1) {
			return -1;
		}
		int positiveCandidate = 0;
		int negativeCandidate = 0;
		boolean hasPositive = false;
		boolean hasNegative = false;

		for (int value : a) {
			if (Math.abs(value) == max2) {
				if (value > 0) {
					positiveCandidate = value;
					hasPositive = true;
				} else {
					negativeCandidate = value;
					hasNegative = true;
				}
			}
		}
		if (hasPositive) {
			return positiveCandidate;
		} else if (hasNegative) {
			return negativeCandidate;
		}
		return -1;

	}
}
