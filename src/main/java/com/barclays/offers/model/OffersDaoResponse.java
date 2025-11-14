/**
 * Copyright (c) [Year] [Your Company/Name]
 *
 * This software is licensed under the [Your License Type].
 * 
 */
package com.barclays.offers.model;

import java.util.List;

import lombok.Data;

/**
 * 
 */
@Data
public class OffersDaoResponse {
	
	private String respCode;
	private String respMsg;
	
	private List<OfferDetailsDao> offerDaoList;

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

	/**
	 * @return the offerDaoList
	 */
	public List<OfferDetailsDao> getOfferDaoList() {
		return offerDaoList;
	}

	/**
	 * @param offerDaoList the offerDaoList to set
	 */
	public void setOfferDaoList(List<OfferDetailsDao> offerDaoList) {
		this.offerDaoList = offerDaoList;
	}
	
	

}
