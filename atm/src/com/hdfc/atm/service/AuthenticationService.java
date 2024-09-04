package com.hdfc.atm.service;

import com.hdfc.atm.iservice.IAuthenticationService;

public class AuthenticationService implements IAuthenticationService
{
    private Integer passCode = 2134;
	@Override
	
	public boolean authentication(Integer pin) {

		
		return passCode.equals(pin) ? true :false;
	}
	@Override
	public boolean resetPin(Integer newPin) {
		// TODO Auto-generated method stub
		boolean isChanged = false;
		try {
			this.passCode=newPin;
					{
				        isChanged=true;
					}
		}
		catch(Exception ex)
		{
			System.out.println("Excdption raised while changing the pin : "+ex.getMessage());
		}
		return isChanged;
	}
}
