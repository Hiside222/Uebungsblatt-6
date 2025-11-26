package p2;

public class P2_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] someNumbers = { 0, 1, 2, 3, 4, 5 };
	}

	public static boolean pairwiseDifferent(int[] someNumbers) {
//		if (someNumbers == null || someNumbers.length <= 1) {
//			return true;
//		}
		for (int i = 0; i < someNumbers.length - 1; i++) {
			for (int j = i + 1; j < someNumbers.length; j++) {
				if (someNumbers[i] == someNumbers[j]) {
					return false;
				}
			}
		}

		return true;
	}
}
