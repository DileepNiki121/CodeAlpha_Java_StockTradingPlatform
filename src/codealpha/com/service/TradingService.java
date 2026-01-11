package codealpha.com.service;

import codealpha.com.model.Stock;
import codealpha.com.model.User;

public class TradingService {
	
	
	public static void buy(User user, Stock stock,int qty) {
		
		int cost = qty * stock.price;
		
		if(user.balance >= cost) {
			
			user.balance -= cost;
			user.shares += qty;
			
			System.out.println("✅ Shares bought successfully! ");
			
			
		} else {
			
			System.out.println("❌ Insufficient balance!");
		}
		
	}
	
	public static void sell(User user, Stock stock , int qty) {
		
		if(user.shares >= qty) {
			
			user.shares -= qty;
			
			user.balance += qty * stock.price;
			
			System.out.println("✅ Shares sold successfully!");
			
			
		} else {
			
			System.out.println("❌ Not enough shares!");
			
		}
	}

}
