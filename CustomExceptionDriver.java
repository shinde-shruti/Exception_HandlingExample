//prg for own custom Exception of bank
import java.util.Scanner;
class InsufficientFundsException extends RuntimeException{
	InsufficientFundsException(String msg){
		Super(msg);
	}
}

class InvalidPinException extends RuntimeException{
	InvalidPinException(String msg){
		super(msg);
	}
}
class Bank{
	private String name;
	private String pin;
	private double balance;

	Bank(String name, String pin, double balance) {
		this.name=name;
		this.pin=pin;
		this.balance=balance;
	}

	public void deposite(double amt){
		this.balance+=amt;
		System.out.println("\n Amt deposited");
	}
	public void withdraw(double amt){
		if (amt>this.balance) {
			throw new InsufficientFundsException("Insufficient Funds in Account")
		}
		this.balance-=amt;
		System.out.println("Amount withdraw");
	}

	public double getBalance(String pin){
		if (pin.equals(this.pin)) {
			return thi.balance;
		}
		throw new InvalidPinException("Entered pin is invalid");ss
	}
}


class CustomExceptionDriver{
	
}