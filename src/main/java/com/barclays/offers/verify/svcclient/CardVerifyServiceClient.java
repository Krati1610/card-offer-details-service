/**
 * Copyright (c) [Year] [Your Company/Name]
 *
 * This software is licensed under the [Your License Type].
 * 
 */
package com.barclays.offers.verify.svcclient;

import org.springframework.stereotype.Component;

import com.barclays.offers.model.CardVerifyRequest;
import com.barclays.offers.model.CardVerifyResponse;

/**
 * 
 */
@Component
public class CardVerifyServiceClient implements ICardVerifyServiceClient {

	@Override
	public CardVerifyResponse verifyCard(CardVerifyRequest verifyRequest) {
		
		return null;
	}

}
