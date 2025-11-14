/**
 * Copyright (c) [Year] [Your Company/Name]
 *
 * This software is licensed under the [Your License Type].
 * 
 */
package com.barclays.offers.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

/**
 * 
 */
@Data
@Setter
@Getter
@JsonInclude(value = Include.NON_NULL)
public class OffersResponse {

	/**
	 * @return the offers
	 */

	private List<OfferDetails> offers;
	private StatusBlock status;

	public List<OfferDetails> getOffers() {
		return offers;
	}

	/**
	 * @param offers the offers to set
	 */
	public void setOffers(List<OfferDetails> offers) {
		this.offers = offers;
	}

	/**
	 * @return the status
	 */
	public StatusBlock getStatus() {
		return status;
	}

	/**
	 * @param status the status to set
	 */
	public void setStatus(StatusBlock status) {
		this.status = status;
	}

}
