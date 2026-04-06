package basic.q07;

public class MultiplicationTable {

	public static void main(String[] args) {
		for (int row = 1; row <= 9; row++) {
			for (int column = 1; column <= 9; column++) {
				System.out.printf("%2d ", row * column);
			}
			System.out.println();
		}

	}

}
