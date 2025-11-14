/**
 * Copyright (c) [Year] [Your Company/Name]
 *
 * This software is licensed under the [Your License Type].
 * 
 */
package com.barclays.offers.validator;

import org.springframework.stereotype.Component;

import com.barclays.offers.exception.OffersInvalidRequestDataException;
import com.barclays.offers.model.OffersRequest;

/**
 * 
 */
@Component
public class OfferDetailsValidator {

	public void validateRequest(OffersRequest offersRequest) throws OffersInvalidRequestDataException {

		System.out.println(offersRequest.getChannelId());

		if (offersRequest.getClientId() == null || " ".equals(offersRequest.getClientId())) {

			System.out.println(offersRequest.getClientId());
			System.out.println(offersRequest.getCardNum());

			throw new OffersInvalidRequestDataException("offcsvc001", "CLient Id is Invalid");
		}

		if (offersRequest.getChannelId() == null || " ".equals(offersRequest.getChannelId())) {

			throw new OffersInvalidRequestDataException("offscv002", "channel Id is Invalid");
		}

		if (offersRequest.getCardNum() == null || " ".equals(offersRequest.getCardNum())
				|| offersRequest.getCardNum().length() < 16) {

			throw new OffersInvalidRequestDataException("offscv003", "card Num is Invalid");
		}

	}

}
