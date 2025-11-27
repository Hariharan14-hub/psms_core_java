package com.hcltech.psms.exception;

import java.lang.RuntimeException;

public class InvalidDateRangeException extends RuntimeException {
	public InvalidDateRangeException(String msg) {
		super(msg);
	}
}
