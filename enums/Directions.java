package enums;

public class Directions {
	public static void main(String[] args) {

		System.out.println(Direction.SOUTH.getDegree());

	}

}

enum Direction {
	NORTH(0), SOUTH(180), EAST(90), WESt(270);

	int degree;

	Direction(int degree) {

		this.degree = degree;
	}

	public int getDegree() {
		return degree;
	}
}
