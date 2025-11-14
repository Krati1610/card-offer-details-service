/**
 * Copyright (c) [Year] [Your Company/Name]
 *
 * This software is licensed under the [Your License Type].
 * 
 */
package com.barclays.offers.exception;

import lombok.Getter;
import lombok.ToString;

/**
 * 
 */

@Getter
@ToString
public class OffersInvalidRequestDataException extends Exception {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * @return the respCode
	 */
	public String getRespCode() {
		return respCode;
	}

	/**
	 * @param respCode the respCode to set
	 */
	public void setRespCode(String respCode) {
		this.respCode = respCode;
	}

	/**
	 * @return the respMsg
	 */
	public String getRespMsg() {
		return respMsg;
	}

	/**
	 * @param respMsg the respMsg to set
	 */
	public void setRespMsg(String respMsg) {
		this.respMsg = respMsg;
	}

	private String respCode;
	private String respMsg;

	public OffersInvalidRequestDataException(String respCode, String respMsg) {

		super(respMsg);

		this.respCode = respCode;
		this.respMsg = respMsg;

	}



}
