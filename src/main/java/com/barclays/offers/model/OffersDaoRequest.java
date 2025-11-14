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
public class OffersDaoRequest {

	private String cardNum;
	private String clientId;
	private String channelId;
	private String typeOfOffers;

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
	 * @return the typeOfOffers
	 */
	public String getTypeOfOffers() {
		return typeOfOffers;
	}

	/**
	 * @param typeOfOffers the typeOfOffers to set
	 */
	public void setTypeOfOffers(String typeOfOffers) {
		this.typeOfOffers = typeOfOffers;
	}

}
