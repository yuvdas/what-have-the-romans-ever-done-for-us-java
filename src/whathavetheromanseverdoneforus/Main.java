package whathavetheromanseverdoneforus;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		int[] numbers = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
		String[] romanNumerals = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};
		int number, division;
		String result = "";
		boolean on = true;
		while (on == true){
			System.out.println("Enter a number");
			number = input.nextInt();
			for (int index = 0; index < 13; index++) {
				division = Math.floorDiv(number, numbers[index]);
				number = number - (division * numbers[index]);
				for (int counter = 0; counter < division; counter++) {
					result = result + romanNumerals[index];
				}
			}
			System.out.println(result);
			result = "";
		}
	}
}
