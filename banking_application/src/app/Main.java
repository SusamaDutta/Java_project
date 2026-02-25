package app;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Welcome to Console Bank");
		boolean loop=true;
		while(loop) {
		System.out.println("""
				
				1) Open Account
				2) Deposit
				3) Deposit
				4) Transfer
				5) Account Statement
				6) List Accounts
				7) Search Accounts by Customer Name
				0) Exit				
				""");
		System.out.print("Choose : ");
		String choose=sc.nextLine().trim();
		System.out.println("Choose : "+choose);
		
		switch (choose){
			case "0" : loop = false;
		}
		
		}
		
	}

}
