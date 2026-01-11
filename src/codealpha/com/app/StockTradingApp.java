package codealpha.com.app;

import java.util.Scanner;

import codealpha.com.model.Stock;
import codealpha.com.model.User;
import codealpha.com.service.TradingService;

public class StockTradingApp {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		Stock stock = new Stock("CODEALPHA", 250);
		User user = new User(20000);

		while (true) {

			System.out.println("\n======STOCK TRADING PLATFORM===========");
			System.out.println("Stock :" + stock.name + "| Price: ₹" + stock.price);
			System.out.println("Balance ₹: " + user.balance + "| Shares :" + user.shares);
			System.out.println("1.  Buy Shares ");
			System.out.println("2. Sell Shares ");
			System.out.println("3.Exit");
			System.out.println("Choose:");
			int choice = sc.nextInt();

			switch (choice) {

			case 1 -> {

				System.out.println("Enter quantity :");

				TradingService.buy(user, stock, sc.nextInt());

			}

			case 2 -> {

				System.out.println("Enter quantity :");

				TradingService.sell(user, stock, sc.nextInt());

			}

			case 3 -> {

				System.out.println("Thank you");
				sc.close();
				return;
			}

			default -> System.out.println("Invaild Choice!");

			}

		}

	}

}
