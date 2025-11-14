/**
 * Copyright (c) [Year] [Your Company/Name]
 *
 * This software is licensed under the [Your License Type].
 * 
 */
package com.barclays.offers.verify.svcclient;

import com.barclays.offers.model.CardVerifyRequest;
import com.barclays.offers.model.CardVerifyResponse;

/**
 * 
 */
public interface ICardVerifyServiceClient {
	
	 CardVerifyResponse  verifyCard(CardVerifyRequest verifyRequest);

}
