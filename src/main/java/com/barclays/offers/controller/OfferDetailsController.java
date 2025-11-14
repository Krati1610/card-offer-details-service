/**
 * Copyright (c) [Year] [Your Company/Name]
 *
 * This software is licensed under the [Your License Type].
 * 
 */
package com.barclays.offers.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.barclays.offers.exception.BusinessException;
import com.barclays.offers.exception.OffersInvalidRequestDataException;
import com.barclays.offers.exception.SystemException;
import com.barclays.offers.model.OffersRequest;
import com.barclays.offers.model.OffersResponse;
import com.barclays.offers.service.IOffersService;

import com.barclays.offers.validator.OfferDetailsValidator;

/**
 * 
 */

/**
 * 
 */

@RestController
@RequestMapping("/v1")
public class OfferDetailsController {

	@Autowired
	IOffersService offersService;

	@Autowired
	OfferDetailsValidator offerDetailsValidator;

	@GetMapping("/offers/{cardnumber}")
	public OffersResponse getOffers(@PathVariable("cardnumber") String cardNum,
			@RequestHeader(name = "clientId", required = false) String clientId,
			@RequestHeader(name = "channelId", required = false) String channelId,
			@RequestHeader(name = "msgTs", required = false) String msgTs,
			@RequestHeader(name = "correlationId", required = false) String correlationId,
			@RequestHeader(name = " authToken", required = false) String authToken)
			throws OffersInvalidRequestDataException, BusinessException, SystemException {

		System.out.println(clientId);

		System.out.println(channelId);

		OffersRequest offersRequest = new OffersRequest();

		offersRequest.setCardNum(cardNum);
		offersRequest.setChannelId(channelId);
		offersRequest.setClientId(clientId);
		offersRequest.setCorrelationId(correlationId);
		offersRequest.setMsgTs(msgTs);
		offersRequest.setAuthToken(authToken);

		// 1. validate the request

		offerDetailsValidator.validateRequest(offersRequest);

		// 2. prepare the request for service layer

		// 3. call the service layer and get the response
		OffersResponse offersResponse = offersService.getOffers(offersRequest);

		return offersResponse;

	}

}
