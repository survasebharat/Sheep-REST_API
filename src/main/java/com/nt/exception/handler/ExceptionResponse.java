package com.nt.exception.handler;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ExceptionResponse {

	private String message;
	private Integer status;
	private Date date;
}
