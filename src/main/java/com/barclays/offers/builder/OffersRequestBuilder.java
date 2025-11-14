/**
 * Copyright (c) [Year] [Your Company/Name]
 *
 * This software is licensed under the [Your License Type].
 * 
 */
package com.barclays.offers.builder;

import java.util.Date;

import org.springframework.stereotype.Component;

import com.barclays.offers.model.CardVerifyRequest;
import com.barclays.offers.model.CardVerifyResponse;
import com.barclays.offers.model.EnrollmentRequest;
import com.barclays.offers.model.OffersDaoRequest;
import com.barclays.offers.model.OffersRequest;

/**
 * 
 */
@Component
public class OffersRequestBuilder {

	/**
	 * @param offersRequest
	 * @return
	 */
	public EnrollmentRequest buildEnrollmentRequest(OffersRequest offersRequest) {
		// TODO prepare the enrollement request with the help of offers request

		EnrollmentRequest enrollmentReq = new EnrollmentRequest();

		enrollmentReq.setCardNumber(offersRequest.getCardNum());
		enrollmentReq.setDate(new Date().toString());
		enrollmentReq.setName(offersRequest.getName());
		
		return enrollmentReq;
	}

	/**
	 * @param offersRequest
	 * @return
	 */
	public CardVerifyRequest buildCardverifyReq(OffersRequest offersRequest) {
		// TODO Auto-generated method stub
		return null;
	}

	/**
	 * @param offersRequest
	 */
	public OffersDaoRequest builDaoRequest(OffersRequest offersRequest) {

		OffersDaoRequest offersDaoRequest = new OffersDaoRequest();

		offersDaoRequest.setCardNum(offersRequest.getCardNum());
		offersDaoRequest.setClientId(offersRequest.getClientId());
		offersDaoRequest.setChannelId(offersRequest.getChannelId());
		// offersDaoRequest.setTypeOfOffers(typeOfOffers);

		return offersDaoRequest;

	}

}
