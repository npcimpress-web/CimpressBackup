package moreaboutMethods;

public class P6Bank {

	public static void main(String[] args) {
		BankA ba = new BankA();
		BankB bb = new BankB();
		BankC bc = new BankC();

		System.out.println(ba.getBalance());
		System.out.println(bb.getBalance());
		System.out.println(bc.getBalance());

	}

	public int getBalance() {
		return 0;
	}
}

class BankA extends P6Bank {
	public int getBalance() {
		return 1000;
	}
}

class BankB extends P6Bank {
	public int getBalance() {
		return 2000;
	}

}

class BankC extends P6Bank {
	public int getBalance() {
		return 3000;
	}

}
