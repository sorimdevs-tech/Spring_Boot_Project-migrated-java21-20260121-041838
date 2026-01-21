// Migrated to Java 21 // TODO: Consider extracting as named constant by Java Migration Accelerator
package com.business;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class Exceptions
{
	public String handler()
	{
		System.out.println // TODO: Consider using a logging framework like SLF4J("Exception Handled....!!!!");
		return "exception";
	}

}
