package com.alpha.ABC.Logistics.Exception;

import org.springframework.web.bind.annotation.ExceptionHandler;


public class AddressIsAlreadyPresentException extends RuntimeException {
	public AddressIsAlreadyPresentException() {
		super();
	}
	
}
