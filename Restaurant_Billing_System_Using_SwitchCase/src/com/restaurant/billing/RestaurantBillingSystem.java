package com.restaurant.billing;

import java.util.*;

public class RestaurantBillingSystem {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int price;
		String Sch = null;
		int StarterCost = 0;
		int BiryaniCost = 0;
		String billDetails = "";
		System.out.println("----------Welcome to Pradeep’s Fine Dine----------");
		
		do {
		System.out.println("Enter your choice : starters/biryani");
		String ch = sc.next().toLowerCase();

			switch (ch) {
			case "starters": {
				System.out.println("STARTERS MENU");
				 System.out.println("1. Paneer Tikka - ₹399");
                 System.out.println("2. Chicken 65 - ₹499");
                 System.out.println("3. Veg Manchurian - ₹359");
                 System.out.println("4. Gobi 65 - ₹499");
                 System.out.println("5. Spring Rolls - ₹459");

				do {
					System.out.println("Enter Your Starter Number");
					String num = sc.next();
//					do
//					{
					switch (num) {
					case "1": {
	                    System.out.println("1. Paneer Tikka - ₹399");
						price = 399;
						StarterCost += price;
                        billDetails += "Paneer Tikka - ₹399\n";
						break;
					}
					case "2": {
	                    System.out.println("2. Chicken 65 - ₹499");
						price = 499;
						StarterCost += price;
                        billDetails += "Chicken 65 - ₹499\n";
						break;
					}
					case "3": {
	                    System.out.println("3. Veg Manchurian - ₹359");
						price = 359;
						StarterCost += price;
                        billDetails += "Veg Manchurian - ₹359\n";
						break;
					}
					case "4": {
	                    System.out.println("4. Gobi 65 - ₹499");
						price = 499;
						StarterCost += price;
                        billDetails += "Gobi 65 - ₹499\n";
						break;
					}
					case "5": {
	                    System.out.println("5. Spring Rolls - ₹459");
						price = 459;
						StarterCost += price;
                        billDetails += "Spring Rolls - ₹459\n";
						break;
					}

					default:
						System.out.println("Invalid Choice");
					}
					System.out.println("Do you want another starter? (Y/N)");
					Sch = sc.next();

				} while (Sch.equalsIgnoreCase("Y"));

				break;
			}

			case "biryani": {
				System.out.println("BIRYANI MENU");
				System.out.println("1. Veg Biryani - ₹250");
                System.out.println("2. Chicken Biryani - ₹300");
                System.out.println("3. Mutton Biryani - ₹599");
                System.out.println("4. Prawn Biryani - ₹450");
                System.out.println("5. Egg Biryani - ₹250");
                System.out.println("6. Mughlayi Biryani - ₹599");

				do {
					System.out.println("Enter Your Biryani Number");
					String num2 = sc.next();

					switch (num2) {

					case "1" -> {
	                    System.out.println("1. Veg Biryani - ₹250");
						price = 250;
						BiryaniCost += price;
                        billDetails += "Veg Biryani - ₹250\n";
						

					}
					case "2" -> {
	                    System.out.println("2. Chicken Biryani - ₹300");
						price = 300;
						BiryaniCost += price;
                        billDetails += "Chicken Biryani - ₹300\n";
					}
					case "3" -> {
	                    System.out.println("3. Mutton Biryani - ₹599");
						price = 599;
						BiryaniCost += price;
                        billDetails += "Mutton Biryani - ₹599\n";
					}
					case "4" -> {
	                    System.out.println("4. Prawn Biryani - ₹450");
						price = 450;
						BiryaniCost += price;
                        billDetails += "Prawn Biryani - ₹450\n";
					}
					case "5" -> {
	                    System.out.println("5. Egg Biryani - ₹250");
						price = 250;
						BiryaniCost += price;
                        billDetails += "Egg Biryani - ₹250\n";
					}
					case "6" -> {
	                    System.out.println("6. Mughlayi Biryani - ₹599");
						price = 599;
						BiryaniCost += price;
                        billDetails += "Mughlayi Biryani - ₹599\n";
					}
					default -> System.out.println("Invalid Choice");

					}
					System.out.println("Do you want to order Any Biryani ? Y/N");
					Sch = sc.next();
				} while (Sch.equalsIgnoreCase("Y"));

				System.out.println("Total Biryani Cost is : " + BiryaniCost);
				break;
			}
			default:
			{
				System.out.println("Invalid Choice1");
				break;
			}
			
		}
			System.out.println("Do you want to  order any Biryani/Starters Enter (Y/N) ");
			Sch = sc.next();
		}while(Sch.equalsIgnoreCase("Y"));
		
		System.out.println("================ Final Bill ================");
		System.out.println("Items Ordered:");
		System.out.println("--------------------------------------------");
        System.out.println(billDetails.trim());
		System.out.println("--------------------------------------------");
		System.out.println("Starters Cost  : ₹"+StarterCost);
		System.out.println("Biryani Cost  : ₹"+BiryaniCost);
		System.out.println("Grand Total   : ₹"+ (BiryaniCost + StarterCost));
		System.out.println("--------------------------------------------");
		System.out.println("Thank you for dining at Pradeep’s Fine Dine!");
		System.out.println("Visit again for more delicious food!");

	}
}
