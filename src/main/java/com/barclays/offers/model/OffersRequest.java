/**
 * Copyright (c) [Year] [Your Company/Name]
 *
 * This software is licensed under the [Your License Type].
 * 
 */
package com.barclays.offers.model;

import lombok.Data;

/**
 * 
 */
@Data
public class OffersRequest {

	private String cardNum;
	private String clientId;
	private String channelId;
	private String cvv;
	private String msgTs;
	private String correlationId;
	private String authToken;
	private String name;

	/**
	 * @return the name
	 */
	public String getName() {
		return name;
	}

	/**
	 * @param name the name to set
	 */
	public void setName(String name) {
		this.name = name;
	}

	/**
	 * 
	 */
	public OffersRequest() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @param cardNum
	 * @param clientId
	 * @param channelId
	 * @param cvv
	 * @param mstTs
	 * @param correlationId
	 * @param authToken
	 */
	public OffersRequest(String cardNum, String clientId, String channelId, String cvv, String mstTs,
			String correlationId, String authToken) {
		super();
		this.cardNum = cardNum;
		this.clientId = clientId;
		this.channelId = channelId;
		this.cvv = cvv;
		this.msgTs = msgTs;
		this.correlationId = correlationId;
		this.authToken = authToken;
	}

	@Override
	public String toString() {
		return "OffersRequest [cardNum=" + cardNum + ", clientId=" + clientId + ", channelId=" + channelId + ", cvv="
				+ cvv + ", msgTs=" + msgTs + ", correlationId=" + correlationId + ", authToken=" + authToken + "]";
	}

	/**
	 * @return the cardNum
	 */
	public String getCardNum() {
		return cardNum;
	}

	/**
	 * @param cardNum the cardNum to set
	 */
	public void setCardNum(String cardNum) {
		this.cardNum = cardNum;
	}

	/**
	 * @return the clientId
	 */
	public String getClientId() {
		return clientId;
	}

	/**
	 * @param clientId the clientId to set
	 */
	public void setClientId(String clientId) {
		this.clientId = clientId;
	}

	/**
	 * @return the channelId
	 */
	public String getChannelId() {
		return channelId;
	}

	/**
	 * @param channelId the channelId to set
	 */
	public void setChannelId(String channelId) {
		this.channelId = channelId;
	}

	/**
	 * @return the cvv
	 */
	public String getCvv() {
		return cvv;
	}

	/**
	 * @param cvv the cvv to set
	 */
	public void setCvv(String cvv) {
		this.cvv = cvv;
	}

	/**
	 * @return the mstTs
	 */
	public String getMsgTs() {
		return msgTs;
	}

	/**
	 * @param mstTs the mstTs to set
	 */
	public void setMsgTs(String mstTs) {
		this.msgTs = mstTs;
	}

	/**
	 * @return the correlationId
	 */
	public String getCorrelationId() {
		return correlationId;
	}

	/**
	 * @param correlationId the correlationId to set
	 */
	public void setCorrelationId(String correlationId) {
		this.correlationId = correlationId;
	}

	/**
	 * @return the authToken
	 */
	public String getAuthToken() {
		return authToken;
	}

	/**
	 * @param authToken the authToken to set
	 */
	public void setAuthToken(String authToken) {
		this.authToken = authToken;
	}

}
