//main class
//totally 3 process
//1.Authentication
//2.User Interface
//3.bank operation
package com.hdfc.atm;

import com.hdfc.atm.ui.iservice.ICUIService;
import com.hdfc.atm.ui.service.CUIService;

public class ATM {
	public static void main(String[] args)
	{
		ICUIService icuiservice = new CUIService();
		icuiservice.showCUI();
		
	}

}
