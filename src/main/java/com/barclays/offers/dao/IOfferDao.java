/**
 * Copyright (c) [Year] [Your Company/Name]
 *
 * This software is licensed under the [Your License Type].
 * 
 */
package com.barclays.offers.dao;

import com.barclays.offers.exception.BusinessException;
import com.barclays.offers.exception.SystemException;
import com.barclays.offers.model.OffersDaoRequest;
import com.barclays.offers.model.OffersDaoResponse;

/**
 * 
 */
public interface IOfferDao {

	OffersDaoResponse getOffer(OffersDaoRequest daoRequest) throws BusinessException, SystemException;

}
