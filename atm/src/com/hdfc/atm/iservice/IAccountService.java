package com.hdfc.atm.iservice;
//Interfaces can only have method declarations without implementations. All methods in an interface are implicitly abstract.
//operation on bank account 
public interface IAccountService {
	
	public  boolean deposit (Integer amount);
	public boolean withdraw(Integer amount);
	public Integer getBalance();
	
	
	

}
