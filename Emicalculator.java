package day4;

import java.util.Scanner;

public class Emicalculator {

	public static void main(String[] args) {
		System.out.println("Enter the principle loan amount ");
		Scanner scanner = new Scanner(System.in);
		double principle = scanner.nextDouble();

		System.out.println("Enter the annual interest rate (in %) ");
		double annualinterestrate = scanner.nextDouble();

		System.out.println("Enter the loan tenure in years ");
		int tenureyears = scanner.nextInt();

		double monthlyinterestrate = annualinterestrate / (12 / 100);
		int tenuremonth = tenureyears * 12;

		double emi = (principle * monthlyinterestrate * Math.pow(1 + monthlyinterestrate, tenuremonth))
				/ (Math.pow(1 + monthlyinterestrate, tenuremonth) - 1);

		System.out.println("Your monthly Emi is" + emi);

		scanner.close();

	}

}
